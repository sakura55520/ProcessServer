package com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 知识库 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class KnowledgeWarehouseBaseVO {

    @Schema(description = "知识库名称", example = "张三")
    private String name;

    @Schema(description = "知识库树id", example = "10671")
    private Long treeId;

    @Schema(description = "描述", example = "你说的对")
    private String remark;

    @Schema(description = "0下线 1发布", example = "2")
    private Integer status;

    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime modifyTime;

}
