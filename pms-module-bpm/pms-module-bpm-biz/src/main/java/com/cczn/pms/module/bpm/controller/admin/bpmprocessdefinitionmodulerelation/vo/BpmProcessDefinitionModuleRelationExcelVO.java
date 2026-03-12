package com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 流程定义 和设备（腔室）关联 Excel VO
 *
 * @author 管理员
 */
@Data
public class BpmProcessDefinitionModuleRelationExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("流程定义（flowable）的编号")
    private String processDefinitionId;

    @ExcelProperty("流程定义（mysql自增id）的编号")
    private Long processDefinitionExtId;

    @ExcelProperty("流程定义 关联的 eqp id")
    private Long eqpId;

    @ExcelProperty("流程定义 关联的 eqp name")
    private String eqpName;


    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
