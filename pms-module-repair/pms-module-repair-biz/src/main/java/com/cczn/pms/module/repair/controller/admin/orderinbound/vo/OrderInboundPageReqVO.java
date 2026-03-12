package com.cczn.pms.module.repair.controller.admin.orderinbound.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 备件入库记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderInboundPageReqVO extends PageParam {

    @Schema(description = "出库单号")
    private String inboundNumber;

    @Schema(
            description = "类型：入库",
            example = "2"
    )
    private String repairOrderType;

    @Schema(
            description = "入库类型",
            example = "2"
    )
    private String inboundType;

    @Schema(
            description = "仓库库存ID",
            example = "25326"
    )
    private Long warehouseId;

    @Schema(description = "入库日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] inBoundDate;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
