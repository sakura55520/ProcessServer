package com.cczn.pms.module.bpm.service.task;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.framework.common.util.number.NumberUtils;
import com.cczn.pms.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.cczn.pms.module.bpm.controller.admin.task.vo.instance.*;
import com.cczn.pms.module.bpm.convert.task.BpmProcessInstanceConvert;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmProcessDefinitionExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmProcessInstanceExtDO;
import com.cczn.pms.module.bpm.dal.mysql.definition.BpmProcessDefinitionExtMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmProcessInstanceExtMapper;
import com.cczn.pms.module.bpm.enums.ErrorCodeConstants;
import com.cczn.pms.module.bpm.enums.definition.MqTypeEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceDeleteReasonEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceResultEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEventPublisher;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.bpm.service.definition.BpmProcessDefinitionService;
import com.cczn.pms.module.system.api.dept.DeptApi;
import com.cczn.pms.module.system.api.dept.dto.DeptRespDTO;
import com.cczn.pms.module.system.api.user.AdminUserApi;
import com.cczn.pms.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.flowable.common.engine.impl.identity.Authentication;
import org.flowable.engine.HistoryService;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.delegate.event.FlowableCancelledEvent;
import org.flowable.engine.history.HistoricActivityInstance;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import javax.annotation.Resource;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.util.collection.CollectionUtils.convertList;

/**
 * 流程实例 Service 实现类
 * <p>
 * ProcessDefinition & ProcessInstance & Execution & Task 的关系：
 * 1. <a href="https://blog.csdn.net/bobozai86/article/details/105210414" />
 * <p>
 * HistoricProcessInstance & ProcessInstance 的关系：
 * 1. <a href=" https://my.oschina.net/843294669/blog/71902" />
 * <p>
 * 简单来说，前者 = 历史 + 运行中的流程实例，后者仅是运行中的流程实例
 * <p>
 * PMS
 *
 * @author qiukeren
 */
@Service
@Validated
@Slf4j
public class BpmProcessInstanceServiceImpl implements BpmProcessInstanceService {

    @Resource
    private RuntimeService runtimeService;
    @Resource
    private BpmProcessInstanceExtMapper processInstanceExtMapper;
    @Resource
    @Lazy // 解决循环依赖
    private BpmTaskService taskService;
    @Resource
    private BpmProcessDefinitionService processDefinitionService;
    @Resource
    private HistoryService historyService;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;
    @Resource
    private BpmProcessInstanceResultEventPublisher processInstanceResultEventPublisher;

    @Resource
    @Lazy
    private BpmUtilServiceImpl bpmUtilService;
//    @Resource
//    private BpmMessageService messageService;

    @Override
    public ProcessInstance getProcessInstance(String id) {
        return runtimeService.createProcessInstanceQuery().processInstanceId(id).singleResult();
    }

    @Override
    public List<ProcessInstance> getProcessInstances(Set<String> ids) {
        return runtimeService.createProcessInstanceQuery().processInstanceIds(ids).list();
    }

    @Override
    public PageResult<BpmProcessInstancePageItemRespVO> getMyProcessInstancePage(Long userId, BpmProcessInstanceMyPageReqVO pageReqVO) {
        // 通过 BpmProcessInstanceExtDO 表，先查询到对应的分页
        PageResult<BpmProcessInstanceExtDO> pageResult = processInstanceExtMapper.selectPage(userId, pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return new PageResult<>(pageResult.getTotal());
        }

        // 获得流程 Task Map
        List<String> processInstanceIds = convertList(pageResult.getList(), BpmProcessInstanceExtDO::getProcessInstanceId);
        Map<String, List<Task>> taskMap = taskService.getTaskMapByProcessInstanceIds(processInstanceIds);
        // 转换返回
        return BpmProcessInstanceConvert.INSTANCE.convertPage(pageResult, taskMap);
    }

//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public String createProcessInstance(Long userId, Long treeNodeBindId, Long processTreeId, @Valid BpmProcessInstanceCreateReqVO createReqVO) {
//        // 获得流程定义
//        ProcessDefinition definition = processDefinitionService.getProcessDefinition(createReqVO.getProcessDefinitionId());
//        // 发起流程
//        return createProcessInstance0(userId, treeNodeBindId, processTreeId, definition, createReqVO.getVariables(), null);
//    }

    @Override
    public String createProcessInstance(Long userId, Long treeNodeBindId, Long processTreeId, @Valid BpmProcessInstanceCreateReqDTO createReqDTO) {
        // 获得流程定义
        ProcessDefinition definition = processDefinitionService.getActiveProcessDefinition(createReqDTO.getProcessDefinitionKey());
        // 发起流程
        return createProcessInstance0(userId, treeNodeBindId, processTreeId, definition, createReqDTO.getVariables(), createReqDTO.getBusinessKey());
    }

