package com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheckmodulerelation;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.BpmDeviceCheckModuleRelationExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.BpmDeviceCheckModuleRelationPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 点检单和设备（腔室）关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceCheckModuleRelationMapper extends BaseMapperX<BpmDeviceCheckModuleRelationDO> {

    default PageResult<BpmDeviceCheckModuleRelationDO> selectPage(BpmDeviceCheckModuleRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmDeviceCheckModuleRelationDO>()
                .eqIfPresent(BpmDeviceCheckModuleRelationDO::getDeviceCheckId, reqVO.getDeviceCheckId())
                .eqIfPresent(BpmDeviceCheckModuleRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(BpmDeviceCheckModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmDeviceCheckModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmDeviceCheckModuleRelationDO::getId));
    }

    default List<BpmDeviceCheckModuleRelationDO> selectList(BpmDeviceCheckModuleRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BpmDeviceCheckModuleRelationDO>()
                .eqIfPresent(BpmDeviceCheckModuleRelationDO::getDeviceCheckId, reqVO.getDeviceCheckId())
                .eqIfPresent(BpmDeviceCheckModuleRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(BpmDeviceCheckModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmDeviceCheckModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmDeviceCheckModuleRelationDO::getId));
    }
    default BpmDeviceCheckModuleRelationDO selectByRelationId(Long checkDOId){
        return selectOne(new LambdaQueryWrapperX<BpmDeviceCheckModuleRelationDO>()
                .eq(BpmDeviceCheckModuleRelationDO::getDeviceCheckId,checkDOId));
    }

}
