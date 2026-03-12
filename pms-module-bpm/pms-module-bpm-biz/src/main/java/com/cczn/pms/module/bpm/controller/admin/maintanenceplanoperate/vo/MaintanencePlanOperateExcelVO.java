package com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 保养计划历史操作 Excel VO
 *
 * @author 管理员
 */
@Data
public class MaintanencePlanOperateExcelVO {

    @ExcelProperty("主键id")
    private Long id;

    @ExcelProperty("保养计划主键id")
    private Long bpmMaintanencePlanId;

    @ExcelProperty("保养类型")
    private String type;

    @ExcelProperty("保养归属")
    private String belong;

    @ExcelProperty("计划时间")
    private LocalDateTime planTime;

    @ExcelProperty("排期时间")
    private LocalDateTime scheduleTime;


    @ExcelProperty("审批单流程实例的编号")
    private String processInstanceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
