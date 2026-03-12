package com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 保养计划历史操作 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MaintanencePlanOperateBaseVO {

    @Schema(description = "保养计划主键id", example = "3187")
    private Long bpmMaintanencePlanId;

    @Schema(description = "当前操作 0新增 1修改 2删除 3无", example = "0")
    private Integer operateFlag;

    @Schema(description = "设备名", example = "xx")
    private String eqpName;

    @Schema(description = "保养类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "保养类型不能为空")
    private String type;

    @Schema(description = "保养归属", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "保养归属不能为空")
    private String belong;

    @Schema(description = "计划时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "计划时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime planTime;

    @Schema(description = "排期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime scheduleTime;

    @Schema(description = "审批单流程实例的编号", example = "8727")
    private String processInstanceId;

    @Schema(description = "申请原因", example = "8727")
    private String approvalReason;

}
