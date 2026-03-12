package com.cczn.pms.module.repair.controller.admin.orderoutbound.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 备件入库记录 Excel 导出 Request VO，参数和 OrderOutboundPageReqVO 是一致的")
@Data
public class OrderOutboundExportReqVO {

    @Schema(description = "出库单号")
    private String outboundNumber;

    @Schema(
            description = "类型：出库",
            example = "2"
    )
    private String repairOrderType;

    @Schema(
            description = "出库类型",
            example = "1"
    )
    private String outboundType;

    @Schema(
            description = "仓库ID",
            example = "29712"
    )
    private Long warehouseId;

    @Schema(description = "出库日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] outboundDate;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
