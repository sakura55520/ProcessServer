package com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 保养计划历史操作 Excel 导出 Request VO，参数和 MaintanencePlanOperatePageReqVO 是一致的")
@Data
public class MaintanencePlanOperateExportReqVO {

    @Schema(description = "保养计划主键id", example = "3187")
    private Long bpmMaintanencePlanId;

    @Schema(description = "保养类型", example = "1")
    private String type;

    @Schema(description = "保养归属")
    private String belong;

    @Schema(description = "计划时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] planTime;

    @Schema(description = "排期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] scheduleTime;


    @Schema(description = "审批单流程实例的编号", example = "8727")
    private String processInstanceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
