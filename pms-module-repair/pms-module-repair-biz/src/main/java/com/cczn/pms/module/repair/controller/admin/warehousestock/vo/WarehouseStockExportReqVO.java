package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 配件所在仓库的库存量 Excel 导出 Request VO，参数和 WarehouseStockPageReqVO 是一致的")
@Data
public class WarehouseStockExportReqVO {

    @Schema(
            description = "system_warehouse表id",
            example = "18501"
    )
    private Long warehouseId;

    @Schema(
            description = "system_repair表id",
            example = "17155"
    )
    private Long repairId;

    @Schema(description = "库存量")
    private Integer stock;

}
