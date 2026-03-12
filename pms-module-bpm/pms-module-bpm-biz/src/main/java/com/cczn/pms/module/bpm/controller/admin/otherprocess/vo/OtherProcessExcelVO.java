package com.cczn.pms.module.bpm.controller.admin.otherprocess.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 其他流程 Excel VO
 *
 * @author 管理员
 */
@Data
public class OtherProcessExcelVO {

    @ExcelProperty("主键id")
    private Long id;

    @ExcelProperty("触发人")
    private Long userId;

    @ExcelProperty("类型")
    private String type;

    @ExcelProperty("原因")
    private String reason;

    @ExcelProperty("流程标识")
    private String flowKey;

    @ExcelProperty("业务层结果")
    private Integer wrapResult;

    @ExcelProperty("结果")
    private Byte result;

    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("表单数据")
    private String formData;

    @ExcelProperty("设备模型树的编号")
    private Long bpmProcessTreeId;

    @ExcelProperty("责任人")
    private String director;

    @ExcelProperty("工单完成时间")
    private LocalDateTime endTime;

}
