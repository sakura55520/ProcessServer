package com.cczn.pms.module.bpm.controller.admin.bpmutil.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - BPM 机器")
@Data
@ToString(callSuper = true)
public class BpmDeviceIdReqVo {
    @Schema(description = "查询的设备ID")
    private Long eqpId;

    @Schema(description = "查询的层级id")
    private Long factoryTreeId;

    @Schema(description = "查自己参与的工单标识 默认为否")
    private Boolean onlySelfFlag = false;
}
