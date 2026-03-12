package com.cczn.pms.module.bpm.service.definition;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.enums.CommonStatusEnum;
import com.cczn.pms.framework.common.util.collection.CollectionUtils;
import com.cczn.pms.framework.common.util.object.ObjectUtils;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.framework.flowable.core.util.BpmnModelUtils;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.rule.BpmBindTaskAssignRuleVO;
import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.TreeNodeBindExportReqVO;
import com.cczn.pms.module.bpm.convert.definition.BpmTaskAssignRuleConvert;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmTaskAssignRuleDO;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmUserGroupDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindassignrule.TreeNodeBindAssignRuleDO;
import com.cczn.pms.module.bpm.dal.mysql.definition.BpmTaskAssignRuleMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebind.TreeNodeBindMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindassignrule.TreeNodeBindAssignRuleMapper;
import com.cczn.pms.module.bpm.enums.DictTypeConstants;
import com.cczn.pms.module.bpm.enums.definition.BpmTaskAssignRuleTypeEnum;
import com.cczn.pms.module.bpm.framework.flowable.core.behavior.script.BpmTaskAssignScript;
import com.cczn.pms.module.bpm.service.definition.dto.TaskUserDto;
import com.cczn.pms.module.system.api.dept.DeptApi;
import com.cczn.pms.module.system.api.dept.PostApi;
import com.cczn.pms.module.system.api.dict.DictDataApi;
import com.cczn.pms.module.system.api.permission.RoleApi;
import com.cczn.pms.module.system.api.user.AdminUserApi;
import com.cczn.pms.module.system.api.user.CalculateUserApi;
import com.cczn.pms.module.system.api.user.dto.AdminUserRespDTO;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.bpmn.model.UserTask;
import org.flowable.common.engine.api.FlowableException;
import org.flowable.engine.delegate.DelegateExecution;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import javax.annotation.Resource;

import static cn.hutool.core.text.CharSequenceUtil.format;
import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.framework.common.util.collection.CollectionUtils.convertMap;
import static com.cczn.pms.framework.common.util.json.JsonUtils.toJsonString;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

/**
 * BPM 任务分配规则 Service 实现类
 *
 * @author qiukeren
 */
@Service
@Validated
@Slf4j
public class BpmBindTaskAssignRuleServiceImpl implements BpmBindTaskAssignRuleService {

    @Resource
    private TreeNodeBindAssignRuleMapper treeNodeBindAssignRuleMapper;
    @Resource
    @Lazy // 解决循环依赖
    private BpmModelService modelService;
    @Resource
    @Lazy // 解决循环依赖
    private BpmProcessDefinitionService processDefinitionService;
    @Resource
    private BpmTaskAssignRuleMapper bpmTaskAssignRuleMapper;
    @Resource
    private BpmUserGroupService userGroupService;
    @Resource
    private RoleApi roleApi;
    @Resource
    private DeptApi deptApi;
    @Resource
    private PostApi postApi;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private CalculateUserApi calculateUserApi;
//    @Resource
//    private BpmProcessInstanceExtMapper processInstanceExtMapper;

    @Resource
    private TreeNodeBindMapper treeNodeBindMapper;
    /**
     * 任务分配脚本
     */
    private Map<Long, BpmTaskAssignScript> scriptMap = Collections.emptyMap();

    @Resource
    public void setScripts(List<BpmTaskAssignScript> scripts) {
        this.scriptMap = convertMap(scripts, script -> script.getEnum().getId());
    }

    //    @Override
//    public List<TreeNodeBindAssignRuleDO> getTaskAssignRuleListByProcessDefinitionId(String processDefinitionId,
//                                                                                     String taskDefinitionKey) {
//        return taskRuleMapper.selectListByProcessDefinitionId(processDefinitionId, taskDefinitionKey);
//    }
//
//    @Override
//    public List<TreeNodeBindAssignRuleDO> getTaskAssignRuleListByModelId(String modelId) {
//        return taskRuleMapper.selectListByModelId(modelId);
//    }
    @Override
    public List<TreeNodeBindAssignRuleDO> getTaskAssignRuleListByProcessDefinitionId(Long bindTreeNodeId
            , String processDefinitionId,
                                                                                     String taskDefinitionKey) {
        return treeNodeBindAssignRuleMapper.selectListByProcessDefinitionId(bindTreeNodeId,
                processDefinitionId, taskDefinitionKey);
    }


