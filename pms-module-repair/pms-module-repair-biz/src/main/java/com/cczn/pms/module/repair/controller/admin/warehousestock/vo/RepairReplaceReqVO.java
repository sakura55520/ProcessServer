package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "备件更换记录")
@Data
public class RepairReplaceReqVO  extends PageParam {

    @Schema(description = "仓库id")
    private Long warehouseId;

    @Schema(description = "备件id")
    private Long repairId;

    @Schema(description = "查询时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] replaceTime;
}
