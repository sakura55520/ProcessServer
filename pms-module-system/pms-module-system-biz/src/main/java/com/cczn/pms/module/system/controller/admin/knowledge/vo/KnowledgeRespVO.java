package com.cczn.pms.module.system.controller.admin.knowledge.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 知识内容 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KnowledgeRespVO extends KnowledgeBaseVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10662")
    private Long id;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime updateTime;

    // 知识与设备的关联
    @Schema(description = "知识与设备的关联", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<KnowledgeEqpRelationBaseVO> eqpRelationList;

}
