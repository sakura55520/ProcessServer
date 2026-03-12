package com.cczn.pms.module.repair.controller.admin.orderoutbound.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 备件入库记录 Excel VO
 *
 * @author 管理员
 */
@Data
public class OrderOutboundExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("出库单号")
    private String outboundNumber;

    @ExcelProperty("类型：出库")
    private String repairOrderType;

    @ExcelProperty("出库类型")
    private String outboundType;

    @ExcelProperty("仓库ID")
    private Long warehouseId;

    @ExcelProperty("出库日期")
    private LocalDateTime outboundDate;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
