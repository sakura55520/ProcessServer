package com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过 Excel VO
 *
 * @author 管理员
 */
@Data
public class ProcessInstanceUserRelationExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @ExcelProperty("维修单 关联的 user id")
    private Long userId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
