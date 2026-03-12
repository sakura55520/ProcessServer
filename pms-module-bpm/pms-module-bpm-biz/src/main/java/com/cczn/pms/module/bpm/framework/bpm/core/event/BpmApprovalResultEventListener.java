package com.cczn.pms.module.bpm.framework.bpm.core.event;

import com.cczn.pms.module.bpm.service.approval.BpmMaintanencePlanApprovalService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@Slf4j
public class BpmApprovalResultEventListener implements ApplicationListener<BpmProcessInstanceResultEvent> {

    @Resource
    private BpmMaintanencePlanApprovalService bpmMaintanencePlanApprovalService;

    @Override
    public void onApplicationEvent(BpmProcessInstanceResultEvent event) {
        bpmMaintanencePlanApprovalService.updateFinishResult(event);
    }
}
