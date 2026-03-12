package com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 过程分类树 Excel VO
 *
 * @author 管理员
 */
@Data
public class BpmProcessTreeExcelVO {

    @ExcelProperty("节点id")
    private Long id;

    @ExcelProperty("节点名称")
    private String name;

    @ExcelProperty("父节点id")
    private Long parentId;

    @ExcelProperty("显示顺序")
    private Integer sort;

    @ExcelProperty("部门状态（0正常 1停用）")
    private Byte status;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("字典键值")
    private String dictValue;

    @ExcelProperty("字典类型")
    private String dictType;

}
