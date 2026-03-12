package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * @author qiukeren
 */
@Schema(description = "管理后台 - BPM 机器维修工作流 Response VO")
@Data
@ToString(callSuper = true)
public class BpmDeviceRepairCountVO {
    private Integer id;
    private String desc;
    private Long count = 0L;
}
