package com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanencemodulerelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo.*;

/**
 * 保养单和设备（腔室）关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceMaintanenceModuleRelationMapper extends BaseMapperX<BpmDeviceMaintanenceModuleRelationDO> {

    default PageResult<BpmDeviceMaintanenceModuleRelationDO> selectPage(BpmDeviceMaintanenceModuleRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmDeviceMaintanenceModuleRelationDO>()
                .eqIfPresent(BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId, reqVO.getDeviceMaintanenceId())
                .eqIfPresent(BpmDeviceMaintanenceModuleRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(BpmDeviceMaintanenceModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmDeviceMaintanenceModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmDeviceMaintanenceModuleRelationDO::getId));
    }

    default List<BpmDeviceMaintanenceModuleRelationDO> selectList(BpmDeviceMaintanenceModuleRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BpmDeviceMaintanenceModuleRelationDO>()
                .eqIfPresent(BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId, reqVO.getDeviceMaintanenceId())
                .eqIfPresent(BpmDeviceMaintanenceModuleRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(BpmDeviceMaintanenceModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmDeviceMaintanenceModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmDeviceMaintanenceModuleRelationDO::getId));
    }

    default BpmDeviceMaintanenceModuleRelationDO selectByRelationId(Long maintanenceDOId){
        return selectOne(new LambdaQueryWrapperX<BpmDeviceMaintanenceModuleRelationDO>()
                .eq(BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,maintanenceDOId));
    }

}
