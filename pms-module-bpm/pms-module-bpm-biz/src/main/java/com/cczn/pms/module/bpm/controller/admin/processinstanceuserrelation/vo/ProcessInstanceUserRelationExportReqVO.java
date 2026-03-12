package com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过 Excel 导出 Request VO，参数和 ProcessInstanceUserRelationPageReqVO 是一致的")
@Data
public class ProcessInstanceUserRelationExportReqVO {

    @Schema(description = "流程实例的编号", example = "32427")
    private String processInstanceId;

    @Schema(description = "维修单 关联的 user id", example = "25236")
    private Long userId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
