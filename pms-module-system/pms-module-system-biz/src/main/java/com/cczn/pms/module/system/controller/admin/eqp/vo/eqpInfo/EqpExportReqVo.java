package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;


@Data
public class EqpExportReqVo {
    @Schema(
            description = "节点ID",
            example = "1001"
    )
    private List<Long> treeIds;

    @Schema(
            description = "设备名称",
            example = "A01"
    )
    private String eqpName;
}
