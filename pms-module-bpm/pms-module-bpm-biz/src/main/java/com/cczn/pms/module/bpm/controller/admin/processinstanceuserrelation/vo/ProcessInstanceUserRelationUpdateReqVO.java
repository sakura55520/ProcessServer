package com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProcessInstanceUserRelationUpdateReqVO extends ProcessInstanceUserRelationBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10409")
    @NotNull(message = "id不能为空")
    private Long id;

}
