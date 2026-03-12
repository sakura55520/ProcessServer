package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免备件导入有问题
public class RepairExcelVO {


    @ExcelProperty("备件名称")
    private String repairName;


    @ExcelProperty("物料编码")
    private String repairNumber;


    @ExcelProperty("备件类型")
    private String categoryVosString;

    @ExcelProperty("备件级别")
    private String repairLevel;


    @ExcelProperty("规格型号")
    private String repairModel;


    @ExcelProperty("原厂备件")
    private Boolean oemPart;


    @ExcelProperty("生产厂家")
    private String manufacturer;



    @ExcelProperty("替代备件")
    private String replacePartInfosString;



    @ExcelProperty("关联设备出厂编号")
    private String eqpModulesString;


    @ExcelProperty("寿命监控")
    private String lifeMonitor;


    @ExcelProperty("寿命监控单位")
    private String lifeMonitorUnit;

    @ExcelProperty("参考单价")
    private Integer repairCost;


    @ExcelProperty("单位")
    private String repairUnit;



}
