package com.cczn.pms.module.repair.controller.admin.orderitem.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import javax.validation.constraints.NotNull;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 出入库明细记录 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class OrderItemBaseVO {

    @Schema(
            description = "出入库单号",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "出入库单号不能为空")
    private String number;

    @Schema(
            description = "备件名称",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "王五"
    )
    @NotNull(message = "备件名称不能为空")
    private String repairName;

    @Schema(
            description = "备件ID",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "12"
    )
    @NotNull(message = "备件id不能为空")
    private Long repairId;

    @Schema(
            description = "数量",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "数量不能为空")
    private Integer quantity;

    @Schema(
            description = "类型：出库，入库",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "2"
    )
    @NotNull(message = "类型：出库，入库不能为空")
    private String repairOrderType;

    @Schema(
            description = "出入库方式",
            example = "2"
    )
    private String type;

    @Schema(
            description = "仓库名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "仓库名不能为空")
    private String warehouse;

    @Schema(
            description = "仓库名ID",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "仓库名不能为空")
    private Long warehouseId;

    @Schema(
            description = "出入库日期",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "出入库日期不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime date;

    @Schema(description = "关联过程工单号")
    private String taskOrderNumber;

}
