package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;
import javax.validation.constraints.NotNull;

/**
 * BPM 机器维修工作流 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class BpmDeviceRepairBaseVO {

    @Schema(
            description = "流程实例的编号",
            example = "8368"
    )
    private String processInstanceId;

    @Schema(
            description = "流程实例的编号",
            example = "8368"
    )
    private String processDefinitionId;

    @Schema(
            description = "触发人",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "10293"
    )
    private Long userId;

    @Schema(
            description = "维修原因",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "不喜欢"
    )
    private String reason;

    @Schema(
            description = "维修结果",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer result;

    @Schema(
            description = "维修类型",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "2"
    )
    @NotNull(message = "维修类型不能为空")
    private String type;

    @Schema(
            description = "表单数据",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "表单数据不能为空")
    private String formData;

    /**
     * 该字段非客户端上传，需要自己补全
     */
    @Schema(
            description = "设备模型树的编号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "29729"
    )
    private Long processTreeId;

    @Schema(
            description = "业务层的结果",
            example = "29729"
    )
    private Integer wrapResult;

    @Schema(
            description = "流程标识",
            example = "29729"
    )
    private String flowKey;
}
