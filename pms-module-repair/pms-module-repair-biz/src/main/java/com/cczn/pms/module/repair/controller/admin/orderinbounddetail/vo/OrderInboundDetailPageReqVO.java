package com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 入库配件明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderInboundDetailPageReqVO extends PageParam {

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
