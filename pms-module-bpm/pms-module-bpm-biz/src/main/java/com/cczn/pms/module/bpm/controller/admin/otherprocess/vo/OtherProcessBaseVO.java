package com.cczn.pms.module.bpm.controller.admin.otherprocess.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 其他流程 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class OtherProcessBaseVO {

    @Schema(description = "触发人", requiredMode = Schema.RequiredMode.REQUIRED, example = "29080")
    private Long userId;

    @Schema(description = "类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private String type;

    @Schema(description = "原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "不对")
    private String reason;

    @Schema(description = "流程标识")
    private String flowKey;

    @Schema(description = "业务层结果", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer wrapResult;

    @Schema(description = "结果", requiredMode = Schema.RequiredMode.REQUIRED)
    private Byte result;

    @Schema(description = "流程实例的编号", example = "6698")
    private String processInstanceId;

    @Schema(description = "表单数据", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "表单数据不能为空")
    private String formData;

    @Schema(description = "设备模型树的编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "15848")
    private Long bpmProcessTreeId;

    @Schema(description = "责任人")
    private String director;

    @Schema(description = "工单完成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

}
