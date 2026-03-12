package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - BPM 机器维修工作流更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceCheckUpdateReqVO extends BpmDeviceCheckBaseVO {

    @Schema(
            description = "维修表单主键",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "6833"
    )
    @NotNull(message = "维修表单主键不能为空")
    private Long id;
}
