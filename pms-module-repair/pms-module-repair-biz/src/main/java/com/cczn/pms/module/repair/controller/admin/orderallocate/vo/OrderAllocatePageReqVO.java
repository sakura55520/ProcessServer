package com.cczn.pms.module.repair.controller.admin.orderallocate.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 备件调拨分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderAllocatePageReqVO extends PageParam {

    @Schema(description = "调拨单号")
    private String allocateNumber;

    @Schema(description = "类型：调拨", example = "1")
    private String repairOrderType;

    @Schema(description = "调拨类型", example = "1")
    private String allocateType;

    @Schema(description = "调拨出库id", example = "24423")
    private Long fromWarehouseId;

    @Schema(description = "调拨入库id", example = "15616")
    private Long toWarehouseId;

    @Schema(description = "调拨日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] allocateDate;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
