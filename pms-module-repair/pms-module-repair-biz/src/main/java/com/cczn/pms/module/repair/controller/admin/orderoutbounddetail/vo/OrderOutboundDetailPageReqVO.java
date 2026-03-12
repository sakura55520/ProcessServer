package com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 备件出库明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderOutboundDetailPageReqVO extends PageParam {

    @Schema(
            description = "关联出库ID",
            example = "24697"
    )
    private Long repairOrderOutboundId;

    @Schema(
            description = "system_repair表ID",
            example = "18722"
    )
    private Long repairId;

    @Schema(
            description = "配件名称",
            example = "PMS"
    )
    private String repairName;

    @Schema(description = "工单编号")
    private String repairNumber;

    @Schema(description = "备件模型")
    private String repairModel;

    @Schema(description = "入库数量")
    private Integer quantity;

    @Schema(
            description = "设备ID",
            example = "13251"
    )
    private Long eqpId;

    @Schema(description = "关联过程工单号")
    private String taskOrderNumber;

    @Schema(
            description = "申请出库原因",
            example = "不对"
    )
    private String reason;

    @Schema(description = "领用人")
    private String owner;

}
