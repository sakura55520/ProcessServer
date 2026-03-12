package com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Schema(description = "管理后台 - 备件库存预警 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InventoryAlrtRespVO extends InventoryAlrtBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "11193")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    //配件单位
    @Schema(description = "配件单位", requiredMode = Schema.RequiredMode.REQUIRED)
    private String repairUnit;


    @Schema(description = "库存信息", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<RepairStockVO> stockList = new ArrayList<>();

}
