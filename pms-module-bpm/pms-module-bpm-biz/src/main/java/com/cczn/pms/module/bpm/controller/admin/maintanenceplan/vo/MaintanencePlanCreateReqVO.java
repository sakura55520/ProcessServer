package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import javax.validation.constraints.NotNull;

import static com.cczn.pms.framework.common.util.date.DateUtils.*;

@Schema(description = "管理后台 - 保养计划创建 Request VO")
@Data
@ToString(callSuper = true)
public class MaintanencePlanCreateReqVO {

    @Schema(
            description = "保养类型",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "2"
    )
    @NotNull(message = "保养类型不能为空")
    private String type;

    @Schema(
            description = "保养归属",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "保养归属不能为空")
    private String belong;

    @Schema(
            description = "备注",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String comment;

    @Schema(
            description = "保养计划 关联的 eqp id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "20408"
    )
    @NotNull(message = "保养计划 关联的 eqp id不能为空")
    private Long eqpId;

    @Schema(
            description = "计划时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "计划时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH)
    private LocalDateTime planTime;

    @Schema(
            description = "排期时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
//    @NotNull(message = "排期时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime scheduleTime;
}