    public List<BpmTaskAssignRuleDO> getOriginTaskAssignRuleListByProcessDefinitionId(Long bindTreeNodeId
            , String processDefinitionId,
                                                                                      String taskDefinitionKey) {
        return bpmTaskAssignRuleMapper.selectListByProcessDefinitionId(processDefinitionId, taskDefinitionKey);
    }


    @Override
    public List<TreeNodeBindAssignRuleDO> getTaskAssignRuleListByModelId(Long bindTreeNodeId,
                                                                         String modelId) {
        return treeNodeBindAssignRuleMapper.selectListByModelId(bindTreeNodeId,
                modelId);
    }


//    @Override
//    public List<BpmBindTaskAssignRuleRespVO> getTaskAssignRuleList(String modelId, String processDefinitionId) {
//        // 获得规则
//        List<TreeNodeBindAssignRuleDO> rules = Collections.emptyList();
//        BpmnModel model = null;
//        if (StrUtil.isNotEmpty(modelId)) {
//            rules = getTaskAssignRuleListByModelId(modelId);
//            model = modelService.getBpmnModel(modelId);
//        } else if (StrUtil.isNotEmpty(processDefinitionId)) {
//            rules = getTaskAssignRuleListByProcessDefinitionId(processDefinitionId, null);
//            model = processDefinitionService.getBpmnModel(processDefinitionId);
//        }
//        if (model == null) {
//            return Collections.emptyList();
//        }
//        // 获得用户任务，只有用户任务才可以设置分配规则
//        List<UserTask> userTasks = BpmnModelUtils.getBpmnModelElements(model, UserTask.class);
//        if (CollUtil.isEmpty(userTasks)) {
//            return Collections.emptyList();
//        }
//        // 转换数据
//        return BpmTaskAssignRuleConvert.INSTANCE.convertList(userTasks, rules);
//    }

    @Override
    public List<BpmBindTaskAssignRuleVO> getTaskAssignRuleList(Long treeNodeId, String modelId,
                                                               String processDefinitionId) {
        // 获得规则
        List<TreeNodeBindAssignRuleDO> rules = Collections.emptyList();
        BpmnModel model = null;
        if (StrUtil.isNotEmpty(modelId)) {
            rules = getTaskAssignRuleListByModelId(treeNodeId, modelId);
            model = modelService.getBpmnModel(modelId);
        } else if (StrUtil.isNotEmpty(processDefinitionId)) {
            rules = getTaskAssignRuleListByProcessDefinitionId(treeNodeId, processDefinitionId,
                    null);
            model = processDefinitionService.getBpmnModel(processDefinitionId);
        }
        if (model == null) {
            return Collections.emptyList();
        }
        // 获得用户任务，只有用户任务才可以设置分配规则
        List<UserTask> userTasks = BpmnModelUtils.getBpmnModelElements(model, UserTask.class);
        if (CollUtil.isEmpty(userTasks)) {
            return Collections.emptyList();
        }
        // 转换数据
        return BpmTaskAssignRuleConvert.INSTANCE.convertList2(userTasks, rules);
    }


//    @Override
//    public Long createTaskAssignRule(@Valid BpmBindTaskAssignRuleCreateReqVO reqVO) {
//        // 校验参数
//        validTaskAssignRuleOptions(reqVO.getType(), reqVO.getOptions());
//        // 校验是否已经配置
//        TreeNodeBindAssignRuleDO existRule =
//                treeNodeBindAssignRuleMapper.selectListByModelIdAndTaskDefinitionKey(reqVO.getTreeNodeBindId(),
//                        reqVO.getModelId(),
//                        reqVO.getTaskDefinitionKey());
//        if (existRule != null) {
//            throw exception(TASK_ASSIGN_RULE_EXISTS, reqVO.getModelId(), reqVO.getTaskDefinitionKey());
//        }
//
//        // 存储
//        TreeNodeBindAssignRuleDO rule = BpmTaskAssignRuleConvert.INSTANCE.convert(reqVO)
//                .setProcessDefinitionId(TreeNodeBindAssignRuleDO.PROCESS_DEFINITION_ID_NULL); // 只有流程模型，才允许新建
//        treeNodeBindAssignRuleMapper.insert(rule);
//        return rule.getId();
//    }

//    @Override
//    public void updateTaskAssignRule(@Valid BpmBindTaskAssignRuleVO reqVO) {
//        // 校验参数
//        validTaskAssignRuleOptions(reqVO.getType(), reqVO.getOptions());
//        // 校验是否存在
//        TreeNodeBindAssignRuleDO existRule = treeNodeBindAssignRuleMapper.selectById(reqVO.getId());
//        if (existRule == null) {
//            throw exception(TASK_ASSIGN_RULE_NOT_EXISTS);
//        }
//        // 只允许修改流程模型的规则
//        if (!Objects.equals(TreeNodeBindAssignRuleDO.PROCESS_DEFINITION_ID_NULL, existRule.getProcessDefinitionId())) {
//            throw exception(TASK_UPDATE_FAIL_NOT_MODEL);
//        }
//
//        // 执行更新
//        treeNodeBindAssignRuleMapper.updateById(BpmTaskAssignRuleConvert.INSTANCE.convert(reqVO));
//    }

//    @Override
//    public boolean isTaskAssignRulesEquals(String modelId, String processDefinitionId) {
//        // 调用 VO 接口的原因是，过滤掉流程模型不需要的规则，保持和 copyTaskAssignRules 方法的一致性
//        List<BpmBindTaskAssignRuleRespVO> modelRules = getTaskAssignRuleList(modelId, null);
//        List<BpmBindTaskAssignRuleRespVO> processInstanceRules = getTaskAssignRuleList(null, processDefinitionId);
//        if (modelRules.size() != processInstanceRules.size()) {
//            return false;
//        }
//
//        // 遍历，匹配对应的规则
//        Map<String, BpmBindTaskAssignRuleRespVO> processInstanceRuleMap =
//                CollectionUtils.convertMap(processInstanceRules, BpmBindTaskAssignRuleRespVO::getTaskDefinitionKey);
//        for (BpmBindTaskAssignRuleRespVO modelRule : modelRules) {
//            BpmBindTaskAssignRuleRespVO processInstanceRule =
//                    processInstanceRuleMap.get(modelRule.getTaskDefinitionKey());
//            if (processInstanceRule == null) {
//                return false;
//            }
//            if (!ObjectUtil.equals(modelRule.getType(), processInstanceRule.getType()) ||
//                    !ObjectUtil.equal(modelRule.getOptions(), processInstanceRule.getOptions()) ||
//                    !ObjectUtil.equal(modelRule.getNotificationKey(), processInstanceRule.getNotificationKey())
//            ) {
//                return false;
//            }
//        }
//        return true;
//    }

