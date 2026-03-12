package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 配件所在仓库的库存量分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarehouseStockPageReqVO extends PageParam {

    @Schema(
            description = "system_warehouse表id",
            example = "18501"
    )
    private List<Long> warehouseIds;

    @Schema(
            description = "system_repair表id",
            example = "17155"
    )
    private Long repairId;

    @Schema(
            description = "备件名称",
            example = "17155"
    )
    private String repairName;

    @Schema(
            description = "备件编号",
            example = "17155"
    )
    private String repairNumber;

    @Schema(description = "库存量")
    private Integer stock;

}
