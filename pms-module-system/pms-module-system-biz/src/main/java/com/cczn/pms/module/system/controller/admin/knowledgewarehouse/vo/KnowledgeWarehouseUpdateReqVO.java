package com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 知识库更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KnowledgeWarehouseUpdateReqVO extends KnowledgeWarehouseBaseVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9346")
    @NotNull(message = "主键id不能为空")
    private Long id;

}
