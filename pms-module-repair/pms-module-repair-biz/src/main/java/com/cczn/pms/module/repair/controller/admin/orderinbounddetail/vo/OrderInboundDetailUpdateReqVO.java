package com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 入库配件明细更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderInboundDetailUpdateReqVO extends OrderInboundDetailBaseVO {

    @Schema(
            description = "id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "20152"
    )
    @NotNull(message = "id不能为空")
    private Long id;

}
