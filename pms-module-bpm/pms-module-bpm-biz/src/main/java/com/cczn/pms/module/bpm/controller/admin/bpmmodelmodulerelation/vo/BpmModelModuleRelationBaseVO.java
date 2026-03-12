package com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.*;

/**
 * 流程定义 和设备（腔室）关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class BpmModelModuleRelationBaseVO {

    @Schema(description = "流程定义（mysql自增id）的编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "8702")
    @NotNull(message = "流程定义（mysql自增id）的编号不能为空")
    private Long processTreeId;

    @Schema(description = "流程定义 关联的 eqp id", requiredMode = Schema.RequiredMode.REQUIRED, example = "22499")
    @NotNull(message = "流程定义 关联的 eqp id不能为空")
    private Long eqpId;

    @Schema(description = "流程定义 关联的 eqp name", requiredMode = Schema.RequiredMode.REQUIRED, example = "PMS")
    @NotNull(message = "流程定义 关联的 eqp name不能为空")
    private String eqpName;

    @Schema(description = "流程定义 关联的 key", requiredMode = Schema.RequiredMode.REQUIRED, example =
            "PMS")
    @NotNull(message = "流程定义 关联的 key")
    private String flowKey;
}
