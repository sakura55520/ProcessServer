//package com.cczn.pms.module.bpm.service.bpmdevicerepair.listener;
//
//import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
//import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEventListener;
//import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
//import com.cczn.pms.module.bpm.service.oa.BpmOALeaveServiceImpl;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.Resource;
//
///**
// * device repair 工单 的结果的监听器实现类
// *
// * PMS
// */
//@Component
//public class BpmDeviceRepairResultListener extends BpmProcessInstanceResultEventListener {
//
//    @Resource
//    private BpmDeviceRepairService bpmDeviceRepairService;
//
//    @Override
//    protected String getProcessDefinitionKey() {
//        return BpmOALeaveServiceImpl.PROCESS_KEY;
//    }
//
//    @Override
//    protected void onEvent(BpmProcessInstanceResultEvent event) {
//        bpmDeviceRepairService.updateRepairResult(Long.parseLong(event.getBusinessKey()),
//                event.getResult());
//    }
//
//}
