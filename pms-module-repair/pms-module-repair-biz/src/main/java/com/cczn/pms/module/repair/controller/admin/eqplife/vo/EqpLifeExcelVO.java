package com.cczn.pms.module.repair.controller.admin.eqplife.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备寿命管理 Excel VO
 *
 * @author 管理员
 */
@Data
public class EqpLifeExcelVO {

    @ExcelProperty("寿命管理主键")
    private Long id;

    @ExcelProperty("寿命管理 关联的 eqp id repair_id")
    private Long eqpRepairId;

    @ExcelProperty("寿命管理 关联的设备名/备件名")
    private String eqpRepairName;

    @ExcelProperty("寿命管理 关联的设备/备件编码")
    private String eqpRepairNumber;

    @ExcelProperty("设备/备件 规格型号")
    private String eqpRepairModel;

    @ExcelProperty("类型(备件/设备)")
    private String type;

    @ExcelProperty("寿命预警值（天）")
    private Integer lifeAlarm;

    @ExcelProperty("事件通知方式Key")
    private String messageKey;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