    @Override
    public void copyTaskAssignRules(String fromModelId, String toProcessDefinitionId) {
        List<TreeNodeBindDO> treeNodeBindDOS =
                treeNodeBindMapper.selectList(new TreeNodeBindExportReqVO().setModelId(fromModelId));

        treeNodeBindDOS.forEach(treeNodeBindDO -> {
            List<BpmBindTaskAssignRuleVO> rules =
                    getTaskAssignRuleList(treeNodeBindDO.getId(), fromModelId, null);
            if (CollUtil.isEmpty(rules)) {
                return;
            }
            // 开始复制
            List<TreeNodeBindAssignRuleDO> newRules = BpmTaskAssignRuleConvert.INSTANCE.convertList2(rules);
            newRules.forEach(rule -> rule.setProcessDefinitionId(toProcessDefinitionId).setId(null).setCreateTime(null)
                    .setUpdateTime(null));
            treeNodeBindAssignRuleMapper.insertBatch(newRules);
        });
    }

    @Override
    public void checkTaskAssignRuleAllConfig(String modelId) {
        List<TreeNodeBindDO> treeNodeBindDOS =
                treeNodeBindMapper.selectList(new TreeNodeBindExportReqVO().setModelId(modelId));
        treeNodeBindDOS.forEach(treeNodeBindDO -> {
            // 一个用户任务都没配置，所以无需配置规则
            List<BpmBindTaskAssignRuleVO> taskAssignRules =
                    getTaskAssignRuleList(treeNodeBindDO.getId(), modelId, null);
            if (CollUtil.isEmpty(taskAssignRules)) {
                return;
            }
            // 校验未配置规则的任务
            taskAssignRules.forEach(rule -> {
                if (CollUtil.isEmpty(rule.getOptions())) {
                    throw exception(MODEL_DEPLOY_FAIL_TASK_ASSIGN_RULE_NOT_CONFIG, rule.getTaskDefinitionName());
                }
            });
        });

    }

