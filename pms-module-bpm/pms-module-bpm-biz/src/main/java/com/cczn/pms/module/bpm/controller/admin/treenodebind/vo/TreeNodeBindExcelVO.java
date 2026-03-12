package com.cczn.pms.module.bpm.controller.admin.treenodebind.vo;

import lombok.*;

import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * Bpm 流程定义的拓展 Excel VO
 *
 * @author 管理员
 */
@Data
public class TreeNodeBindExcelVO {

    @ExcelProperty("编号")
    private Long id;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("流程模型的编号")
    private String modelKey;

    @ExcelProperty("描述")
    private String description;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("树id")
    private Long processTreeId;

}
