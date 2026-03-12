package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.*;

/**
 * 维修单和设备（腔室）关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class BpmDeviceRepairModuleRelationBaseVO {

    @Schema(description = "维修单 id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25807")
    @NotNull(message = "维修单 id不能为空")
    private Long deviceRepairId;

    @Schema(description = "维修单 关联的 eqp id", requiredMode = Schema.RequiredMode.REQUIRED, example = "316")
    @NotNull(message = "维修单 关联的 eqp id不能为空")
    private Long eqpId;

    @Schema(description = "维修单 关联的 eqp name", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotNull(message = "维修单 关联的 eqp name不能为空")
    private String eqpName;
}
