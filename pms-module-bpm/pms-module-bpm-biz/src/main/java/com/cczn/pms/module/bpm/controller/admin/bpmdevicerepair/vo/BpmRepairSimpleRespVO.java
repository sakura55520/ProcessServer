package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BpmRepairSimpleRespVO {
    private Long id;

    private String processInstanceId;

    private LocalDateTime createTime;

    private String taskStatus;

    private String taskResult;

    private String type;

    private String eqpName;

    private String workPeriod;

    private String director;

    private String bigRepair;

    private String repairContent;

    private String errorDescription;

    private String errorType;

    private String attendUser;

    private String errorReason;

}
