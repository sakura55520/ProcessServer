package com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ProcessInstanceUserRelationBaseVO {

    @Schema(description = "流程实例的编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "32427")
    @NotNull(message = "流程实例的编号不能为空")
    private String processInstanceId;

    @Schema(description = "维修单 关联的 user id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25236")
    @NotNull(message = "维修单 关联的 user id不能为空")
    private Long userId;

}
