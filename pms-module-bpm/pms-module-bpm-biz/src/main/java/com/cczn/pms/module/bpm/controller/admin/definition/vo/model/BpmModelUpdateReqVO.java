package com.cczn.pms.module.bpm.controller.admin.definition.vo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 流程模型的更新 Request VO")
@Data
public class BpmModelUpdateReqVO {

    @Schema(
            description = "编号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1024"
    )
    @NotEmpty(message = "编号不能为空")
    private String id;

    @Schema(
            description = "流程标识",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "process_pms"
    )
    private String  key;

    @Schema(
            description = "流程名称",
            example = "PMS"
    )
    private String name;

    @Schema(
            description = "流程描述",
            example = "我是描述"
    )
    private String description;

    @Schema(
            description = "BPMN XML",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String bpmnXml;

    @Schema(
            description = "表单类型-参见 bpm_model_form_type 数据字典",
            example = "1"
    )
    private Integer formType;
    @Schema(
            description = "表单编号-在表单类型为 {@link BpmModelFormTypeEnum#CUSTOM} 时，必须非空",
            example = "1024"
    )
    private Long formId;
    @Schema(
            description = "自定义表单的提交路径，使用 Vue 的路由地址-在表单类型为 {@link BpmModelFormTypeEnum#CUSTOM} 时，必须非空",
            example = "/bpm/oa/leave/create"
    )
    private String formCustomCreatePath;
    @Schema(
            description = "自定义表单的查看路径，使用 Vue 的路由地址-在表单类型为 {@link BpmModelFormTypeEnum#CUSTOM} 时，必须非空",
            example = "/bpm/oa/leave/view"
    )
    private String formCustomViewPath;

    @Schema(
            description = "自定义表单的权限",
            example = "{}"
    )
    private String formPermission;


    @Schema(
            description = "表单关联的设备",
            requiredMode
                    = Schema.RequiredMode.REQUIRED
    )
//    @NotNull(message = "表单关联的设备不能为空")
    private List<Long> eqpIds;

    @Schema(
            description = "流程树的id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1"
    )
    @NotNull(message = "流程树的id不能为空")
    private Long processTreeId;

    @Schema(
            description = "定时任务id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1"
    )
    private Long quartzId;
}
