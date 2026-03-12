package com.cczn.pms.module.bpm.framework.flowable.core.listener;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmTaskExtDO;
import com.cczn.pms.module.bpm.enums.definition.MqTypeEnum;
import com.cczn.pms.module.bpm.service.BpmSyncService;
import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.bpm.service.otherprocess.OtherProcessService;
import com.cczn.pms.module.bpm.service.task.BpmActivityService;
import com.cczn.pms.module.bpm.service.task.BpmTaskService;
import com.google.common.collect.ImmutableSet;
import lombok.extern.slf4j.Slf4j;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEntityEvent;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEventType;
import org.flowable.engine.delegate.event.AbstractFlowableEngineEventListener;
import org.flowable.engine.delegate.event.FlowableActivityCancelledEvent;
import org.flowable.engine.history.HistoricActivityInstance;
import org.flowable.task.api.Task;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import javax.annotation.Resource;

/**
 * 监听 {@link org.flowable.task.api.Task} 的开始与完成，创建与更新对应的 {@link BpmTaskExtDO} 记录
 *
 * @author jason
 */
@Component
@Slf4j
public class BpmTaskEventListener extends AbstractFlowableEngineEventListener {

    @Resource
    @Lazy // 解决循环依赖
    private BpmTaskService taskService;

    @Resource
    @Lazy // 解决循环依赖
    private BpmActivityService activityService;


    @Resource
    @Lazy
    private BpmUtilServiceImpl bpmUtilService;

    @Resource
    @Lazy
    private OtherProcessService otherProcessService;

    @Resource
    @Lazy
    private BpmDeviceRepairService deviceRepairService;

    @Resource
    @Lazy
    private BpmDeviceCheckService deviceCheckService;

    @Resource
    @Lazy
    private BpmDeviceMaintanenceService deviceMaintanenceService;


    public static final Set<FlowableEngineEventType> TASK_EVENTS = ImmutableSet.<FlowableEngineEventType>builder()
            .add(FlowableEngineEventType.TASK_CREATED)
            .add(FlowableEngineEventType.TASK_ASSIGNED)
            .add(FlowableEngineEventType.TASK_COMPLETED)
            .add(FlowableEngineEventType.ACTIVITY_CANCELLED)
            .build();

    public BpmTaskEventListener() {
        super(TASK_EVENTS);
    }

    @Override
    protected void taskCreated(FlowableEngineEntityEvent event) {
        taskService.createTaskExt((Task) event.getEntity());
        // 按天耗时新增未完成节点
        bpmUtilService.mqSecondProcess(event.getProcessInstanceId(), MqTypeEnum.INSERTDATECONSUME.getType());
    }

    @Override
    protected void taskCompleted(FlowableEngineEntityEvent event) {
        Task entity = (Task)event.getEntity();
        taskService.updateTaskExtComplete(entity);
        deviceCheckService.updateDirectorByInstanceId(entity.getProcessInstanceId());
        deviceMaintanenceService.updateDirectorByInstanceId(entity.getProcessInstanceId());
        deviceRepairService.updateDirectorByInstanceId(entity.getProcessInstanceId());
        otherProcessService.updateDirectorByInstanceId(entity.getProcessInstanceId());
    }

    @Override
    protected void taskAssigned(FlowableEngineEntityEvent event) {
        taskService.updateTaskExtAssign((Task) event.getEntity());
    }

    @Override
    protected void activityCancelled(FlowableActivityCancelledEvent event) {
        List<HistoricActivityInstance> activityList = activityService.getHistoricActivityListByExecutionId(event.getExecutionId());
        if (CollUtil.isEmpty(activityList)) {
            log.error("[activityCancelled][使用 executionId({}) 查找不到对应的活动实例]", event.getExecutionId());
            return;
        }
        // 遍历处理
        activityList.forEach(activity -> {
            if (StrUtil.isEmpty(activity.getTaskId())) {
                return;
            }
            taskService.updateTaskExtCancel(activity.getTaskId());
        });
    }



}
