package com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 入库配件明细 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderInboundDetailRespVO extends OrderInboundDetailBaseVO {

    @Schema(
            description = "ID",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long id;

    @Schema(
            description = "仓库名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String warehouse;

    @Schema(
        description = "仓库ID",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long warehouseId;


    @Schema(
            description = "入库类型",
            example = "2"
    )
    private String inboundType;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
