package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * BPM 机器维修工作流 Excel VO
 *
 * @author 管理员
 */
@Data
public class BpmDeviceRepairExcelVO {

    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("触发人")
    private Long userId;

    @ExcelProperty("维修原因")
    private String reason;

    @ExcelProperty("维修结果")
    private Byte result;

    @ExcelProperty("维修表单主键")
    private Long id;

    @ExcelProperty("维修类型")
    private String type;

    @ExcelProperty("表单数据")
    private String formData;

    @ExcelProperty("设备模型树的编号")
    private Long bpmProcessTreeId;

}
