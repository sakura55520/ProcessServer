package com.cczn.pms.module.repair.controller.admin.monitorstock.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 仓库配件监控规则 Excel 导出 Request VO，参数和 MonitorStockPageReqVO 是一致的")
@Data
public class MonitorStockExportReqVO {

    @Schema(
            description = "warehouse_repair 仓库配件库存关联表ID",
            example = "23550"
    )
    private Long repairWarehouseStockId;

    @Schema(description = "数量")
    private Integer stockUpperLimit;

}
