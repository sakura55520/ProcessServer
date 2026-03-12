package com.cczn.pms.module.bpm.dal.mysql.bpmmodelmodulerelation;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmmodelmodulerelation.BpmModelModuleRelationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 流程定义 和设备（腔室）关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface BpmModelModuleRelationMapper extends BaseMapperX<BpmModelModuleRelationDO> {

    default PageResult<BpmModelModuleRelationDO> selectPage(BpmModelModuleRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmModelModuleRelationDO>()
                .eqIfPresent(BpmModelModuleRelationDO::getProcessTreeId, reqVO.getProcessTreeId())
                .eqIfPresent(BpmModelModuleRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(BpmModelModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmModelModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmModelModuleRelationDO::getId));
    }

    default List<BpmModelModuleRelationDO> selectList(BpmModelModuleRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BpmModelModuleRelationDO>()
                .eqIfPresent(BpmModelModuleRelationDO::getProcessTreeId, reqVO.getProcessTreeId())
                .eqIfPresent(BpmModelModuleRelationDO::getEqpId, reqVO.getEqpId())
                .eqIfPresent(BpmModelModuleRelationDO::getFlowKey, reqVO.getFlowKey())
                .likeIfPresent(BpmModelModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmModelModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmModelModuleRelationDO::getId));
    }

    default BpmModelModuleRelationDO selectOne(Long eqpId,
                                               Long processTreeId) {
        return selectOne(BpmModelModuleRelationDO::getProcessTreeId, processTreeId,
                BpmModelModuleRelationDO::getEqpId, eqpId
        );
    }


    default int deleteByModel(BpmModelModuleRelationDO reqVO) {
        return delete(new LambdaQueryWrapperX<BpmModelModuleRelationDO>()
                .eqIfPresent(BpmModelModuleRelationDO::getProcessTreeId, reqVO.getProcessTreeId())
                .eqIfPresent(BpmModelModuleRelationDO::getEqpId, reqVO.getEqpId())
                .eqIfPresent(BpmModelModuleRelationDO::getFlowKey,reqVO.getFlowKey())
                .likeIfPresent(BpmModelModuleRelationDO::getEqpName, reqVO.getEqpName()));
    }

}
