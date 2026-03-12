package com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 备件调拨详情 Excel 导出 Request VO，参数和 OrderAllocateDetailPageReqVO 是一致的")
@Data
public class OrderAllocateDetailExportReqVO {

    @Schema(description = "调拨id", example = "20869")
    private Long repairOrderAllocateId;

    @Schema(description = "system_repair表ID", example = "12251")
    private Long repairId;

    @Schema(description = "配件编号")
    private String repairNumber;

    @Schema(description = "配件名称", example = "赵六")
    private String repairName;

    @Schema(description = "备件型号")
    private String repairModel;

    @Schema(description = "调拨数量")
    private Integer quantity;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
