package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo;

import lombok.*;

import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 保养单和设备（腔室）关联 Excel VO
 *
 * @author 管理员
 */
@Data
public class BpmDeviceMaintanenceModuleRelationExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("保养单 id")
    private Long deviceMaintanenceId;

    @ExcelProperty("保养单 关联的 eqp id")
    private Long eqpId;

    @ExcelProperty("保养单 关联的 eqp name")
    private String eqpName;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
