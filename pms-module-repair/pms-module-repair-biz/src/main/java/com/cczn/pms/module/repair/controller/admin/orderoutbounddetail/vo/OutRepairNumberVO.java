package com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "出库单号集合类")
public class OutRepairNumberVO {
    /**
     * 出库单号集合
     */
    @Schema(
            description = "出库单号列表"
    )
    private List<String> outRepairNumberList;
}
