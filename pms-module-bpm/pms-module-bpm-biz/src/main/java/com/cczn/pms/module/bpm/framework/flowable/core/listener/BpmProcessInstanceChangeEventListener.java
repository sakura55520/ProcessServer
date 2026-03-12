package com.cczn.pms.module.bpm.framework.flowable.core.listener;

import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmProcessInstanceExtDO;
import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmVariableService;
import com.google.common.collect.ImmutableSet;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEntityEvent;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEventType;
import org.flowable.engine.delegate.event.AbstractFlowableEngineEventListener;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.Set;
import javax.annotation.Resource;

/**
 * 监听 {@link ProcessInstance} 的开始与完成，创建与更新对应的 {@link BpmProcessInstanceExtDO} 记录
 *
 * @author jason
 */
@Component
public class BpmProcessInstanceChangeEventListener extends AbstractFlowableEngineEventListener {

    @Resource
    @Lazy
    private BpmVariableService bpmVariableService;
    @Resource
    @Lazy
    private BpmDeviceRepairService bpmDeviceRepairService;
    @Resource
    @Lazy
    private BpmDeviceCheckService bpmDeviceCheckService;
    @Resource
    @Lazy
    private BpmDeviceMaintanenceService bpmDeviceMaintanenceService;

    public static final Set<FlowableEngineEventType> PROCESS_INSTANCE_EVENTS = ImmutableSet.<FlowableEngineEventType>builder()
            .add(FlowableEngineEventType.TASK_COMPLETED)
            .build();

    public BpmProcessInstanceChangeEventListener() {
        super(PROCESS_INSTANCE_EVENTS);
    }

    @Override
    @DataPermission(enable = false)
    protected void taskCompleted(FlowableEngineEntityEvent event) {
        bpmVariableService.updateProcessInstanceForm(event.getProcessInstanceId());
    }
}
