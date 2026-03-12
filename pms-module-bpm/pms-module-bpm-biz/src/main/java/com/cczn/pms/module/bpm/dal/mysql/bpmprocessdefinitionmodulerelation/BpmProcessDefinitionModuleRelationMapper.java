package com.cczn.pms.module.bpm.dal.mysql.bpmprocessdefinitionmodulerelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationDO;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo.*;

/**
 * 流程定义 和设备（腔室）关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface BpmProcessDefinitionModuleRelationMapper extends BaseMapperX<BpmProcessDefinitionModuleRelationDO> {

    default PageResult<BpmProcessDefinitionModuleRelationDO> selectPage(BpmProcessDefinitionModuleRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmProcessDefinitionModuleRelationDO>()
                .eqIfPresent(BpmProcessDefinitionModuleRelationDO::getProcessDefinitionId, reqVO.getProcessDefinitionId())
                .eqIfPresent(BpmProcessDefinitionModuleRelationDO::getProcessDefinitionExtId, reqVO.getProcessDefinitionExtId())
                .eqIfPresent(BpmProcessDefinitionModuleRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(BpmProcessDefinitionModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmProcessDefinitionModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmProcessDefinitionModuleRelationDO::getId));
    }

    default List<BpmProcessDefinitionModuleRelationDO> selectList(BpmProcessDefinitionModuleRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BpmProcessDefinitionModuleRelationDO>()
                .eqIfPresent(BpmProcessDefinitionModuleRelationDO::getProcessDefinitionId, reqVO.getProcessDefinitionId())
                .eqIfPresent(BpmProcessDefinitionModuleRelationDO::getProcessDefinitionExtId, reqVO.getProcessDefinitionExtId())
                .eqIfPresent(BpmProcessDefinitionModuleRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(BpmProcessDefinitionModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(BpmProcessDefinitionModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmProcessDefinitionModuleRelationDO::getId));
    }

}
