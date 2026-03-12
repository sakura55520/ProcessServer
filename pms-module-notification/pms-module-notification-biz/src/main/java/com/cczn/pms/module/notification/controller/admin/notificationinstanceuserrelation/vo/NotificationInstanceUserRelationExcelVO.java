package com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 消息实例 和 接收人 关联 Excel VO
 *
 * @author 管理员
 */
@Data
public class NotificationInstanceUserRelationExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("消息实例 关联的 user id")
    private Long userId;

    @ExcelProperty("是否已读")
    private Integer ackStatus;

    @ExcelProperty("阅读时间")
    private LocalDateTime ackTime;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("消息实例的编号")
    private Long notificationInstanceId;

    @ExcelProperty("该消息对应的原始推送规则")
    private Long notificationAssignRuleId;

    @ExcelProperty("发送状态")
    private Integer sendStatus;

    @ExcelProperty("阅读时间")
    private LocalDateTime sendPlanTime;

}
