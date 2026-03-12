package com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 过程分类树 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class BpmProcessTreeBaseVO {

    @Schema(description = "节点名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "PMS")
    @NotNull(message = "节点名称不能为空")
    private String name;

    @Schema(description = "父节点id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8460")
    @NotNull(message = "父节点id不能为空")
    private Long parentId;

    @Schema(description = "显示顺序", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "显示顺序不能为空")
    private Integer sort;

    @Schema(description = "部门状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "部门状态（0正常 1停用）不能为空")
    private Byte status;

    @Schema(description = "字典键值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "字典键值不能为空")
    private String dictValue;

    @Schema(description = "字典类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "字典类型不能为空")
    private String dictType;

}
