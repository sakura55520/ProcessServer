package com.cczn.pms.module.bpm.api.extra.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class BpmRepairDTO {

    /**
     * 维修工单id
     */
    private Long repairDOId;

    /**
     * 设备id
     */
    private Long eqpId;

    /**
     * 设备名
     */
    private String eqpName;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 维修原因
     */
    private String reason;

    /**
     * 工单结束时间
     */
    private LocalDateTime createTime;

    /**
     * 工单结束时间
     */
    private LocalDateTime endTime;

}
