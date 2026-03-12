package com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 备件调拨详情 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderAllocateDetailRespVO extends OrderAllocateDetailBaseVO {

    @Schema(
            description = "ID",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long id;

    @Schema(
            description = "出库仓库名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String fromWarehouse;

    @Schema(
            description = "出库仓库ID",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long fromWarehouseId;


    @Schema(
            description = "入库仓库名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String toWarehouse;

    @Schema(
            description = "入库仓库ID",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long toWarehouseId;

    @Schema(
            description = "调拨类型",
            example = "2"
    )
    private String allocateType;
    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
