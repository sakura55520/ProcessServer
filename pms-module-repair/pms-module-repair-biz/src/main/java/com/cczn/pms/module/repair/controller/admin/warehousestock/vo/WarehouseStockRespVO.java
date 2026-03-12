package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import com.cczn.pms.module.system.api.repair.dto.RepairInfoDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Schema(description = "管理后台 - 配件所在仓库的库存量 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarehouseStockRespVO extends WarehouseStockBaseVO {

    @Schema(
            description = "主键id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "19689"
    )
    private Long id;

    @Schema(description = "配件信息")
    private RepairInfoDTO repairInfoDTO;
}
