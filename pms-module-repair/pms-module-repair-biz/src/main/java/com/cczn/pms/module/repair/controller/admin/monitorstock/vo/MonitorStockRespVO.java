package com.cczn.pms.module.repair.controller.admin.monitorstock.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 仓库配件监控规则 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MonitorStockRespVO extends MonitorStockBaseVO {

    @Schema(
            description = "id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "16284"
    )
    private Long id;

}