    private void validTaskAssignRuleOptions(Integer type, Set<Long> options) {
        if (Objects.equals(type, BpmTaskAssignRuleTypeEnum.ROLE.getType())) {
            roleApi.validRoleList(options);
        } else if (ObjectUtils.equalsAny(type, BpmTaskAssignRuleTypeEnum.DEPT_MEMBER.getType(),
                BpmTaskAssignRuleTypeEnum.DEPT_LEADER.getType())) {
            deptApi.validateDeptList(options);
        } else if (Objects.equals(type, BpmTaskAssignRuleTypeEnum.POST.getType())) {
            postApi.validPostList(options);
        } else if (Objects.equals(type, BpmTaskAssignRuleTypeEnum.USER.getType())) {
            adminUserApi.validateUserList(options);
        } else if (Objects.equals(type, BpmTaskAssignRuleTypeEnum.USER_GROUP.getType())) {
            userGroupService.validUserGroups(options);
        } else if (Objects.equals(type, BpmTaskAssignRuleTypeEnum.SCRIPT.getType())) {
            dictDataApi.validateDictDataList(DictTypeConstants.TASK_ASSIGN_SCRIPT,
                    CollectionUtils.convertSet(options, String::valueOf));
        } else {
            throw new IllegalArgumentException(format("未知的规则类型({})", type));
        }
    }

    @Override
    @DataPermission(enable = false) // 忽略数据权限，不然分配会存在问题
    public Set<Long> calculateTaskCandidateUsers(DelegateExecution execution) {
        TreeNodeBindAssignRuleDO rule = getTaskRule(execution);
        return calculateTaskCandidateUsers(execution, rule);
    }

    @VisibleForTesting
    TreeNodeBindAssignRuleDO getTaskRule(DelegateExecution execution) {
        Long treeNodeBindId = Convert.toLong(execution.getVariable("treeNodeBindId"));
        if (treeNodeBindId != null) {
            List<TreeNodeBindAssignRuleDO> taskRules = getTaskAssignRuleListByProcessDefinitionId(
                    treeNodeBindId, execution.getProcessDefinitionId(),
                    execution.getCurrentActivityId());
            if (CollUtil.isEmpty(taskRules)) {
                throw new FlowableException(format("流程任务({}/{}/{}) 找不到符合的任务规则",
                        execution.getId(), execution.getProcessDefinitionId(), execution.getCurrentActivityId()));
            }
            if (taskRules.size() > 1) {
                throw new FlowableException(format("流程任务({}/{}/{}) 找到过多任务规则({})",
                        execution.getId(), execution.getProcessDefinitionId(), execution.getCurrentActivityId()));
            }
            return taskRules.get(0);
        } else {
            List<BpmTaskAssignRuleDO> taskRules =
                    getOriginTaskAssignRuleListByProcessDefinitionId(
                            treeNodeBindId, execution.getProcessDefinitionId(),
                            execution.getCurrentActivityId());

            if (CollUtil.isEmpty(taskRules)) {
                throw new FlowableException(format("流程任务({}/{}/{}) 找不到符合的任务规则",
                        execution.getId(), execution.getProcessDefinitionId(), execution.getCurrentActivityId()));
            }
            if (taskRules.size() > 1) {
                throw new FlowableException(format("流程任务({}/{}/{}) 找到过多任务规则({})",
                        execution.getId(), execution.getProcessDefinitionId(), execution.getCurrentActivityId()));
            }
            TreeNodeBindAssignRuleDO res = new TreeNodeBindAssignRuleDO();
            BeanUtils.copyProperties(taskRules.get(0), res);
            return res;
        }

    }

