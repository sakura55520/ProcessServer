package com.cczn.pms.module.bpm.framework.bpm.core.event;

import com.cczn.pms.module.bpm.enums.definition.MqTypeEnum;
import com.cczn.pms.module.bpm.service.BpmSyncService;
import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.bpm.service.maintanenceplan.MaintanencePlanService;
import com.cczn.pms.module.bpm.service.otherprocess.OtherProcessService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * {@link BpmProcessInstanceResultEvent} 的监听器
 * <p>
 * PMS
 *
 * @author qiukeren
 */
@Component
@Slf4j
public class BpmProcessInstanceResultEventListener
        implements ApplicationListener<BpmProcessInstanceResultEvent> {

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
    private MaintanencePlanService maintanencePlanService;


    @Resource
    private BpmSyncService bpmSyncService;

    @Resource
    @Lazy
    private OtherProcessService otherProcessService;

    @Override
    public final void onApplicationEvent(BpmProcessInstanceResultEvent event) {
        // 更新完成时间
        deviceRepairService.updateFinishResult(event);
        deviceMaintanenceService.updateFinishResult(event);
        deviceCheckService.updateFinishResult(event);
        maintanencePlanService.updateFinishResult(event);
        otherProcessService.updateFinishResult(event);
        bpmSyncService.otherDo2(event.getId());
    }


}
