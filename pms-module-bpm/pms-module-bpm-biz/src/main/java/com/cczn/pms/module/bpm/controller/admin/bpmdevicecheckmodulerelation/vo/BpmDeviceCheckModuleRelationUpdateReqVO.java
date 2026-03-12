package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.*;

@Schema(description = "管理后台 - 点检单和设备（腔室）关联更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceCheckModuleRelationUpdateReqVO extends BpmDeviceCheckModuleRelationBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9250")
    @NotNull(message = "id不能为空")
    private Long id;

}
