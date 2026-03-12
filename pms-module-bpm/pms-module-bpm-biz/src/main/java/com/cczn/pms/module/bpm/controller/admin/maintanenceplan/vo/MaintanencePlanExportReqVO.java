package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 保养计划 Excel 导出 Request VO，参数和 MaintanencePlanPageReqVO 是一致的")
@Data
public class MaintanencePlanExportReqVO {

    @Schema(description = "创建人", example = "19548")
    private Long userId;

    @Schema(description = "保养类型", example = "2")
    private String type;

    @Schema(description = "保养归属")
    private String belong;

    @Schema(description = "实际完成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] actualCompleteTime;

    @Schema(description = "备注")
    private String comment;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "保养计划 关联的 eqp id", example = "20408")
    private Long eqpId;

    @Schema(description = "保养计划 关联的设备名", example = "赵六")
    private String eqpName;

    @Schema(description = "计划时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] planTime;

    @Schema(description = "排期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] scheduleTime;

    @Schema(description = "任务状态", example = "1")
    private Integer status;

}
