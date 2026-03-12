package com.cczn.pms.module.bpm.service.bpmdevicemaintanencemodulerelation;

import com.cczn.pms.module.bpm.convert.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo.*;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 保养单和设备（腔室）关联 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class BpmDeviceMaintanenceModuleRelationServiceImpl implements BpmDeviceMaintanenceModuleRelationService {

    @Resource
    private BpmDeviceMaintanenceModuleRelationMapper bpmDeviceMaintanenceModuleRelationMapper;

    @Override
    public Long createDeviceMaintanenceModuleRelation(BpmDeviceMaintanenceModuleRelationCreateReqVO createReqVO) {
        // 插入
        BpmDeviceMaintanenceModuleRelationDO deviceMaintanenceModuleRelation = BpmDeviceMaintanenceModuleRelationConvert.INSTANCE.convert(createReqVO);
        bpmDeviceMaintanenceModuleRelationMapper.insert(deviceMaintanenceModuleRelation);
        // 返回
        return deviceMaintanenceModuleRelation.getId();
    }

    @Override
    public void updateDeviceMaintanenceModuleRelation(BpmDeviceMaintanenceModuleRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceMaintanenceModuleRelationExists(updateReqVO.getId());
        // 更新
        BpmDeviceMaintanenceModuleRelationDO updateObj = BpmDeviceMaintanenceModuleRelationConvert.INSTANCE.convert(updateReqVO);
        bpmDeviceMaintanenceModuleRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceMaintanenceModuleRelation(Long id) {
        // 校验存在
        validateDeviceMaintanenceModuleRelationExists(id);
        // 删除
        bpmDeviceMaintanenceModuleRelationMapper.deleteById(id);
    }

    private void validateDeviceMaintanenceModuleRelationExists(Long id) {
        if (bpmDeviceMaintanenceModuleRelationMapper.selectById(id) == null) {
            throw exception(DEVICE_MAINTANENCE_MODULE_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public BpmDeviceMaintanenceModuleRelationDO getDeviceMaintanenceModuleRelation(Long id) {
        return bpmDeviceMaintanenceModuleRelationMapper.selectById(id);
    }

    @Override
    public List<BpmDeviceMaintanenceModuleRelationDO> getDeviceMaintanenceModuleRelationList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return bpmDeviceMaintanenceModuleRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<BpmDeviceMaintanenceModuleRelationDO> getDeviceMaintanenceModuleRelationPage(BpmDeviceMaintanenceModuleRelationPageReqVO pageReqVO) {
        return bpmDeviceMaintanenceModuleRelationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<BpmDeviceMaintanenceModuleRelationDO> getDeviceMaintanenceModuleRelationList(BpmDeviceMaintanenceModuleRelationExportReqVO exportReqVO) {
        return bpmDeviceMaintanenceModuleRelationMapper.selectList(exportReqVO);
    }

}
