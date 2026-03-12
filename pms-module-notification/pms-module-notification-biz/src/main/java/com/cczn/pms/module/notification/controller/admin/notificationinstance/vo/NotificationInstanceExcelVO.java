package com.cczn.pms.module.notification.controller.admin.notificationinstance.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 消息实例 Excel VO
 *
 * @author 管理员
 */
@Data
public class NotificationInstanceExcelVO {

    @ExcelProperty("用户ID")
    private Long id;

    @ExcelProperty("事件名称")
    private String eventName;

    @ExcelProperty("事件key")
    private String eventKey;

    @ExcelProperty("模版编号")
    private Long templateId;

    @ExcelProperty("模版参数")
    private String templateParams;

    @ExcelProperty("是否已读（只记录第一个已读人）")
    private Integer ackStatus;

    @ExcelProperty("阅读时间")
    private LocalDateTime ackTime;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("渲染后的模版内容")
    private String templateRendered;

    @ExcelProperty("模版原始内容")
    private String templateContent;

    @ExcelProperty("处理人")
    private Long ackUserId;

}
