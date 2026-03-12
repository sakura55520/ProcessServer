package com.cczn.pms.module.bpm.controller.admin.bpmutil.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BpmTaskRespExcel {
    @ExcelProperty("用户名")
    private String userName;
    @ExcelProperty("用户id")
    private Long userId;

    @ExcelProperty("任务名称")
    private String name;

    @ExcelProperty("任务结果")
    private String result;
    @ExcelProperty("审批原因")
    private String reason;

    @ExcelProperty("流程实例编号")
    private String processInstanceId;

    @ExcelProperty(
            "接收时间"
    )
    private LocalDateTime claimTime;

    @ExcelProperty(
            "创建时间"
    )
    private LocalDateTime createTime;
    @ExcelProperty("结束时间")
    private LocalDateTime endTime;
    @ExcelProperty("持续时间")
    private Long durationInMillis;

}
