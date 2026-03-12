package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 配件所在仓库的库存量更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarehouseStockUpdateReqVO extends WarehouseStockBaseVO {

    @Schema(
            description = "主键id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "19689"
    )
    @NotNull(message = "主键id不能为空")
    private Long id;

    @Schema(
            description = "版本号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "19689"
    )
    private int version;

}