    @Override
    public BpmProcessInstanceRespVO getProcessInstanceVO(String id) {
        // 获得流程实例
        HistoricProcessInstance processInstance = getHistoricProcessInstance(id);
        if (processInstance == null) {
            return null;
        }
        BpmProcessInstanceExtDO processInstanceExt = processInstanceExtMapper.selectByProcessInstanceId(id);
        Assert.notNull(processInstanceExt, "流程实例拓展({}) 不存在", id);

        // 获得流程定义
        ProcessDefinition processDefinition = processDefinitionService.getProcessDefinition(processInstance.getProcessDefinitionId());
        Assert.notNull(processDefinition, "流程定义({}) 不存在", processInstance.getProcessDefinitionId());
        BpmProcessDefinitionExtDO processDefinitionExt = processDefinitionService.getProcessDefinitionExt(processInstance.getProcessDefinitionId());
        Assert.notNull(processDefinitionExt, "流程定义拓展({}) 不存在", id);
        String bpmnXml = processDefinitionService.getProcessDefinitionBpmnXML(processInstance.getProcessDefinitionId());

        // 获得 User
        AdminUserRespDTO startUser = adminUserApi.getUser(NumberUtils.parseLong(processInstance.getStartUserId()));
        DeptRespDTO dept = null;
        if (startUser != null) {
            dept = deptApi.getDept(startUser.getDeptId());
        }

        String formPermission = getConf(id, processDefinition);

        // 拼接结果
        return BpmProcessInstanceConvert.INSTANCE.convert2(processInstance, processInstanceExt, processDefinition, processDefinitionExt, bpmnXml, startUser, dept, formPermission);
    }

    @Resource
    private BpmActivityService activityService;

    @Resource
    private BpmProcessDefinitionExtMapper processDefinitionExtMapper;
    @Resource
    private RepositoryService repositoryService;

    public String getConf(String processInstanceId, ProcessDefinition processDefinition) {
        List<HistoricActivityInstance> activityList = historyService.createHistoricActivityInstanceQuery().processInstanceId(processInstanceId).list();

        BpmProcessDefinitionExtDO bpmProcessDefinitionExtDO = processDefinitionExtMapper.selectByProcessDefinitionId(processDefinition.getId());

//        return bpmProcessDefinitionExtDO.getFormConf();
        //todo 表单不展示问题
        if (activityList == null || activityList.size() == 0) {
            return bpmProcessDefinitionExtDO.getFormPermission();
        }

//        Model model = repositoryService.getModel(bpmProcessDefinitionExtDO.getModelId());
//
//        String metaInfo = model.getMetaInfo();
//
//        BpmModelMetaInfoRespDTO metaInfoRespDTO = JsonUtils.parseObject(metaInfo, BpmModelMetaInfoRespDTO.class);
//
//        String permissionString = metaInfoRespDTO.getFormPermission();

        String permissionString = bpmProcessDefinitionExtDO.getFormPermission();
        HashMap<String, Object> permissions = JsonUtils.parseObject(permissionString, HashMap.class);

        HistoricActivityInstance activityInstance = activityList.get(activityList.size() - 1);

        String activitiId = activityInstance.getActivityId();
        Object object = permissions.get(activitiId);
        // 兜底conf 有出现没找到对应节点的permission导致表单不展示 找不到的时候随机选一个赋值防止表单不加载
        if (Objects.isNull(object)) {
            for (Map.Entry<String, Object> stringObjectEntry : permissions.entrySet()) {
                object = stringObjectEntry.getValue();
            }
        }
        return JsonUtils.toJsonString(object);
//
    }

