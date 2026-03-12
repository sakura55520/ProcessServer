package com.cczn.pms.module.repair.controller.admin.monitorstock.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 仓库配件监控规则 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MonitorStockBaseVO {

    @Schema(
            description = "warehouse_repair 仓库配件库存关联表ID",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "23550"
    )
    @NotNull(message = "warehouse_repair 仓库配件库存关联表ID不能为空")
    private Long repairWarehouseStockId;

    @Schema(
            description = "数量",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "数量不能为空")
    private Integer stockUpperLimit;

}
