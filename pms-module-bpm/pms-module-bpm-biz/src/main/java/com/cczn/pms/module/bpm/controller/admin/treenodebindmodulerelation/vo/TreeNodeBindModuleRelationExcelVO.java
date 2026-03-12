package com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo;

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
public class TreeNodeBindModuleRelationExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("流程定义 关联的 eqp id")
    private Long eqpId;

    @ExcelProperty("流程定义 关联的 eqp name")
    private String eqpName;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("流程绑定（mysql自增id）的编号")
    private Long treeNodeBindId;

    private Long processTreeId;

    private String flowKey;
}
