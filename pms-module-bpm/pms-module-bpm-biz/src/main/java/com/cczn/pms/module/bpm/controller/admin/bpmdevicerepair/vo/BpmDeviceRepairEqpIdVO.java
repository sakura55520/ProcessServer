package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BpmDeviceRepairEqpIdVO {
    /**
     * 工单号
     */
    private String processInstanceId;
    /**
     * 工单名
     */
    private String reason;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * eqpid
     */
    private Long eqpId;
}
