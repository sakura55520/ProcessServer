package com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 保养计划-流程实例关联 Excel 导出 Request VO，参数和 MaintanencePlanBpmInstancePageReqVO 是一致的")
@Data
public class MaintanencePlanBpmInstanceExportReqVO {

    @Schema(description = "保养单的id", example = "4733")
    private Long bpmMaintanenceId;

    @Schema(description = "保养计划的id", example = "25821")
    private Long bpmMaintanencePlanId;

    @Schema(description = "流程实例的编号", example = "30901")
    private String processInstanceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
