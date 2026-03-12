package com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 备件出库明细更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderOutboundDetailUpdateReqVO extends OrderOutboundDetailBaseVO {

    @Schema(
            description = "id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "15847"
    )
    @NotNull(message = "id不能为空")
    private Long id;

}
