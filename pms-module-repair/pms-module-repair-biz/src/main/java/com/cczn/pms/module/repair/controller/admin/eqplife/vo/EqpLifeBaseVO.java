package com.cczn.pms.module.repair.controller.admin.eqplife.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 设备寿命管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class EqpLifeBaseVO {

    @Schema(description = "寿命管理 关联的 eqp id repair_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27726")
    @NotNull(message = "寿命管理 关联的 eqp id repair_id不能为空")
    private Long eqpRepairId;

    @Schema(description = "寿命管理 关联的设备名/备件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "备件/设备名")
    @NotNull(message = "寿命管理 关联的设备名/备件名不能为空")
    private String eqpRepairName;

    @Schema(description = "寿命管理 关联的设备/备件编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "寿命管理 关联的设备/备件编码不能为空")
    private String eqpRepairNumber;

    @Schema(description = "设备/备件 规格型号")
    private String eqpRepairModel;

    @Schema(description = "类型(备件/设备)", requiredMode = Schema.RequiredMode.REQUIRED, example = "备件/寿命")
    private String type;

    @Schema(description = "寿命预警值（天）")
    private Integer lifeAlarm;

    @Schema(description = "事件通知key", example = "23996")
    private String messageKey;

}
