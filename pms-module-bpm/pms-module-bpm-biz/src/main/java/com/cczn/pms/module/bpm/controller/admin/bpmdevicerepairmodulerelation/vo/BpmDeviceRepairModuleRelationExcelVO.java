package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo;

import lombok.*;

import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 维修单和设备（腔室）关联 Excel VO
 *
 * @author 管理员
 */
@Data
public class BpmDeviceRepairModuleRelationExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("维修单 id")
    private Long deviceRepairId;

    @ExcelProperty("维修单 关联的 eqp id")
    private Long eqpId;

    @ExcelProperty("维修单 关联的 eqp name")
    private String eqpName;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
