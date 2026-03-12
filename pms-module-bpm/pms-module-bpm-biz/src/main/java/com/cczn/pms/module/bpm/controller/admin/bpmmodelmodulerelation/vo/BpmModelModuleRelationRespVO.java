package com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 流程定义 和设备（腔室）关联 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmModelModuleRelationRespVO extends BpmModelModuleRelationBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3972")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "下次允许开炉点检时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime nextCheckTime;

}
