package com.cczn.pms.module.bpm.service.bpmdevicerepairmodulerelation;

import com.cczn.pms.module.bpm.convert.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo.*;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 维修单和设备（腔室）关联 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class BpmDeviceRepairModuleRelationServiceImpl implements BpmDeviceRepairModuleRelationService {

    @Resource
    private BpmDeviceRepairModuleRelationMapper bpmDeviceRepairModuleRelationMapper;

    @Override
    public Long createDeviceRepairModuleRelation(BpmDeviceRepairModuleRelationCreateReqVO createReqVO) {
        // 插入
        BpmDeviceRepairModuleRelationDO deviceRepairModuleRelation = BpmDeviceRepairModuleRelationConvert.INSTANCE.convert(createReqVO);
        bpmDeviceRepairModuleRelationMapper.insert(deviceRepairModuleRelation);
        // 返回
        return deviceRepairModuleRelation.getId();
    }

    @Override
    public void updateDeviceRepairModuleRelation(BpmDeviceRepairModuleRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceRepairModuleRelationExists(updateReqVO.getId());
        // 更新
        BpmDeviceRepairModuleRelationDO updateObj = BpmDeviceRepairModuleRelationConvert.INSTANCE.convert(updateReqVO);
        bpmDeviceRepairModuleRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceRepairModuleRelation(Long id) {
        // 校验存在
        validateDeviceRepairModuleRelationExists(id);
        // 删除
        bpmDeviceRepairModuleRelationMapper.deleteById(id);
    }

    private void validateDeviceRepairModuleRelationExists(Long id) {
        if (bpmDeviceRepairModuleRelationMapper.selectById(id) == null) {
            throw exception(DEVICE_REPAIR_MODULE_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public BpmDeviceRepairModuleRelationDO getDeviceRepairModuleRelation(Long id) {
        return bpmDeviceRepairModuleRelationMapper.selectById(id);
    }

    @Override
    public List<BpmDeviceRepairModuleRelationDO> getDeviceRepairModuleRelationList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return bpmDeviceRepairModuleRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<BpmDeviceRepairModuleRelationDO> getDeviceRepairModuleRelationPage(BpmDeviceRepairModuleRelationPageReqVO pageReqVO) {
        return bpmDeviceRepairModuleRelationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<BpmDeviceRepairModuleRelationDO> getDeviceRepairModuleRelationList(BpmDeviceRepairModuleRelationExportReqVO exportReqVO) {
        return bpmDeviceRepairModuleRelationMapper.selectList(exportReqVO);
    }

}
