package com.cczn.pms.module.bpm.framework.flowable.core.listener;

import com.cczn.pms.module.bpm.dal.dataobject.task.BpmTaskExtDO;
import com.cczn.pms.module.bpm.enums.definition.MqTypeEnum;
import com.cczn.pms.module.bpm.service.BpmSyncService;
import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.bpm.service.otherprocess.OtherProcessService;
import com.google.common.collect.ImmutableSet;
import lombok.extern.slf4j.Slf4j;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEntityEvent;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEventType;
import org.flowable.engine.delegate.event.AbstractFlowableEngineEventListener;
import org.flowable.engine.delegate.event.FlowableActivityCancelledEvent;
import org.flowable.task.api.Task;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Set;

/**
 * 监听 {@link Task} 的开始与完成，创建与更新对应的 {@link BpmTaskExtDO} 记录
 *
 * @author jason
 */
@Component
@Slf4j
public class BpmDeviceTaskEventListener extends AbstractFlowableEngineEventListener {

    @Resource
    @Lazy
    private BpmDeviceRepairService deviceRepairService;

    @Resource
    @Lazy
    private BpmDeviceCheckService deviceCheckService;

    @Resource
    @Lazy
    private BpmDeviceMaintanenceService deviceMaintanenceService;

    @Resource
    @Lazy
    private OtherProcessService otherProcessService;

    @Resource
    private BpmSyncService bpmSyncService;


    public static final Set<FlowableEngineEventType> TASK_EVENTS = ImmutableSet.<FlowableEngineEventType>builder()
            .add(FlowableEngineEventType.TASK_CREATED)
            .add(FlowableEngineEventType.TASK_ASSIGNED)
            .add(FlowableEngineEventType.TASK_COMPLETED)
            .add(FlowableEngineEventType.ACTIVITY_CANCELLED)
            .build();

    public BpmDeviceTaskEventListener() {
        super(TASK_EVENTS);
    }

    @Override
    protected void taskCreated(FlowableEngineEntityEvent event) {

    }

    @Override
    protected void taskCompleted(FlowableEngineEntityEvent event) {
        FlowableEngineEntityEvent flowableEntityEvent = (FlowableEngineEntityEvent) event;
        TaskEntity entity = (TaskEntity) flowableEntityEvent.getEntity();
        deviceRepairService.updateTakeWrapResult(entity.getId(),entity.getProcessInstanceId());
        deviceCheckService.updateTakeWrapResult(entity.getId(),entity.getProcessInstanceId());
        deviceMaintanenceService.updateTakeWrapResult(entity.getId(),entity.getProcessInstanceId());
        otherProcessService.updateTakeWrapResult(entity.getId(),entity.getProcessInstanceId());
        bpmSyncService.otherDo1(entity.getProcessInstanceId());
    }



    @Override
    protected void taskAssigned(FlowableEngineEntityEvent event) {
        FlowableEngineEntityEvent flowableEntityEvent = (FlowableEngineEntityEvent) event;
        TaskEntity entity = (TaskEntity) flowableEntityEvent.getEntity();
        deviceRepairService.assignTakeWrapResult(entity);
        deviceCheckService.assignTakeWrapResult(entity);
        deviceMaintanenceService.assignTakeWrapResult(entity);
        otherProcessService.assignTakeWrapResult(entity);
    }

    @Override
    protected void activityCancelled(FlowableActivityCancelledEvent event) {
        String processInstanceId = event.getScopeId();
        deviceRepairService.backTakeWrapResult(processInstanceId);
        deviceCheckService.backTakeWrapResult(processInstanceId);
        deviceMaintanenceService.backTakeWrapResult(processInstanceId);
        otherProcessService.backTakeWrapResult(processInstanceId);
    }

}
