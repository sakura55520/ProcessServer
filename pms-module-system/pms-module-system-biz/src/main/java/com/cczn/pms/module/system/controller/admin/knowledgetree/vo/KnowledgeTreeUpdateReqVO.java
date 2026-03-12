package com.cczn.pms.module.system.controller.admin.knowledgetree.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 知识库所属树更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KnowledgeTreeUpdateReqVO extends KnowledgeTreeBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20711")
    @NotNull(message = "id不能为空")
    private Long id;

}
