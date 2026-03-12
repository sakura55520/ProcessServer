package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.*;

@Schema(description = "管理后台 - 维修单和设备（腔室）关联更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceRepairModuleRelationUpdateReqVO extends BpmDeviceRepairModuleRelationBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14594")
    @NotNull(message = "id不能为空")
    private Long id;

}
