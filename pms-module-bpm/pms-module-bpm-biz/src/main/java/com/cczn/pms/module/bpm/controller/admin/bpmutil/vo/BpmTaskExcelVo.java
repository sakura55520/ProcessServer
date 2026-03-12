package com.cczn.pms.module.bpm.controller.admin.bpmutil.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class BpmTaskExcelVo {
    @ExcelProperty("表单主键")
    private Long id;

    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("触发人Id")
    private Long userId;

    @ExcelProperty("触发人")
    private String userName;

    @ExcelProperty("表单类型")
    private String type;

    @ExcelProperty("触发原因")
    private String reason;

    @ExcelProperty("表单结果")
    private String result;

    @ExcelProperty("设备模型树的编号")
    private Long bpmProcessTreeId;

    @ExcelIgnore
    private String formData;

    @ExcelIgnore
    //实际上还是Map<String,Object>
    private String formConf;
}
