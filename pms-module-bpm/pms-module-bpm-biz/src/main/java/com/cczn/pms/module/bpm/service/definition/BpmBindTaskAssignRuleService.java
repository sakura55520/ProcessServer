package com.cczn.pms.module.bpm.service.definition;

import com.cczn.pms.module.bpm.controller.admin.definition.vo.rule.BpmBindTaskAssignRuleVO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindassignrule.TreeNodeBindAssignRuleDO;
import com.cczn.pms.module.bpm.service.definition.dto.TaskUserDto;
import org.flowable.engine.delegate.DelegateExecution;
import org.springframework.lang.Nullable;

import java.util.List;
import java.util.Set;

/**
 * BPM 任务分配规则 Service 接口
 * <p>
 * PMS
 */
public interface BpmBindTaskAssignRuleService {

    /**
     * 获得流程定义的任务分配规则数组
     *
     * @param processDefinitionId 流程定义的编号
     * @param taskDefinitionKey   流程任务定义的 Key。允许空
     * @return 任务规则数组
     */
//    List<TreeNodeBindAssignRuleDO> getTaskAssignRuleListByProcessDefinitionId(String processDefinitionId,
//                                                                              @Nullable String taskDefinitionKey);

    List<TreeNodeBindAssignRuleDO> getTaskAssignRuleListByProcessDefinitionId(Long treeNodeBindId
            , String processDefinitionId, @Nullable String taskDefinitionKey);

    /**
     * 获得流程模型的任务规则数组
     *
     * @param modelId 流程模型的编号
     * @return 任务规则数组
     */
    List<TreeNodeBindAssignRuleDO> getTaskAssignRuleListByModelId(Long bindTreeNodeId,
                                                                  String modelId);

    /**
     * 获得流程定义的任务分配规则数组
     *
     * @param modelId             流程模型的编号
     * @param processDefinitionId 流程定义的编号
     * @return 任务规则数组
     */
//    List<BpmBindTaskAssignRuleRespVO> getTaskAssignRuleList(String modelId, String processDefinitionId);

    List<BpmBindTaskAssignRuleVO> getTaskAssignRuleList(Long bindTreeNodeId, String modelId,
                                                        String processDefinitionId);

    void checkTaskAssignRuleAllConfig(String id);

    /**
     * 计算当前执行任务的处理人
     *
     * @param execution 执行任务
     * @return 处理人的编号数组
     */
    Set<Long> calculateTaskCandidateUsers(DelegateExecution execution);


    List<TaskUserDto> getUserIds(Long treeNodeBindId, String processDefinitionId,String processInstanceId);

    void copyTaskAssignRules(String modelId, String processDefinitionId);

    void deleteByBindId(Long treeNodeBindId);
}
