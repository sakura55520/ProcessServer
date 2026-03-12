package com.cczn.pms.module.bpm.service;

import com.cczn.pms.module.bpm.enums.definition.MqTypeEnum;
import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.bpm.service.maintanenceplan.MaintanencePlanService;
import com.cczn.pms.module.bpm.service.otherprocess.OtherProcessService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 异步方法编写在这
 * 返回值必须是void或者Future 否则注解会失效
 * 使用public 否则可能失效
 * static方法 会失效
 * final方法 可能失效
 */
@Service
@Slf4j
public class BpmSyncService {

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


    public static final String END = "end";


    /**
     *
     * @param processInstanceId
     */
    public void otherDo1(String processInstanceId){
        // 表单数据清洗
        bpmUtilService.updateFormExt(processInstanceId);
        // 处理工单参与人
        bpmUtilService.mqSecondProcess(processInstanceId,MqTypeEnum.ATTENDUSER.getType());
        // 处理进行中已完成维修保养耗时
        bpmUtilService.mqSecondProcess(processInstanceId, MqTypeEnum.TIMECOST2.getType());
    }

    /**
     *
     * @param processInstanceId
     */
    public void otherDo2(String processInstanceId){
        bpmUtilService.updateFormExt(processInstanceId);

        // 更新节点耗时
        deviceCheckService.insertTaskTimeCost(processInstanceId);
        deviceRepairService.insertTaskTimeCost(processInstanceId);
        deviceMaintanenceService.insertTaskTimeCost(processInstanceId);
        otherProcessService.insertTaskTimeCost(processInstanceId);

        // 更新设备状态
        deviceCheckService.changeStatusByPosition(processInstanceId,END);
        deviceMaintanenceService.changeStatusByPosition(processInstanceId,END);
        deviceRepairService.changeStatusByPosition(processInstanceId,END);

        // 处理节点耗时 报表设备完好率使用
        bpmUtilService.mqSecondProcess(processInstanceId, MqTypeEnum.TIMECOST2.getType());
        // 处理工单参与人
        bpmUtilService.mqSecondProcess(processInstanceId,MqTypeEnum.ATTENDUSER.getType());
    }

}
