package com.cczn.pms.module.repair.controller.admin.orderitem.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 出入库明细记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderItemPageReqVO extends PageParam {

    @Schema(description = "出入库单号")
    private String number;

    @Schema(
            description = "备件id",
            example = "1"
    )
    private Long repairId;

    @Schema(description = "数量")
    private Integer quantity;

    @Schema(
            description = "类型：出库，入库",
            example = "2"
    )
    private String repairOrderType;

    @Schema(
            description = "出入库方式",
            example = "2"
    )
    private String type;

    @Schema(description = "仓库id")
    private Long warehouseId;

    @Schema(description = "出入库日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] date;

    @Schema(description = "关联过程工单号")
    private String taskOrderNumber;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
