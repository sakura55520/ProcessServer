package com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 保养计划-流程实例关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MaintanencePlanBpmInstanceBaseVO {

    @Schema(description = "保养单的id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4733")
    @NotNull(message = "保养单的id不能为空")
    private Long bpmMaintanenceId;

    @Schema(description = "保养计划的id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25821")
    @NotNull(message = "保养计划的id不能为空")
    private Long bpmMaintanencePlanId;

    @Schema(description = "流程实例的编号", example = "30901")
    private String processInstanceId;

}
