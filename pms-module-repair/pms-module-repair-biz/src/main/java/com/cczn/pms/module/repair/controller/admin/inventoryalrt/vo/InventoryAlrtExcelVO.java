package com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 备件库存预警 Excel VO
 *
 * @author 管理员
 */
@Data
public class InventoryAlrtExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("备件id")
    private Long repairId;

    @ExcelProperty("备件名")
    private String repairName;

    @ExcelProperty("备件编码")
    private String repairNumber;

    @ExcelProperty("备件 规格型号")
    private String repairModel;

    @ExcelProperty("选择仓库")
    private List<Long> treeIds;

    @ExcelProperty("库存预警值")
    private Integer alertValue;

    @ExcelProperty("事件通知方式Key")
    private String messageKey;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
