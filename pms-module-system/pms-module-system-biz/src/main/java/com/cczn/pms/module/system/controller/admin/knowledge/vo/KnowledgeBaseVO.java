package com.cczn.pms.module.system.controller.admin.knowledge.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 知识内容 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class KnowledgeBaseVO {

    @Schema(description = "知识名", example = "李四")
    private String name;

    @Schema(description = "所属知识库id", example = "31820")
    private Long warehouseId;

    @Schema(description = "关键词")
    private String keyWord;

    @Schema(description = "富文本内容")
    private String content;

}
