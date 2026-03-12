package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 配件所在仓库的库存量 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class WarehouseStockBaseVO {

    @Schema(
            description = "system_warehouse表id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "18501"
    )
    @NotNull(message = "system_warehouse表id不能为空")
    private Long warehouseId;

    @Schema(
            description = "system_repair表id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "17155"
    )
    @NotNull(message = "system_repair表id不能为空")
    private Long repairId;

    @Schema(
            description = "库存量",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "库存量不能为空")
    private Integer stock;

    @Schema(
            description = "备件名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "库存量不能为空")
    private String repairName;

    @Schema(
            description = "备件编码",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "备件编码")
    private String repairNumber;


}
