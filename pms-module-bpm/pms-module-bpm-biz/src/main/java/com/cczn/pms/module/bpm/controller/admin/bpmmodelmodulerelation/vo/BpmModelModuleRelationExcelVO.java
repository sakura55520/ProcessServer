package com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo;

import lombok.*;

import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 流程定义 和设备（腔室）关联 Excel VO
 *
 * @author 管理员
 */
@Data
public class BpmModelModuleRelationExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("流程定义（mysql自增id）的编号")
    private Long processTreeId;

    @ExcelProperty("流程定义 关联的 eqp id")
    private Long eqpId;

    @ExcelProperty("流程定义 关联的 eqp name")
    private String eqpName;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    /**
     * 流程定义 key
     */
    @ExcelProperty("流程定义")
    private String flowKey;

}
