package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 配件所在仓库的库存量创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarehouseStockCreateReqVO extends WarehouseStockBaseVO {

}
