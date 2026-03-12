//package com.cczn.pms.module.bpm.service.bpmdevicemaintanence.listener;
//
//import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
//import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEventListener;
//import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
//import com.cczn.pms.module.bpm.service.oa.BpmOALeaveServiceImpl;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.Resource;
//
///**
// * device maintanence 单的结果的监听器实现类
// * <p>
// * PMS
// */
//@Component
//public class BpmDeviceMaintanenceResultListener extends BpmProcessInstanceResultEventListener {
//
//    @Resource
//    private BpmDeviceMaintanenceService bpmDeviceMaintanenceService;
//
//    @Override
//    protected String getProcessDefinitionKey() {
//        return BpmOALeaveServiceImpl.PROCESS_KEY;
//    }
//
//    @Override
//    protected void onEvent(BpmProcessInstanceResultEvent event) {
//        bpmDeviceMaintanenceService.updateMaintanenceResult(Long.parseLong(event.getBusinessKey()),
//                event.getResult());
//    }
//
//}
