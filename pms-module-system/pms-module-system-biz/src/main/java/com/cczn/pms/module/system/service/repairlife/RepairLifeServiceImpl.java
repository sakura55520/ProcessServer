package com.cczn.pms.module.system.service.repairlife;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpPageItemRespVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.ModuleRepairVo;
import com.cczn.pms.module.system.controller.admin.repairlife.vo.*;
import com.cczn.pms.module.system.convert.repairlife.RepairLifeConvert;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.dataobject.repairlife.RepairLifeDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import com.cczn.pms.module.system.dal.mysql.repairlife.RepairLifeMapper;
import com.cczn.pms.module.system.enums.ErrorCodeConstants;
import com.cczn.pms.module.system.service.eqp.EqpService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.REPAIR_LIFE_EXISTS;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.REPAIR_LIFE_NOT_EXISTS;

/**
 * 备件寿命 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class RepairLifeServiceImpl implements RepairLifeService {

    @Resource
    private RepairLifeMapper repairLifeMapper;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private RepairMapper repairMapper;

    @Resource
    private EqpService eqpService;

    @Override
    public Long createRepairLife(RepairLifeCreateReqVO createReqVO) {
        validComponentAndKeyRepair(createReqVO.getEqpId(), createReqVO.getComponent(), createReqVO.getKeyRepair(), null);
        // 插入
        RepairLifeDO repairLife = RepairLifeConvert.INSTANCE.convert(createReqVO);
        repairLife.setManualFlag(true);
        repairLifeMapper.insert(repairLife);
        // 返回
        return repairLife.getId();
    }

    private void validComponentAndKeyRepair(Long eqpId, String component, String keyRepair, Long id) {
        RepairLifeDO find = repairLifeMapper.selectOneByModuleAndKeyRepair(eqpId, component, keyRepair, id);
        if (Objects.nonNull(find)) {
            throw exception(REPAIR_LIFE_EXISTS, component, keyRepair);
        }
    }

    @Override
    public void updateRepairLife(RepairLifeUpdateReqVO updateReqVO) {
        // 校验存在
        validateRepairLifeExists(updateReqVO.getId());

        // 校验是否存在
        validComponentAndKeyRepair(updateReqVO.getEqpId(), updateReqVO.getComponent(), updateReqVO.getKeyRepair(), updateReqVO.getId());
        // 更新
        RepairLifeDO updateObj = RepairLifeConvert.INSTANCE.convert(updateReqVO);
        updateObj.setManualFlag(true);
        repairLifeMapper.updateById(updateObj);
    }


    @Override
    public void deleteRepairLife(Long id) {
        // 校验存在
        validateRepairLifeExists(id);
        // 删除
        repairLifeMapper.deleteById(id);
    }

    private void validateRepairLifeExists(Long id) {
        if (repairLifeMapper.selectById(id) == null) {
            throw exception(REPAIR_LIFE_NOT_EXISTS);
        }
    }

    @Override
    public RepairLifeDO getRepairLife(Long id) {
        return repairLifeMapper.selectById(id);
    }


    @Override
    public PageResult<RepairLifeRespVO> getRepairLifePage(RepairLifePageReqVO pageReqVO) {
        PageResult<RepairLifeDO> page = repairLifeMapper.selectPage(pageReqVO);
        PageResult<RepairLifeRespVO> res = RepairLifeConvert.INSTANCE.convertPage(page);
        for (RepairLifeRespVO repairLifeRespVO : res.getList()) {
            String repairModel = "";
            RepairDO repairDO = repairMapper.selectById(repairLifeRespVO.getRepairId());
            if (Objects.nonNull(repairDO)) {
                repairModel = repairDO.getRepairModel();
            }
            repairLifeRespVO.setRepairModel(repairModel);
        }
        return res;
    }

    @Override
    public Integer countLife(Long eqpId, Long repairId) {
        if (Objects.isNull(eqpId) || Objects.isNull(repairId)) {
            return null;
        }
        EqpDO eqpDO = eqpMapper.selectById(eqpId);
        LocalDateTime manufactureDate = eqpDO.getManufactureDate();
        // 没入厂时间 返回
        if (Objects.isNull(manufactureDate)) {
            return null;
        }
        RepairDO repairDO = repairMapper.selectById(repairId);
        // 没备件额定寿命 返回
        String unit = repairDO.getLifeMonitorUnit();
        String period = repairDO.getLifeMonitor();
        if (Objects.isNull(unit) || Objects.isNull(period)) {
            return null;
        }
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime overTime = now;
        // 入厂时间
        switch (unit) {
            case "天":
                overTime = now.plusDays(Convert.toLong(period));
                break;
            case "月":
                overTime = now.plusMonths(Convert.toLong(period));
                break;
            case "年":
                overTime = now.plusYears(Convert.toLong(period));
                break;
        }
        // 当前时间跟过期时间间隔时长
        Duration between1 = LocalDateTimeUtil.between(now, overTime);
        // 剩余天数
        long life = between1.toDays();
        return Convert.toInt(life);
    }


    @Override
    public LifeExcelRespVO importLifeList(List<RepairLifeExcelVO> importLifes, Long eqpId) {
        AtomicReference<Integer> insert = new AtomicReference<>(0);
        List<RepairLifeFailVO> lifeFailList = new ArrayList<>();
        if (CollUtil.isEmpty(importLifes)) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.REPAIR_LIFE_IMPORT_EMPTY);
        }
        EqpDO eqpDO = eqpMapper.selectById(eqpId);
        if (Objects.isNull(eqpDO)){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_NULL);
        }
        EqpPageItemRespVo eqpPageItemRespVo = eqpService.getEqpRespVos(Collections.singletonList(eqpDO), Collections.singletonList(eqpId)).get(0);
        if (CollUtil.isEmpty(eqpPageItemRespVo.getEqpModuleVos())){
            throw new RuntimeException("设备："+eqpDO.getEqpName()+"未维护关键备件信息，请先在设备台账中维护");
        }
        // <组件名_备件名称,备件列表>
        Map<String,List<Long>> component_keyRepair = new HashMap<>();
        for (EqpModuleVo eqpModuleVo : eqpPageItemRespVo.getEqpModuleVos()) {
            for (ModuleRepairVo repairVo : eqpModuleVo.getRepairVos()) {
                component_keyRepair.put(eqpModuleVo.getModuleName() + "_" + repairVo.getDisplayName(),repairVo.getRepairIds());
            }
        }
        importLifes.forEach(importLife->{
            RepairLifeFailVO repairLifeFailVO = new RepairLifeFailVO();
            BeanUtils.copyProperties(importLife, repairLifeFailVO);
            String failReason = validateLifeData(importLife,component_keyRepair.keySet());
            // 校验入参 添加失败原因
            if (StrUtil.isNotBlank(failReason)){
                repairLifeFailVO.setFailReason(failReason);
                lifeFailList.add(repairLifeFailVO);
                return;
            }
            // 校验备件信息
            RepairDO repairDO = repairMapper.selectByRepairNumberOne(importLife.getRepairNumber());
            if (Objects.isNull(repairDO)){
                repairLifeFailVO.setFailReason("备件编码：" + importLife.getRepairNumber() + "信息不存在");
                lifeFailList.add(repairLifeFailVO);
                return;
            }
            List<Long> repairIds = component_keyRepair.get(importLife.getComponent() + "_" + importLife.getRepairName());
            // 备件id不在设备台账中
            if (!CollUtil.contains(repairIds,repairDO.getId())){
                repairLifeFailVO.setFailReason("备件编码：" + importLife.getRepairNumber() + "，未维护在组件：【" + importLife.getComponent() + "】,备件名称：【" + importLife.getRepairName()+"】中");
                lifeFailList.add(repairLifeFailVO);
                return;
            }

            // 封装新增参数
            RepairLifeCreateReqVO createReqVO = new RepairLifeCreateReqVO();
            createReqVO.setComponent(importLife.getComponent());
            createReqVO.setEqpId(eqpDO.getId());
            createReqVO.setEqpName(eqpDO.getEqpName());
            createReqVO.setManualFlag(true);
            createReqVO.setLife(Convert.toInt(importLife.getLife()));
            createReqVO.setRepairId(repairDO.getId());
            createReqVO.setRepairName(repairDO.getRepairName());
            createReqVO.setRepairNumber(repairDO.getRepairNumber());
            createReqVO.setKeyRepair(importLife.getRepairName());
            try {
                createRepairLife(createReqVO);
                // 插入数量++
                insert.getAndSet(insert.get() + 1);
            }catch (Exception e){
                repairLifeFailVO.setFailReason(e.getMessage());
                lifeFailList.add(repairLifeFailVO);
            }
        });
        return new LifeExcelRespVO(insert.get(), lifeFailList);

    }

    private String validateLifeData(RepairLifeExcelVO importLife,Set<String> component_keyRepair) {
        if (StrUtil.isBlank(importLife.getComponent())){
            return "组件为空";
        }
        if (StrUtil.isBlank(importLife.getRepairNumber())){
            return "使用备件编码为空";
        }
        if (StrUtil.isBlank(importLife.getRepairName())){
            return "备件名称为空";
        }
        if (Objects.isNull(importLife.getLife())){
            return "寿命为空";
        }
        if (!component_keyRepair.contains(importLife.getComponent()+"_"+importLife.getRepairName())){
            return "组件名称：【"+importLife.getComponent()+"】,备件名称：【"+importLife.getRepairName()+"】未在设备台账中维护";
        }
        return null;
    }
}
