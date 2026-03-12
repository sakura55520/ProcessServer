package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.*;

/**
 * 点检单和设备（腔室）关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class BpmDeviceCheckModuleRelationBaseVO {

    @Schema(description = "点检单 id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31216")
    @NotNull(message = "点检单 id不能为空")
    private Long deviceCheckId;

    @Schema(description = "点检单 关联的 eqp id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3843")
    @NotNull(message = "点检单 关联的 eqp id不能为空")
    private Long eqpId;

    @Schema(description = "点检单 关联的 eqp name", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "点检单 关联的 eqp name不能为空")
    private String eqpName;
}
