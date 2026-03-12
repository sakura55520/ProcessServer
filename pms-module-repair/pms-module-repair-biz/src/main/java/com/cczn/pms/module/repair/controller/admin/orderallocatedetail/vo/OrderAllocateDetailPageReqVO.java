package com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 备件调拨详情分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderAllocateDetailPageReqVO extends PageParam {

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
