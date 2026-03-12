package com.cczn.pms.module.system.controller.admin.knowledge.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 知识内容更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KnowledgeUpdateReqVO extends KnowledgeBaseVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10662")
    @NotNull(message = "主键id不能为空")
    private Long id;

    // 知识与设备的关联
    @Schema(description = "知识与设备关联", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "知识与设备关联为空")
    private List<KnowledgeEqpRelationBaseVO> eqpRelationList;

}
