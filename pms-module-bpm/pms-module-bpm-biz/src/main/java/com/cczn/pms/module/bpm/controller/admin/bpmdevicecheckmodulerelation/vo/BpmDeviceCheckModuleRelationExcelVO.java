package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo;

import lombok.*;

import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 点检单和设备（腔室）关联 Excel VO
 *
 * @author 管理员
 */
@Data
public class BpmDeviceCheckModuleRelationExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("点检单 id")
    private Long deviceCheckId;

    @ExcelProperty("点检单 关联的 eqp id")
    private Long eqpId;

    @ExcelProperty("点检单 关联的 eqp name")
    private String eqpName;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
