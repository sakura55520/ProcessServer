package com.cczn.pms.module.bpm.dal.mysql.treenodebindassignrule;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmTaskAssignRuleDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindassignrule.TreeNodeBindAssignRuleDO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.lang.Nullable;

import java.util.List;

/**
 * Bpm 任务规则 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface TreeNodeBindAssignRuleMapper extends BaseMapperX<TreeNodeBindAssignRuleDO> {

    default List<TreeNodeBindAssignRuleDO> selectListByProcessDefinitionId(Long treeNodeBindId,
                                                                           String processDefinitionId,
                                                                           @Nullable String taskDefinitionKey) {
        return selectList(new LambdaQueryWrapperX<TreeNodeBindAssignRuleDO>()
                .eq(TreeNodeBindAssignRuleDO::getTreeNodeBindId, treeNodeBindId)
                .eq(TreeNodeBindAssignRuleDO::getProcessDefinitionId, processDefinitionId)
                .eqIfPresent(TreeNodeBindAssignRuleDO::getTaskDefinitionKey, taskDefinitionKey)
        );
    }


    default List<TreeNodeBindAssignRuleDO> selectListByModelId(Long bindTreeNodeId,
                                                               String modelId) {
        return selectList(new LambdaQueryWrapperX<TreeNodeBindAssignRuleDO>()
                .eq(TreeNodeBindAssignRuleDO::getTreeNodeBindId, bindTreeNodeId)
                .eq(TreeNodeBindAssignRuleDO::getModelId, modelId)
                .eq(TreeNodeBindAssignRuleDO::getProcessDefinitionId,
                        BpmTaskAssignRuleDO.PROCESS_DEFINITION_ID_NULL));
    }


    default TreeNodeBindAssignRuleDO selectListByModelIdAndTaskDefinitionKey(Long treeNodeBindId,
                                                                             String modelId,
                                                                             String taskDefinitionKey) {
        return selectOne(new LambdaQueryWrapperX<TreeNodeBindAssignRuleDO>()
                .eq(TreeNodeBindAssignRuleDO::getTreeNodeBindId, treeNodeBindId)
                .eq(TreeNodeBindAssignRuleDO::getModelId, modelId)
                .eq(TreeNodeBindAssignRuleDO::getProcessDefinitionId,
                        BpmTaskAssignRuleDO.PROCESS_DEFINITION_ID_NULL)
                .eq(TreeNodeBindAssignRuleDO::getTaskDefinitionKey, taskDefinitionKey));
    }

    default void deleteByBindId(Long treeNodeBindId) {
        delete(new LambdaQueryWrapperX<TreeNodeBindAssignRuleDO>()
                .eq(TreeNodeBindAssignRuleDO::getTreeNodeBindId, treeNodeBindId));
    }
}
