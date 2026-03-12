package com.cczn.pms.module.repair.controller.admin.monitorstock.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 仓库配件监控规则 Excel VO
 *
 * @author 管理员
 */
@Data
public class MonitorStockExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("warehouse_repair 仓库配件库存关联表ID")
    private Long repairWarehouseStockId;

    @ExcelProperty("数量")
    private Integer stockUpperLimit;

}
