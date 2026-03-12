package com.cczn.pms.module.repair.controller.admin.eqplife.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 设备寿命管理更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EqpLifeUpdateReqVO extends EqpLifeBaseVO {

    @Schema(description = "寿命管理主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20274")
    @NotNull(message = "寿命管理主键不能为空")
    private Long id;

}
