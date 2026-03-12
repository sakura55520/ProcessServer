package com.cczn.pms.module.repair.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.framework.tenant.core.context.TenantContextHolder;
import com.cczn.pms.module.bpm.api.extra.BpmApi;
import com.cczn.pms.module.bpm.api.extra.dto.BpmRepairDTO;
import com.cczn.pms.module.notification.api.send.NotificationSendApi;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseRepairVO;
import com.cczn.pms.module.repair.dal.dataobject.eqplife.EqpLifeDO;
import com.cczn.pms.module.repair.dal.mysql.eqplife.EqpLifeMapper;
import com.cczn.pms.module.repair.dal.mysql.orderinbounddetail.OrderInboundDetailMapper;
import com.cczn.pms.module.repair.dal.mysql.orderoutbounddetail.OrderOutboundDetailMapper;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.repairlife.RepairLifeDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import com.cczn.pms.module.system.dal.mysql.repairlife.RepairLifeMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author hukai
 */
@Component
@Slf4j
public class RepairLifeManageJob implements JobHandler {


    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private EqpLifeMapper eqpLifeMapper;

    @Resource
    private RepairMapper repairMapper;

    @Resource
    private OrderInboundDetailMapper orderInboundDetailMapper;

    @Resource
    private OrderOutboundDetailMapper orderOutboundDetailMapper;

    @Resource
    private NotificationSendApi notificationSendApi;

    @Resource
    private BpmApi bpmApi;

    @Resource
    private RepairLifeMapper repairLifeMapper;



    @Override
    public String execute(Long jobId, String param) {
        log.info("------------开始寿命监控------------");
        TenantContextHolder.setTenantId(1L);

        LambdaQueryWrapperX<EqpLifeDO> eqpWrapperx = createLambdaQueryWrapper();
        // 所有监控记录
        List<EqpLifeDO> eqpLifeDOS = eqpLifeMapper.selectList(eqpWrapperx);

        // 寿命监控的设备
        List<EqpLifeDO> eqpList = eqpLifeDOS.stream().filter(o -> "设备".equals(o.getType())).collect(Collectors.toList());
        log.info("------------设备寿命监控数量：{}个------------",eqpList.size());

        // 寿命监控的备件
        List<EqpLifeDO> repairList = eqpLifeDOS.stream().filter(o -> "备件".equals(o.getType())).collect(Collectors.toList());
        log.info("------------备件寿命监控数量：{}个------------",repairList.size());

        log.info("------------开始设备寿命监控------------");
        eqpList.forEach(eqpLife -> {
            // 获取设备数据
            EqpDO eqp = eqpMapper.selectById(eqpLife.getEqpRepairId());
            // 如果比较的参数有任一不存在 跳过
            if (Objects.isNull(eqp) || Objects.isNull(eqp.getManufactureDate()) || Objects.isNull(eqp.getExpiryPeriod()) || StrUtil.isBlank(eqp.getExpiryPeriodUnit())) {
                return;
            }
            // 消息通知需要参数
            Map<String, Object> params = new HashMap<>();
            params.put("eqpName",eqp.getEqpName());
            params.put("eqpNumber",eqp.getEqpNumber());
            // 执行寿命监控逻辑
            executeAlarm(eqp.getManufactureDate(),
                    eqp.getExpiryPeriod(),
                    eqp.getExpiryPeriodUnit(),
                    eqp.getEqpName(),
                    eqp.getEqpNumber(),
                    eqpLife.getLifeAlarm(),
                    eqpLife.getMessageKey(),
                    params);

        });

        // 没有监控的备件 结束
        if (repairList.isEmpty()){
            return null;
        }

        List<Long> repairIds = repairList.stream().map(EqpLifeDO::getEqpRepairId).collect(Collectors.toList());
        log.info("寿命监控备件：{}", repairIds);
        List<RepairLifeDO> repairLifeDOS = repairLifeMapper.selectList();

        repairList.forEach(repairLifeConfig -> {
            for (RepairLifeDO repairLifeDO : repairLifeDOS) {
                if (!Objects.equals(repairLifeConfig.getEqpRepairId(),repairLifeDO.getRepairId())){
                    continue;
                }
                if (Objects.isNull(repairLifeDO.getLife())){
                    log.info("备件寿命表主键id：{}不存在剩余寿命", repairLifeDO.getId());
                    continue;
                }
                if (repairLifeConfig.getLifeAlarm() >= repairLifeDO.getLife()){
                    Map<String, Object> params = new HashMap<>();
                    params.put("eqpName",repairLifeDO.getEqpName());
                    params.put("component", repairLifeDO.getComponent());
                    params.put("keyRepair", repairLifeDO.getKeyRepair());
                    params.put("repairName",repairLifeDO.getRepairName());
                    params.put("repairNumber",repairLifeDO.getRepairNumber());
                    params.put("life", repairLifeDO.getLife());
                    executeRepairAlarm(repairLifeDO.getId(),repairLifeDO.getLife(),params,repairLifeConfig.getMessageKey());
                }else {
                    log.info("------------备件寿命表主键id-----{},寿命剩余{}天------------",repairLifeDO.getId(), repairLifeDO.getLife());
                }
            }
        });

        return "";
    }


