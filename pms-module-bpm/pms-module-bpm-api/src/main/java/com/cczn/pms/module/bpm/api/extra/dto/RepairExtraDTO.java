package com.cczn.pms.module.bpm.api.extra.dto;

import lombok.Data;

@Data
public class RepairExtraDTO {
    /**
     * 维修单id
     */
    private Long bpmDeviceRepairId;

    /**
     * 数据json
     */
    private String json;
}
