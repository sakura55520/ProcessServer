package com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 保养计划-流程实例关联更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaintanencePlanBpmInstanceUpdateReqVO extends MaintanencePlanBpmInstanceBaseVO {

    @Schema(description = "保养计划主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "7581")
    @NotNull(message = "保养计划主键不能为空")
    private Long id;

}