    //该接口仅由三个工单进行调用，要想个办法统一掉
    @Override
    public List<TaskUserDto> getUserIds(Long treeNodeBindId, String processDefinitionId,String processInstanceId) {
        List<BpmBindTaskAssignRuleVO> rules =
                getTaskAssignRuleList(treeNodeBindId, null, processDefinitionId);

        List<TaskUserDto> res = new ArrayList<>();
        rules.forEach(rule2 -> {
            Set<Long> assigneeUserIds = new HashSet<>();
            if (rule2 == null) {
                return;
            }
            TreeNodeBindAssignRuleDO rule =
                    BpmTaskAssignRuleConvert.INSTANCE.convert(rule2);
            if (Objects.equals(BpmTaskAssignRuleTypeEnum.ROLE.getType(), rule.getType())) {
                assigneeUserIds =
                        calculateUserApi.calculateTaskCandidateUsersByRole(rule.getOptions());
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.DEPT_MEMBER.getType(), rule.getType())) {
                assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByDeptMember(rule.getOptions());
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.DEPT_LEADER.getType(), rule.getType())) {
                assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByDeptLeader(rule.getOptions());
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.POST.getType(), rule.getType())) {
                assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByPost(rule.getOptions());
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.USER.getType(), rule.getType())) {
                assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByUser(rule.getOptions());
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.USER_GROUP.getType(), rule.getType())) {
                assigneeUserIds = calculateTaskCandidateUsersByUserGroup(rule);
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.SCRIPT.getType(), rule.getType())) {
                assigneeUserIds = calculateTaskCandidateUsersByScript(processInstanceId, rule);
            }
            TaskUserDto dto =
                    new TaskUserDto().setUserIds(assigneeUserIds).setRule(rule2);
            res.add(dto);
        });
        return res;
    }

    @VisibleForTesting
    Set<Long> calculateTaskCandidateUsers(DelegateExecution execution, TreeNodeBindAssignRuleDO rule) {
        Set<Long> assigneeUserIds = null;
        if (Objects.equals(BpmTaskAssignRuleTypeEnum.ROLE.getType(), rule.getType())) {
            assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByRole(rule.getOptions());
        } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.DEPT_MEMBER.getType(), rule.getType())) {
            assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByDeptMember(rule.getOptions());
        } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.DEPT_LEADER.getType(), rule.getType())) {
            assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByDeptLeader(rule.getOptions());
        } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.POST.getType(), rule.getType())) {
            assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByPost(rule.getOptions());
        } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.USER.getType(), rule.getType())) {
            assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByUser(rule.getOptions());
        } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.USER_GROUP.getType(), rule.getType())) {
            assigneeUserIds = calculateTaskCandidateUsersByUserGroup(rule);
        } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.SCRIPT.getType(), rule.getType())) {
            assigneeUserIds = calculateTaskCandidateUsersByScript(execution.getProcessInstanceId(), rule);
        }

        // 移除被禁用的用户
        removeDisableUsers(assigneeUserIds);
        // 如果候选人为空，抛出异常
        if (CollUtil.isEmpty(assigneeUserIds)) {
            log.error("[calculateTaskCandidateUsers][流程任务({}/{}/{}) 任务规则({}) 找不到候选人]", execution.getId(),
                    execution.getProcessDefinitionId(), execution.getCurrentActivityId(), toJsonString(rule));
            throw exception(TASK_CREATE_FAIL_NO_CANDIDATE_USER);
        }
        return assigneeUserIds;
    }

    private Set<Long> calculateTaskCandidateUsersByUserGroup(TreeNodeBindAssignRuleDO rule) {
        List<BpmUserGroupDO> userGroups = userGroupService.getUserGroupList(rule.getOptions());
        Set<Long> userIds = new HashSet<>();
        userGroups.forEach(group -> userIds.addAll(group.getMemberUserIds()));
        return userIds;
    }

    private Set<Long> calculateTaskCandidateUsersByScript(String processInstanceId,
                                                          TreeNodeBindAssignRuleDO rule) {
        // 获得对应的脚本
        List<BpmTaskAssignScript> scripts = new ArrayList<>(rule.getOptions().size());
        rule.getOptions().forEach(id -> {
            BpmTaskAssignScript script = scriptMap.get(id);
            if (script == null) {
                throw exception(TASK_ASSIGN_SCRIPT_NOT_EXISTS, id);
            }
            scripts.add(script);
        });
        // 逐个计算任务
        Set<Long> userIds = new HashSet<>();
        scripts.forEach(script -> CollUtil.addAll(userIds,
                script.calculateTaskCandidateUsers(processInstanceId)));
        return userIds;
    }

    @VisibleForTesting
    void removeDisableUsers(Set<Long> assigneeUserIds) {
        if (CollUtil.isEmpty(assigneeUserIds)) {
            return;
        }
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(assigneeUserIds);
        assigneeUserIds.removeIf(id -> {
            AdminUserRespDTO user = userMap.get(id);
            return user == null || !CommonStatusEnum.ENABLE.getStatus().equals(user.getStatus());
        });
    }


    @Override
    public void deleteByBindId(Long treeNodeBindId) {
        treeNodeBindAssignRuleMapper.deleteByBindId(treeNodeBindId);
    }
}
