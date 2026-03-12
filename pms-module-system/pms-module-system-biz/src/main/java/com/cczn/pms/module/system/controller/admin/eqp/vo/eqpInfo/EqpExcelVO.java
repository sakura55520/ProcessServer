package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免设备导入有问题
public class EqpExcelVO {

    @ExcelProperty("设备编号")
    private String eqpNumber;

    @ExcelProperty("设备名称")
    private String eqpName;

    @ExcelProperty("类别")
    private String category;


    @ExcelProperty("设备型号")
    private String eqpModel;


    @ExcelProperty("固定资产编号")
    private String assetNumber;


    @ExcelProperty("使用部门")
    private String department;

    @ExcelProperty("安装地点")
    private String installLocation;

    @ExcelProperty("生产厂家")
    private String manufacturer;

    @ExcelProperty("入厂日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime manufactureDate;


    @ExcelProperty("使用期限")
    private Integer expiryPeriod;


    @ExcelProperty("使用期限单位")
    private String expiryPeriodUnit;


    @ExcelProperty("备注")
    private String remark;


    @ExcelProperty("出厂编号")
    private String factoryNumber;


    @ExcelProperty("工序")
    private String process;


    @ExcelProperty("设备类型")
    private String eqpType;


    @ExcelProperty("验收状态")
    private String inspectionStatus;


    @ExcelProperty("设备状态")
    private String eqpStatus;


    @ExcelProperty("计划验收时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime planInspectionTime;

    @ExcelProperty("实际验收时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime actualInspectionTime;
}
