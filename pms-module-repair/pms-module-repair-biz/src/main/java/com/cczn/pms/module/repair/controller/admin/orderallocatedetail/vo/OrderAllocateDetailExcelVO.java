package com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 备件调拨详情 Excel VO
 *
 * @author 管理员
 */
@Data
public class OrderAllocateDetailExcelVO {

    @ExcelProperty("主键id")
    private Long id;

    @ExcelProperty("调拨id")
    private Long repairOrderAllocateId;

    @ExcelProperty("system_repair表ID")
    private Long repairId;

    @ExcelProperty("配件编号")
    private String repairNumber;

    @ExcelProperty("配件名称")
    private String repairName;

    @ExcelProperty("备件型号")
    private String repairModel;

    @ExcelProperty("调拨数量")
    private Integer quantity;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
