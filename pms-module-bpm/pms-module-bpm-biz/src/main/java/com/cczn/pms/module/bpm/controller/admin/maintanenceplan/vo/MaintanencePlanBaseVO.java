package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.*;

/**
 * 保养计划 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MaintanencePlanBaseVO {

    @Schema(description = "创建人", requiredMode = Schema.RequiredMode.REQUIRED, example = "19548")
    @NotNull(message = "创建人不能为空")
    private Long userId;

    @Schema(description = "保养类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "保养类型不能为空")
    private String type;

    @Schema(description = "保养归属", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "保养归属不能为空")
    private String belong;

    @Schema(description = "实际完成时间", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotNull(message = "实际完成时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime actualCompleteTime;

    @Schema(description = "备注", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "备注不能为空")
    private String comment;

    @Schema(description = "保养计划 关联的 eqp id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20408")
    @NotNull(message = "保养计划 关联的 eqp id不能为空")
    private Long eqpId;

    @Schema(description = "保养计划 关联的设备名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotNull(message = "保养计划 关联的设备名不能为空")
    private String eqpName;

    @Schema(description = "计划时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "计划时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH)
    private LocalDateTime planTime;

    @Schema(description = "排期时间", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotNull(message = "排期时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime scheduleTime;

    @Schema(description = "任务状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "任务状态不能为空")
    private Integer status;

    /**
     * 审批状态 0草稿  1审批中 2生效中（通过审批） 3 被驳回  4 待删除
     */
    private Integer approvalStatus;

    /**
     * 当前操作 0新增 1修改 2删除
     */
    private Integer operateFlag;

}
