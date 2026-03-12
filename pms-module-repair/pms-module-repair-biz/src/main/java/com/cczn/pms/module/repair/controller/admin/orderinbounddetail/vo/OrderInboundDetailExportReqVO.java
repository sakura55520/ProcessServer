package com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 入库配件明细 Excel 导出 Request VO，参数和 OrderInboundDetailPageReqVO 是一致的")
@Data
public class OrderInboundDetailExportReqVO {

    @Schema(
            description = "system_repair表ID",
            example = "128"
    )
    private Long repairId;

    @Schema(description = "配件编号")
    private String repairNumber;

    @Schema(
            description = "配件名称",
            example = "王五"
    )
    private String repairName;

    @Schema(description = "备件型号")
    private String repairModel;

    @Schema(description = "入库数量")
    private Integer quantity;

}
