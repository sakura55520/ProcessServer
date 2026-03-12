package com.cczn.pms.module.repair.controller.admin.orderoutbound.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 备件入库记录更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderOutboundUpdateReqVO extends OrderOutboundBaseVO {

    @Schema(
            description = "id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "25320"
    )
    @NotNull(message = "id不能为空")
    private Long id;

}
