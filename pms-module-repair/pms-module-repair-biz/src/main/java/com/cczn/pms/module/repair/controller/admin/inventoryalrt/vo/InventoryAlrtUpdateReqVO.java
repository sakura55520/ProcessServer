package com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 备件库存预警更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InventoryAlrtUpdateReqVO extends InventoryAlrtBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "11193")
    @NotNull(message = "主键不能为空")
    private Long id;

}
