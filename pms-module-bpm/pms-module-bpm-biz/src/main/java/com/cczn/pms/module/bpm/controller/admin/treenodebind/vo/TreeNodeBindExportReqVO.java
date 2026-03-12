package com.cczn.pms.module.bpm.controller.admin.treenodebind.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - Bpm 流程定义的拓展 Excel 导出 Request VO，参数和 TreeNodeBindPageReqVO 是一致的")
@Data
public class TreeNodeBindExportReqVO {

    @Schema(description = "名称", example = "李四")
    private String name;

    @Schema(description = "流程模型的编号", example = "17252")
    private String modelId;

    @Schema(description = "描述", example = "你猜")
    private String description;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "树id", example = "12781")
    private Long processTreeId;

    private Long quartzId;
}
