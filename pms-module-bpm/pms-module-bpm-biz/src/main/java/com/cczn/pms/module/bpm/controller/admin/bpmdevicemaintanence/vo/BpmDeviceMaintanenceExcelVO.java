package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * BPM 机器保养工作流 Excel VO
 *
 * @author 管理员
 */
@Data
public class BpmDeviceMaintanenceExcelVO {

    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("触发人")
    private Long userId;

    @ExcelProperty("保养原因")
    private String reason;

    @ExcelProperty("保养结果")
    private Byte result;

    @ExcelProperty("保养表单主键")
    private Long id;

    @ExcelProperty("保养类型")
    private String type;

    @ExcelProperty("表单数据")
    private String formData;

    @ExcelProperty("设备模型树的编号")
    private Long bpmProcessTreeId;

}
