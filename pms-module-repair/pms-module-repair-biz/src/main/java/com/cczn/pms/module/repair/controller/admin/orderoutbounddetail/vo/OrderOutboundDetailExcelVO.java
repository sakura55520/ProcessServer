package com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 备件出库明细 Excel VO
 *
 * @author 管理员
 */
@Data
public class OrderOutboundDetailExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("关联出库ID")
    private Long orderOutboundId;

    @ExcelProperty("system_repair表ID")
    private Long repairId;

    @ExcelProperty("配件名称")
    private String repairName;

    @ExcelProperty("工单编号")
    private String repairNumber;

    @ExcelProperty("备件模型")
    private String repairModel;

    @ExcelProperty("入库数量")
    private Integer quantity;

    @ExcelProperty("设备ID")
    private Long eqpId;

    @ExcelProperty("关联过程工单号")
    private String taskOrderNumber;

    @ExcelProperty("申请出库原因")
    private String reason;

    @ExcelProperty("领用人")
    private String owner;

}
