package com.cczn.pms.module.bpm.controller.admin.treenodebind.vo;

import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageItemRespVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.rule.BpmBindTaskAssignRuleVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import java.util.Set;
import javax.validation.constraints.NotNull;

/**
 * Bpm 流程定义的拓展 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TreeNodeBindBaseVO {

    @Schema(
            description = "名称",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "李四"
    )
    @NotNull(message = "名称不能为空")
    private String name;

    @Schema(
            description = "流程模型的编号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "17252"
    )
    @NotNull(message = "流程模型的编号不能为空")
    private String modelId;

//    @Schema(
//            description = "流程定义的编号",
//            requiredMode = Schema.RequiredMode.REQUIRED,
//            example =
//                    "17252"
//    )
//    @NotNull(message = "流程定义的编号不能为空")
//    private String processDefinitionId;

    @Schema(
            description = "描述",
            example = "你猜"
    )
    private String description;

    @Schema(
            description = "树id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "12781"
    )
    @NotNull(message = "树id不能为空")
    private Long processTreeId;


    private List<BpmBindTaskAssignRuleVO> assigns;

    private Set<Long> eqpIds;

    @Schema(
            description = "定时任务id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1"
    )
    private Long quartzId;

    private BpmModelPageItemRespVO model;
}
