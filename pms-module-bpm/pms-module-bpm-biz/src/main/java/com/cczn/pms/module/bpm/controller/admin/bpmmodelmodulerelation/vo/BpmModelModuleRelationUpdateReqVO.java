package com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 流程定义 和设备（腔室）关联更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmModelModuleRelationUpdateReqVO extends BpmModelModuleRelationBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3972")
    @NotNull(message = "id不能为空")
    private Long id;

}
