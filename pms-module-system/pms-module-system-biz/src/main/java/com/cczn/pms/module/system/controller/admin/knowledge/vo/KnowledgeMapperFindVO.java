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
public class KnowledgeMapperFindVO {

    @Schema(description = "知识id", example = "1")
    private Long id;

    @Schema(description = "设备id", example = "1")
    private Long eqpId;

    @Schema(description = "知识名", example = "李四")
    private String name;

    @Schema(description = "所属知识库id", example = "31820")
    private Long warehouseId;

    @Schema(description = "关键词")
    private String keyWord;

    @Schema(description = "富文本内容")
    private String content;

    @Schema(description = "所属知识库ids", example = "31820")
    private List<Long> warehouseIds;

}
