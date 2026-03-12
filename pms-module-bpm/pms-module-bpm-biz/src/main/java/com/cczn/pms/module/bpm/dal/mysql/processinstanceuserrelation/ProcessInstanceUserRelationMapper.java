package com.cczn.pms.module.bpm.dal.mysql.processinstanceuserrelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.*;

/**
 * 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ProcessInstanceUserRelationMapper extends BaseMapperX<ProcessInstanceUserRelationDO> {

    default PageResult<ProcessInstanceUserRelationDO> selectPage(ProcessInstanceUserRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProcessInstanceUserRelationDO>()
                .eqIfPresent(ProcessInstanceUserRelationDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ProcessInstanceUserRelationDO::getUserId, reqVO.getUserId())
                .betweenIfPresent(ProcessInstanceUserRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProcessInstanceUserRelationDO::getId));
    }

    default List<ProcessInstanceUserRelationDO> selectList(ProcessInstanceUserRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProcessInstanceUserRelationDO>()
                .eqIfPresent(ProcessInstanceUserRelationDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ProcessInstanceUserRelationDO::getUserId, reqVO.getUserId())
                .betweenIfPresent(ProcessInstanceUserRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProcessInstanceUserRelationDO::getId));
    }

}
