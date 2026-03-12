package com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 备件出库明细 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class OrderOutboundDetailBaseVO {

    @Schema(
            description = "关联出库ID",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "24697"
    )
//    @NotNull(message = "关联出库ID不能为空")
    private Long repairOrderOutboundId;

    @Schema(
            description = "system_repair表ID",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "18722"
    )
    @NotNull(message = "system_repair表ID不能为空")
    private Long repairId;

    @Schema(
            description = "配件名称",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "PMS"
    )
    @NotNull(message = "配件名称不能为空")
    private String repairName;

    @Schema(
            description = "工单编号",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "工单编号不能为空")
    private String repairNumber;

    @Schema(
            description = "备件模型",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "备件模型不能为空")
    private String repairModel;

    @Schema(
            description = "入库数量",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "入库数量不能为空")
    private Integer quantity;

    @Schema(
            description = "设备ID",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "13251"
    )
//    @NotNull(message = "设备ID不能为空")
    private Long eqpId;

    @Schema(
            description = "关联过程工单号",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
//    @NotNull(message = "关联过程工单号不能为空")
    private String taskOrderNumber;

    @Schema(
            description = "申请出库原因",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "不对"
    )
//    @NotNull(message = "申请出库原因不能为空")
    private String reason;

    @Schema(description = "领用人")
    private String owner;

}
