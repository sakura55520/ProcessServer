package com.cczn.pms.module.bpm.framework.flowable.core.listener;

import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
import lombok.extern.slf4j.Slf4j;
import org.flowable.bpmn.model.FieldExtension;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


/**
 * 状态监听器（配置在bpmn上的执行监听器）
 */
@Slf4j
@Component
public class BpmStatusListener implements JavaDelegate {

    @Resource
    @Lazy
    private BpmDeviceCheckService deviceCheckService;

    @Resource
    @Lazy
    private BpmDeviceMaintanenceService deviceMaintanenceService;

    @Resource
    @Lazy
    private BpmDeviceRepairService deviceRepairService;


    @Override
    public void execute(DelegateExecution execution) {
        Map<String, String> name_value = execution.getCurrentFlowableListener().getFieldExtensions().stream()
                .collect(Collectors.toMap(FieldExtension::getFieldName, FieldExtension::getStringValue));
        String logic = name_value.get("status");
        if (Objects.nonNull(logic)){
            deviceCheckService.changeStatus(execution.getProcessInstanceId(),logic);
            deviceMaintanenceService.changeStatus(execution.getProcessInstanceId(),logic);
            deviceRepairService.changeStatus(execution.getProcessInstanceId(),logic);
        }
    }

    public void doSome(){
        log.info("监听执行111");
    }
}
