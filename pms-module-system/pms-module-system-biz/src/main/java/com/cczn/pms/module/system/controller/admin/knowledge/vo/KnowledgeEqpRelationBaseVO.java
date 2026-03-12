package com.cczn.pms.module.system.controller.admin.knowledge.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 知识与设备关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class KnowledgeEqpRelationBaseVO {

    @Schema(description = "知识id", example = "26389")
    private Long knowledgeId;

    @Schema(description = "设备id", example = "3504")
    private Long eqpId;

    @Schema(description = "设备名", example = "赵六")
    private String eqpName;

}
