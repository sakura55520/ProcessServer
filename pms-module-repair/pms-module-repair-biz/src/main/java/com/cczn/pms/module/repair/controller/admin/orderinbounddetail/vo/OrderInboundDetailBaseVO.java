package com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 入库配件明细 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class OrderInboundDetailBaseVO {

    @Schema(description = "repair_order_inbound表ID")
    private Long repairOrderInboundId;

    @Schema(
            description = "system_repair表ID",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "128"
    )
    @NotNull(message = "system_repair表ID不能为空")
    private Long repairId;

    @Schema(
            description = "配件编号",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "配件编号不能为空")
    private String repairNumber;

    @Schema(
            description = "配件名称",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "王五"
    )
    @NotNull(message = "配件名称不能为空")
    private String repairName;

    @Schema(
            description = "备件型号",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "备件型号不能为空")
    private String repairModel;

    @Schema(
            description = "入库数量",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "入库数量不能为空")
    private Integer quantity;

    @Schema(
            description = "使用期限",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer expiryDate;


}
