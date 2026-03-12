package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class RepairLifeRespVO {
    /**
     * 流程id
     */
    private String processInstanceId;

    /**
     * 备件名
     */
    private String repairName;
    /**
     * 剩余寿命
     */
    private Integer life;
    /**
     * 工单名
     */
    private String reason;
    /**
     * 工单生成时间
     */
    private String createTime;

}
