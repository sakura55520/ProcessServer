package com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 备件库存预警创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InventoryAlrtCreateReqVO extends InventoryAlrtBaseVO {

}
