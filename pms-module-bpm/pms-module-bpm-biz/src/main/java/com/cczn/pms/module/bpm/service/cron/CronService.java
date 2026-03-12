package com.cczn.pms.module.bpm.service.cron;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.tenant.core.aop.TenantIgnore;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence.BpmDeviceMaintanenceMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.ReportEqpStatusDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.eqp.ReportEqpStatusMapper;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
@Slf4j
public class CronService {

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private ReportEqpStatusMapper eqpStatusMapper;

    @Resource
    private BpmDeviceCheckMapper bpmDeviceCheckMapper;

    @Resource
    private BpmDeviceMaintanenceMapper bpmDeviceMaintanenceMapper;

    @Resource
    private BpmDeviceRepairMapper bpmDeviceRepairMapper;

    @Resource
    private RedissonClient redissonClient;

    private static final String EQP_STATUS_LOCK = "redis:eqp:status:lock";
    /**
     * 更新设备状态
     */
    @Scheduled(cron = "25 0/5 * * * ?")
    @TenantIgnore
    public void executeEqpStatus(){
        RLock lock = redissonClient.getLock(EQP_STATUS_LOCK);
        // 尝试加锁
        if (lock.tryLock()) {
            try {
                doUpdate();
            } catch (Exception ex) {
                log.error("定时任务更新设备状态异常", ex);
            } finally {
                lock.unlock();
            }
        }
    }

    private void doUpdate(){
        // 现有设备
        List<EqpDO> eqpDOS = eqpMapper.selectList(new LambdaQueryWrapperX<EqpDO>().select(
                EqpDO::getId,EqpDO::getEqpName,EqpDO::getCategory,EqpDO::getTreeId));
        List<Long> eqpIdList = eqpDOS.stream().map(EqpDO::getId).collect(Collectors.toList());
        // 设备运行状态表现有设备
        List<ReportEqpStatusDO> ReportEqpStatusDOS = eqpStatusMapper.selectList(new LambdaQueryWrapperX<ReportEqpStatusDO>()
                .select(ReportEqpStatusDO::getId,ReportEqpStatusDO::getEqpId));
        for (ReportEqpStatusDO ReportEqpStatusDO : ReportEqpStatusDOS) {
            // 如果现有的设备不包含该eqpId 删除
            if (!eqpIdList.contains(ReportEqpStatusDO.getEqpId())){
                eqpStatusMapper.deleteById(ReportEqpStatusDO.getId());
                ReportEqpStatusDOS.removeIf(o->Objects.equals(o.getId(),ReportEqpStatusDO.getId()));
                log.info("删除设备 id:{}",ReportEqpStatusDO.getEqpId());
            }
        }
        // <设备id，对象状态>
        Map<Long, ReportEqpStatusDO> eqpId_o = ReportEqpStatusDOS.stream().collect(Collectors.toMap(ReportEqpStatusDO::getEqpId, o -> o, (o1, o2) -> o1));

        log.info("开始更新设备状态,共{}台设备",eqpDOS.size());
        List<ReportEqpStatusDO> saveOrUpdateList = new ArrayList<>();
        // 获取所有设备
        eqpDOS.forEach(eqpDO -> {
            ReportEqpStatusDO ReportEqpStatusDO = eqpId_o.get(eqpDO.getId());
            // 如果没找到设备状态 初始化对象
            if (Objects.isNull(ReportEqpStatusDO)) {
                ReportEqpStatusDO = new ReportEqpStatusDO();
            }
            ReportEqpStatusDO.setEqpId(eqpDO.getId());
            ReportEqpStatusDO.setEqpName(eqpDO.getEqpName());
            ReportEqpStatusDO.setCategory(eqpDO.getCategory());
            ReportEqpStatusDO.setTreeId(eqpDO.getTreeId());
//            String status = "生产";
//            BpmDeviceRepairDO repairOne = bpmDeviceRepairMapper.selectLastLimitOne(eqpDO.getId());
//            // 如果找到一条进行中的工单 代表还在维修
//            if (Objects.nonNull(repairOne)) {
//                status = "维修";
//            }
//            BpmDeviceMaintanenceDO maintanenceOne = bpmDeviceMaintanenceMapper.selectLastLimitOne(eqpDO.getId());
//            // 如果找到进行中保养工单
//            if (Objects.nonNull(maintanenceOne)) {
//                // 如果最近一条工单 是已接单  代表是还在保养中
//                status = "保养";
//            }
//            ReportEqpStatusDO.setStatus(status);
            saveOrUpdateList.add(ReportEqpStatusDO);
        });
        eqpStatusMapper.saveOrUpdateBatch(saveOrUpdateList);
        log.info("设备状态更新完成");
    }
}
