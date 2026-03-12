package com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 保养计划-流程实例关联 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaintanencePlanBpmInstanceRespVO extends MaintanencePlanBpmInstanceBaseVO {

    @Schema(description = "保养计划主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "7581")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