    /**
     * 备件寿命告警
     * @param id
     * @param life
     * @param params
     * @param messageKey
     */
    private void executeRepairAlarm(Long id, Integer life,Map<String, Object> params, String messageKey) {
        try {
            log.info("------------备件寿命表主键id-----{},设备寿命预警，剩余{}天------------", id, life);
            // 消息通知
            notificationSendApi.send(messageKey,params,true);
        } catch (Exception e) {
            log.info("------------备件寿命表主键id-----{}，设备寿命预警报错------------",id);
            e.printStackTrace();
        }
    }

    /**
     * 创建条件构造器
     *
     * @return
     */
    private LambdaQueryWrapperX<EqpLifeDO> createLambdaQueryWrapper() {
        LambdaQueryWrapperX<EqpLifeDO> eqpDOLambdaQueryWrapperX = new LambdaQueryWrapperX<>();
        eqpDOLambdaQueryWrapperX.select(EqpLifeDO::getId, EqpLifeDO::getEqpRepairId, EqpLifeDO::getEqpRepairNumber, EqpLifeDO::getType,EqpLifeDO::getLifeAlarm,EqpLifeDO::getMessageKey);
        return eqpDOLambdaQueryWrapperX;

    }

    /**
     * 执行通知
     *
     * @param manufactureDate
     * @param period
     * @param unit
     * @param eqpRepairNumber
     * @param lifeAlarm
     */
    private void executeAlarm(LocalDateTime manufactureDate, Object period, String unit, String eqpRepairName, String eqpRepairNumber, Integer lifeAlarm, String messageKey,Map<String,Object> param) {
        // 入厂时间
        switch (unit) {
            case "天":
                manufactureDate = manufactureDate.plusDays(Convert.toLong(period));
                break;
            case "月":
                manufactureDate = manufactureDate.plusMonths(Convert.toLong(period));
                break;
            case "年":
                manufactureDate = manufactureDate.plusYears(Convert.toLong(period));
                break;
        }
        // 如果当前时间+预警时间 > 过期时间
        if (LocalDateTime.now().plusDays(lifeAlarm).isAfter(manufactureDate)) {
            try {
                // 当前时间跟过期时间间隔时长
                Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), manufactureDate);
                // 剩余天数
                int days =(int) between.toDays();
                param.put("life", days);
                log.info("------------设备-----{},{},设备寿命预警，剩余{}天------------", eqpRepairName,eqpRepairNumber, days);
                // 消息通知
                notificationSendApi.send(messageKey,param,true);
            } catch (Exception e) {
                log.info("------------设备-----{}，{}，设备寿命预警报错------------",eqpRepairName, eqpRepairNumber);
                e.printStackTrace();
            }
        }else {
            // 当前时间跟过期时间间隔时长
            Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), manufactureDate);
            long days = between.toDays();
            log.info("------------设备-----{}，{},寿命剩余{}天------------",eqpRepairName, eqpRepairNumber, days);
        }
    }



//    /**
//     * 解析出库物料json
//     * @param bpmRepairId
//     * @param json
//     * @return
//     */
//    private List<WarehouseRepairVO.Id_Repair> getIdRepair(Long bpmRepairId,String json){
//        /**
//         * 物料编码表json结构
//         * [
//         *         {
//         *             "repair": [
//         *                 1,
//         *                 11,// 仓库id
//         *                 "aaaddd"// 物料编码
//         *             ],
//         *             "acnt": "12",// 计划库存
//         *             "realCnt": "22"// 实际出库库存
//         *         },
//         *         {
//         *             "repair": [
//         *                 1,
//         *                 11,
//         *                 "ddddwwww"
//         *             ],
//         *             "acnt": "33",
//         *             "realCnt": "44"
//         *         }
//         *     ]
//         */
//        List<WarehouseRepairVO.Id_Repair> id_repairs_temp = new ArrayList<>();
//        try {
//            // repairs层级
//            List<WarehouseRepairVO.Item> repairs = JSONUtil.toList(json, WarehouseRepairVO.Item.class);
//            if (CollUtil.isNotEmpty(repairs)){
//                for (WarehouseRepairVO.Item item : repairs) {
//                    // 存在实际出库 && 出库数量>0
//                    if (Objects.nonNull(item) && Objects.nonNull(item.getActualCnt()) && item.getActualCnt() > 0) {
//                        // repair层级 内容为倒数第一为物料编码  倒数第二为物料所在仓库id
//                        List<Object> repair = item.getRepair();
//                        if (Objects.nonNull(repair) && repair.size() >= 2) {
//                            BpmRepairDTO dto = bpmApi.getBpmRepairDTOById(bpmRepairId);
//                            // 如果工单信息存在 && 工单已结束
//                            if (Objects.nonNull(dto) && Objects.nonNull(dto.getEndTime())){
//                                WarehouseRepairVO.Id_Repair obj = new WarehouseRepairVO.Id_Repair(
//                                        bpmRepairId,
//                                        item.getActualCnt(),
//                                        item.getComponent(),
//                                        Convert.toStr(repair.get(repair.size() - 1)),
//                                        Convert.toLong(repair.get(repair.size() - 2)),
//                                        dto);
//                                id_repairs_temp.add(obj);
//                            }
//                        }
//                    }
//                }
//            }
//        }catch (Exception e){
//            log.info("------------维修工单id：{}, 出库物料列表json解析失败------------", bpmRepairId);
//        }
//        log.info("------------维修工单id：{}, 解析json:{}------------",bpmRepairId, id_repairs_temp);
//        return id_repairs_temp;
//    }

}