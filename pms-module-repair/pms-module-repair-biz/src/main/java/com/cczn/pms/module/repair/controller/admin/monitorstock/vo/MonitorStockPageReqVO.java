package com.cczn.pms.module.repair.controller.admin.monitorstock.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 仓库配件监控规则分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MonitorStockPageReqVO extends PageParam {

    @Schema(
            description = "warehouse_repair 仓库配件库存关联表ID",
            example = "23550"
    )
    private Long repairWarehouseStockId;

    @Schema(description = "数量")
    private Integer stockUpperLimit;

}
