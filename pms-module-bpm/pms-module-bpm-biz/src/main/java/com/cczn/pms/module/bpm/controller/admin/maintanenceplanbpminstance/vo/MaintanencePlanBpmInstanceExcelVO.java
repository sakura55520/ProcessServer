package com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 保养计划-流程实例关联 Excel VO
 *
 * @author 管理员
 */
@Data
public class MaintanencePlanBpmInstanceExcelVO {

    @ExcelProperty("保养计划主键")
    private Long id;

    @ExcelProperty("保养单的id")
    private Long bpmMaintanenceId;

    @ExcelProperty("保养计划的id")
    private Long bpmMaintanencePlanId;

    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
