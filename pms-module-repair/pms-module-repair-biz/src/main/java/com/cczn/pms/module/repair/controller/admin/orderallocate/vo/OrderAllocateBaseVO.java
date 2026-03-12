package com.cczn.pms.module.repair.controller.admin.orderallocate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 备件调拨 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class OrderAllocateBaseVO {

    @Schema(description = "调拨单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调拨单号不能为空")
    private String allocateNumber;

    @Schema(description = "类型：调拨", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "类型：调拨不能为空")
    private String repairOrderType;

    @Schema(description = "调拨类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "调拨类型不能为空")
    private String allocateType;

    @Schema(description = "调拨出库id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24423")
    @NotNull(message = "调拨出库id不能为空")
    private Long fromWarehouseId;

    @Schema(description = "调拨入库id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15616")
    @NotNull(message = "调拨入库id不能为空")
    private Long toWarehouseId;

    @Schema(description = "调拨日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调拨日期不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime allocateDate;

}
