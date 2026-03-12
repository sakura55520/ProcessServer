package com.cczn.pms.module.bpm.service.bpmdevicecheckmodulerelation;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.*;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.convert.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationConvert;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 点检单和设备（腔室）关联 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class BpmDeviceCheckModuleRelationServiceImpl implements BpmDeviceCheckModuleRelationService {

    @Resource
    private BpmDeviceCheckModuleRelationMapper bpmDeviceCheckModuleRelationMapper;

    @Override
    public Long createDeviceCheckModuleRelation(BpmDeviceCheckModuleRelationCreateReqVO createReqVO) {
        // 插入
        BpmDeviceCheckModuleRelationDO deviceCheckModuleRelation = BpmDeviceCheckModuleRelationConvert.INSTANCE.convert(createReqVO);
        bpmDeviceCheckModuleRelationMapper.insert(deviceCheckModuleRelation);
        // 返回
        return deviceCheckModuleRelation.getId();
    }

    @Override
    public void updateDeviceCheckModuleRelation(BpmDeviceCheckModuleRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceCheckModuleRelationExists(updateReqVO.getId());
        // 更新
        BpmDeviceCheckModuleRelationDO updateObj = BpmDeviceCheckModuleRelationConvert.INSTANCE.convert(updateReqVO);
        bpmDeviceCheckModuleRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceCheckModuleRelation(Long id) {
        // 校验存在
        validateDeviceCheckModuleRelationExists(id);
        // 删除
        bpmDeviceCheckModuleRelationMapper.deleteById(id);
    }

    private void validateDeviceCheckModuleRelationExists(Long id) {
        if (bpmDeviceCheckModuleRelationMapper.selectById(id) == null) {
            throw exception(DEVICE_CHECK_MODULE_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public BpmDeviceCheckModuleRelationDO getDeviceCheckModuleRelation(Long id) {
        return bpmDeviceCheckModuleRelationMapper.selectById(id);
    }

    @Override
    public List<BpmDeviceCheckModuleRelationDO> getDeviceCheckModuleRelationList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return bpmDeviceCheckModuleRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<BpmDeviceCheckModuleRelationDO> getDeviceCheckModuleRelationPage(BpmDeviceCheckModuleRelationPageReqVO pageReqVO) {
        return bpmDeviceCheckModuleRelationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<BpmDeviceCheckModuleRelationDO> getDeviceCheckModuleRelationList(BpmDeviceCheckModuleRelationExportReqVO exportReqVO) {
        return bpmDeviceCheckModuleRelationMapper.selectList(exportReqVO);
    }

}
