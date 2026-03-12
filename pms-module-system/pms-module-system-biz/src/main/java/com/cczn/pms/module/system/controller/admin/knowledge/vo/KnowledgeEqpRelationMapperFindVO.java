package com.cczn.pms.module.system.controller.admin.knowledge.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeEqpRelationMapperFindVO {

    @Schema(description = "设备id", example = "1")
    private List<Long> eqpIds;


    @Schema(description = "知识id", example = "1")
    private List<Long> knowledgeIds;


}