    @Override
    public void cancelProcessInstance(Long userId, @Valid BpmProcessInstanceCancelReqVO cancelReqVO) {
        // 校验流程实例存在
        ProcessInstance instance = getProcessInstance(cancelReqVO.getId());
        if (instance == null) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.PROCESS_INSTANCE_CANCEL_FAIL_NOT_EXISTS);
        }
        // 只能取消自己的
        if (!Objects.equals(instance.getStartUserId(), String.valueOf(userId))) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.PROCESS_INSTANCE_CANCEL_FAIL_NOT_SELF);
        }

        // 通过删除流程实例，实现流程实例的取消,
        // 删除流程实例，正则执行任务 ACT_RU_TASK. 任务会被删除。通过历史表查询
        deleteProcessInstance(cancelReqVO.getId(), BpmProcessInstanceDeleteReasonEnum.CANCEL_TASK.format(cancelReqVO.getReason()));
        // 删除报表数据
        bpmUtilService.mqSecondProcess(instance.getProcessInstanceId(), MqTypeEnum.DELETE.getType());
    }

    /**
     * 获得历史的流程实例
     *
     * @param id 流程实例的编号
     * @return 历史的流程实例
     */
    @Override
    public HistoricProcessInstance getHistoricProcessInstance(String id) {
        return historyService.createHistoricProcessInstanceQuery().processInstanceId(id).singleResult();
    }

    @Override
    public List<HistoricProcessInstance> getHistoricProcessInstances(Set<String> ids) {
        return historyService.createHistoricProcessInstanceQuery().processInstanceIds(ids).list();
    }

    @Override
    public void createProcessInstanceExt(ProcessInstance instance) {
        // 获得流程定义
        ProcessDefinition definition = processDefinitionService.getProcessDefinition2(instance.getProcessDefinitionId());
        // 插入 BpmProcessInstanceExtDO 对象
        BpmProcessInstanceExtDO instanceExtDO = new BpmProcessInstanceExtDO().setProcessInstanceId(instance.getId()).setProcessDefinitionId(definition.getId()).setName(instance.getProcessDefinitionName()).setStartUserId(Long.valueOf(instance.getStartUserId())).setCategory(definition.getCategory()).setStatus(BpmProcessInstanceStatusEnum.RUNNING.getStatus()).setResult(BpmProcessInstanceResultEnum.PROCESS.getResult());
        Map<String, Object> variables = instance.getProcessVariables();
        // 填充信息
        saveTreeIdAndBindId(instanceExtDO,variables);
        processInstanceExtMapper.insert(instanceExtDO);
    }

    @Override
    public void updateProcessInstanceExtCancel(FlowableCancelledEvent event) {
        // 判断是否为 Reject 不通过。如果是，则不进行更新.
        // 因为，updateProcessInstanceExtReject 方法，已经进行更新了
        if (BpmProcessInstanceDeleteReasonEnum.isRejectReason((String) event.getCause())) {
            return;
        }

        // 需要主动查询，因为 instance 只有 id 属性
        // 另外，此时如果去查询 ProcessInstance 的话，字段是不全的，所以去查询了 HistoricProcessInstance
        HistoricProcessInstance processInstance = getHistoricProcessInstance(event.getProcessInstanceId());
        // 更新拓展表
        BpmProcessInstanceExtDO instanceExtDO = new BpmProcessInstanceExtDO().setProcessInstanceId(event.getProcessInstanceId()).setEndTime(LocalDateTime.now()) // 由于 ProcessInstance 里没有办法拿到 endTime，所以这里设置
                .setStatus(BpmProcessInstanceStatusEnum.FINISH.getStatus()).setResult(BpmProcessInstanceResultEnum.CANCEL.getResult());
        processInstanceExtMapper.updateByProcessInstanceId(instanceExtDO);

        // 发送流程实例的状态事件
        processInstanceResultEventPublisher.sendProcessInstanceResultEvent(BpmProcessInstanceConvert.INSTANCE.convert(this, processInstance, instanceExtDO.getResult()));
    }

    @Override
    public void updateProcessInstanceExtComplete(ProcessInstance instance) {
        // 需要主动查询，因为 instance 只有 id 属性
        // 另外，此时如果去查询 ProcessInstance 的话，字段是不全的，所以去查询了 HistoricProcessInstance
        HistoricProcessInstance processInstance = getHistoricProcessInstance(instance.getId());
        // 更新拓展表
        BpmProcessInstanceExtDO instanceExtDO = new BpmProcessInstanceExtDO().setProcessInstanceId(instance.getProcessInstanceId()).setEndTime(LocalDateTime.now()) // 由于 ProcessInstance 里没有办法拿到 endTime，所以这里设置
                .setStatus(BpmProcessInstanceStatusEnum.FINISH.getStatus()).setResult(BpmProcessInstanceResultEnum.APPROVE.getResult()); // 如果正常完全，说明审批通过
        processInstanceExtMapper.updateByProcessInstanceId(instanceExtDO);

        // 发送流程被通过的消息
        // messageService.sendMessageWhenProcessInstanceApprove(BpmProcessInstanceConvert.INSTANCE
        // .convert2ApprovedReq(instance));

        // 发送流程实例的状态事件
        processInstanceResultEventPublisher.sendProcessInstanceResultEvent(BpmProcessInstanceConvert.INSTANCE.convert(this, processInstance, instanceExtDO.getResult()));
    }

    private void saveTreeIdAndBindId(BpmProcessInstanceExtDO instanceExtDO,Map<String, Object> variables){
        if (CollUtil.isEmpty(variables)){
            return;
        }
        Long treeNodeBindId = Convert.toLong(variables.get("treeNodeBindId"));
        Long processTreeId = Convert.toLong(variables.get("processTreeId"));
        if (Objects.nonNull(processTreeId)) {
            instanceExtDO.setBpmProcessTreeId(processTreeId);
        }
        if (Objects.nonNull(treeNodeBindId)) {
            instanceExtDO.setTreeNodeBindId(treeNodeBindId);
        }
    }

    @Override
    public void addProcessInstanceFormVariables(String processInstanceId, Map<String, Object> variablesToAdd) {
        BpmProcessInstanceExtDO processInstance = processInstanceExtMapper.selectByProcessInstanceId(processInstanceId);
        if (processInstance == null) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.PROCESS_INSTANCE_NOT_EXISTS);
        }
        Map<String, Object> variables = processInstance.getFormVariables();
        if (variables == null) {
            variables = new HashMap<>();
        }
        variables.putAll(variablesToAdd);
        processInstance.setFormVariables(variables);

        processInstanceExtMapper.updateByProcessInstanceId(processInstance);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProcessInstanceExtReject(String id, String reason) {
        // 需要主动查询，因为 instance 只有 id 属性
        ProcessInstance processInstance = getProcessInstance(id);
        // 删除流程实例，以实现驳回任务时，取消整个审批流程
        deleteProcessInstance(id, StrUtil.format(BpmProcessInstanceDeleteReasonEnum.REJECT_TASK.format(reason)));

        // 更新 status + result
        // 注意，不能和上面的逻辑更换位置。因为 deleteProcessInstance 会触发流程的取消，进而调用 updateProcessInstanceExtCancel 方法，
        // 设置 result 为 BpmProcessInstanceStatusEnum.CANCEL，显然和 result 不一定是一致的
        BpmProcessInstanceExtDO instanceExtDO = new BpmProcessInstanceExtDO().setProcessInstanceId(id).setStatus(BpmProcessInstanceStatusEnum.FINISH.getStatus()).setResult(BpmProcessInstanceResultEnum.REJECT.getResult());
        processInstanceExtMapper.updateByProcessInstanceId(instanceExtDO);

        // 发送流程被不通过的消息
        // messageService.sendMessageWhenProcessInstanceReject(BpmProcessInstanceConvert.INSTANCE
        // .convert2RejectReq(processInstance, reason));

        // 发送流程实例的状态事件
        processInstanceResultEventPublisher.sendProcessInstanceResultEvent(BpmProcessInstanceConvert.INSTANCE.convert(this, processInstance, instanceExtDO.getResult()));
    }

    @Override
    public String getProcessDefinitionBpmnXML(String id) {
        ProcessInstance processInstance = getProcessInstance(id);
        return processDefinitionService.getProcessDefinitionBpmnXML(processInstance.getProcessDefinitionId());
    }

    private void deleteProcessInstance(String id, String reason) {
        runtimeService.deleteProcessInstance(id, reason);
    }

    private String createProcessInstance0(Long userId, Long treeNodeBindId, Long processTreeId, ProcessDefinition definition, Map<String, Object> variables, String businessKey) {
        // 校验流程定义
        if (definition == null) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.PROCESS_DEFINITION_NOT_EXISTS);
        }
        if (definition.isSuspended()) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.PROCESS_DEFINITION_IS_SUSPENDED);
        }

        if (variables == null){
            variables = new HashMap<>();
        }
        variables.put("treeNodeBindId",treeNodeBindId);
        variables.put("processTreeId",processTreeId);

        Authentication.setAuthenticatedUserId(String.valueOf(userId));
        // 创建流程实例
        ProcessInstance instance = runtimeService.createProcessInstanceBuilder().processDefinitionId(definition.getId())
                .businessKey(businessKey).name(definition.getName().trim()).variables(variables)
                .start();
        // 设置流程名字
        runtimeService.setProcessInstanceName(instance.getId(), definition.getName());

        // 补全流程实例的拓展表
        processInstanceExtMapper.updateByProcessInstanceId(new BpmProcessInstanceExtDO()
                .setProcessInstanceId(instance.getId()).setFormVariables(variables)
                .setBpmProcessTreeId(processTreeId).setTreeNodeBindId(treeNodeBindId));
        return instance.getId();
    }

}
