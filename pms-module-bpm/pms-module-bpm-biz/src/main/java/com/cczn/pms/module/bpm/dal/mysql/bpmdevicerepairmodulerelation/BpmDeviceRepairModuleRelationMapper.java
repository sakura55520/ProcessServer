package com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepairmodulerelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo.*;

/**
 * 维修单和设备（腔室）关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceRepairModuleRelationMapper extends BaseMapperX<BpmDeviceRepairModuleRelationDO> {

    default PageResult<BpmDeviceRepairModuleRelationDO> selectPage(BpmDeviceRepairModuleRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmDeviceRepairModuleRelationDO>()
                .eqIfPresent(BpmDeviceRepairModuleRelationDO::getDeviceRepairId, reqVO.getDeviceRepairId())
                .eqIfPresent(BpmDeviceRepairModuleRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(BpmDeviceRepairModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmDeviceRepairModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmDeviceRepairModuleRelationDO::getId));
    }

    default List<BpmDeviceRepairModuleRelationDO> selectList(BpmDeviceRepairModuleRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BpmDeviceRepairModuleRelationDO>()
                .eqIfPresent(BpmDeviceRepairModuleRelationDO::getDeviceRepairId, reqVO.getDeviceRepairId())
                .eqIfPresent(BpmDeviceRepairModuleRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(BpmDeviceRepairModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmDeviceRepairModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmDeviceRepairModuleRelationDO::getId));
    }

    default BpmDeviceRepairModuleRelationDO selectByRelationId(Long repairDOId){
        return selectOne(new LambdaQueryWrapperX<BpmDeviceRepairModuleRelationDO>()
                .eq(BpmDeviceRepairModuleRelationDO::getDeviceRepairId,repairDOId));
    }

}
