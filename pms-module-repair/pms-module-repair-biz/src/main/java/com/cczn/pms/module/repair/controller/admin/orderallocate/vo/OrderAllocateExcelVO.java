package com.cczn.pms.module.repair.controller.admin.orderallocate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 备件调拨 Excel VO
 *
 * @author 管理员
 */
@Data
public class OrderAllocateExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("调拨单号")
    private String allocateNumber;

    @ExcelProperty("类型：调拨")
    private String repairOrderType;

    @ExcelProperty("调拨类型")
    private String allocateType;

    @ExcelProperty("调拨出库id")
    private Long fromWarehouseId;

    @ExcelProperty("调拨入库id")
    private Long toWarehouseId;

    @ExcelProperty("调拨日期")
    private LocalDateTime allocateDate;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
