package com.cczn.pms.module.system.controller.admin.knowledgetree.vo;

import com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo.KnowledgeWarehouseRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 知识库所属树 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KnowledgeTreeRespVO extends KnowledgeTreeBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20711")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "子节点", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<KnowledgeTreeRespVO> childrenTrees;

    @Schema(description = "节点下知识库", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<KnowledgeWarehouseRespVO> warehouseList;
}
