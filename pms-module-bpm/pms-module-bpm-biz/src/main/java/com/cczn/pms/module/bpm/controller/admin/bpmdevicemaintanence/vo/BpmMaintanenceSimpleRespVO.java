package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BpmMaintanenceSimpleRespVO {
    private String processInstanceId;

    private LocalDateTime createTime;

    private String taskStatus;

    private String taskResult;

    private String type;

    private String eqpName;

    private String workPeriod;

    private String director;
}
