package com.cczn.pms.module.system.controller.admin.knowledgetree.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 知识库所属树 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class KnowledgeTreeBaseVO {

    @Schema(description = "节点名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "PMS")
    @NotNull(message = "节点名称不能为空")
    private String nodeName;

    @Schema(description = "层级名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotNull(message = "层级名称不能为空")
    private String levelName;

    @Schema(description = "上一层级id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26132")
    @NotNull(message = "上一层级id不能为空")
    private Long parentId;

    @Schema(description = "描述", example = "你说的对")
    private String remark;

}
