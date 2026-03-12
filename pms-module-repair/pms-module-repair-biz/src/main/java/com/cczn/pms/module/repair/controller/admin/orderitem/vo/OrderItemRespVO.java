package com.cczn.pms.module.repair.controller.admin.orderitem.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 出入库明细记录 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderItemRespVO extends OrderItemBaseVO {

    @Schema(
            description = "id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "544"
    )
    private Long id;

    @Schema(
            description = "创建时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDateTime createTime;

}
