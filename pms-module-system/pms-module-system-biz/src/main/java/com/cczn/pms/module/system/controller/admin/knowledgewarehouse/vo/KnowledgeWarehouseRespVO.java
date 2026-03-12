package com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 知识库 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KnowledgeWarehouseRespVO extends KnowledgeWarehouseBaseVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9346")
    private Long id;

    @Schema(description = "知识数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "9346")
    private Integer knowledgeCount;

}
