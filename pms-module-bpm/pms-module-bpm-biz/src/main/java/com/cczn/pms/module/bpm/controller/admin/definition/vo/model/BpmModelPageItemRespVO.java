package com.cczn.pms.module.bpm.controller.admin.definition.vo.model;

import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationRespVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmmodelmodulerelation.BpmModelModuleRelationDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 流程模型的分页的每一项 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmModelPageItemRespVO extends BpmModelBaseVO {

    @Schema(
            description = "编号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1024"
    )
    private String id;

    @Schema(
            description = "表单名字",
            example = "请假表单"
    )
    private String formName;

    @Schema(
            description = "创建时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDateTime createTime;

    private List<BpmModelModuleRelationRespVO> eqps;

    /**
     * 最新部署的流程定义
     */
    private ProcessDefinition processDefinition;

    @Schema(
            description = "流程树的id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1"
    )
    private Long processTreeId;

    @Schema(
            description = "表单数据json"
    )
    private String formJson;


    @Schema(
            description = "规则id"
    )
    private Long treeNodeBindId;

    @Schema(description = "流程定义")
    @Data
    public static class ProcessDefinition {

        @Schema(
                description = "编号",
                requiredMode = Schema.RequiredMode.REQUIRED,
                example = "1024"
        )
        private String id;

        @Schema(
                description = "版本",
                requiredMode = Schema.RequiredMode.REQUIRED,
                example = "1"
        )
        private Integer version;

        @Schema(
                description = "部署时间",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        private LocalDateTime deploymentTime;

        @Schema(
                description = "中断状态-参见 SuspensionState 枚举",
                requiredMode = Schema.RequiredMode.REQUIRED,
                example = "1"
        )
        private Integer suspensionState;

    }

}
