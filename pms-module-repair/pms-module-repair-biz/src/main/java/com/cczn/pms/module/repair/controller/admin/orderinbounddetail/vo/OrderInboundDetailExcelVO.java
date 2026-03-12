package com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 入库配件明细 Excel VO
 *
 * @author 管理员
 */
@Data
public class OrderInboundDetailExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("system_repair表ID")
    private Long repairId;

    @ExcelProperty("配件编号")
    private String repairNumber;

    @ExcelProperty("配件名称")
    private String repairName;

    @ExcelProperty("备件型号")
    private String repairModel;

    @ExcelProperty("入库数量")
    private Integer quantity;

}
