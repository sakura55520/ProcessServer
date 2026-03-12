package com.cczn.pms.module.repair.controller.admin.eqplife.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 设备寿命管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EqpLifeRespVO extends EqpLifeBaseVO {

    @Schema(description = "寿命管理主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20274")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
