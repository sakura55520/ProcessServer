package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 配件所在仓库的库存量 Excel VO
 *
 * @author 管理员
 */
@Data
public class WarehouseStockExcelVO {

    @ExcelProperty("主键id")
    private Long id;

    @ExcelProperty("system_warehouse表id")
    private Long warehouseId;

    @ExcelProperty("system_repair表id")
    private Long repairId;

    @ExcelProperty("库存量")
    private Integer stock;

}
