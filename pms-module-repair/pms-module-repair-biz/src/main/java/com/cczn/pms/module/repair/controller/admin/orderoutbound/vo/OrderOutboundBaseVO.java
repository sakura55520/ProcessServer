package com.cczn.pms.module.repair.controller.admin.orderoutbound.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import javax.validation.constraints.NotNull;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 备件入库记录 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class OrderOutboundBaseVO {

    @Schema(
            description = "出库单号",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
//    @NotNull(message = "出库单号不能为空")
    private String outboundNumber;

    @Schema(
            description = "类型：出库",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "2"
    )
    @NotNull(message = "类型：出库不能为空")
    private String repairOrderType;

    @Schema(
            description = "出库类型",
            example = "1"
    )
    private String outboundType;

    @Schema(
            description = "仓库ID",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "29712"
    )
    @NotNull(message = "仓库ID不能为空")
    private Long warehouseId;

    @Schema(
            description = "出库日期",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "出库日期不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime outboundDate;

}
