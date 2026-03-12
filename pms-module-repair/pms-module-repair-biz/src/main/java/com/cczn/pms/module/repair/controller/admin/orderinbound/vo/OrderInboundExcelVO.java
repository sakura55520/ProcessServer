package com.cczn.pms.module.repair.controller.admin.orderinbound.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 备件入库记录 Excel VO
 *
 * @author 管理员
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免备件导入有问题
public class OrderInboundExcelVO {

    @ExcelProperty("入库仓库")
    private String warehouseName;

    @ExcelProperty("入库类型")
    private String inboundType;

    @ExcelProperty("物料编码")
    private String repairNumber;

    @ExcelProperty("入库数量")
    private Integer quantity;

}
