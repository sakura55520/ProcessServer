package com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 备件库存预警 Excel 导出 Request VO，参数和 InventoryAlrtPageReqVO 是一致的")
@Data
public class InventoryAlrtExportReqVO {

    @Schema(description = "备件id", example = "24079")
    private Long repairId;

    @Schema(description = "备件名", example = "赵六")
    private String repairName;

    @Schema(description = "备件编码")
    private String repairNumber;

    @Schema(description = "备件 规格型号")
    private String repairModel;

    @Schema(description = "选择仓库")
    private List<Long> treeIds;

    @Schema(description = "库存预警值")
    private Integer alertValue;

    @Schema(description = "事件通知方式key", example = "delay_maintanence_notice")
    private String messageKey;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
