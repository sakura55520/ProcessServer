package com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 流程定义 和设备（腔室）关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class BpmProcessDefinitionModuleRelationBaseVO {

    @Schema(description = "流程定义（flowable）的编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "9488")
    @NotNull(message = "流程定义（flowable）的编号不能为空")
    private String processDefinitionId;

    @Schema(description = "流程定义（mysql自增id）的编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1245")
    @NotNull(message = "流程定义（mysql自增id）的编号不能为空")
    private Long processDefinitionExtId;

    @Schema(description = "流程定义 关联的 eqp id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2357")
    @NotNull(message = "流程定义 关联的 eqp id不能为空")
    private Long eqpId;

    @Schema(description = "流程定义 关联的 eqp name", requiredMode = Schema.RequiredMode.REQUIRED, example = "PMS")
    @NotNull(message = "流程定义 关联的 eqp name不能为空")
    private String eqpName;


}
