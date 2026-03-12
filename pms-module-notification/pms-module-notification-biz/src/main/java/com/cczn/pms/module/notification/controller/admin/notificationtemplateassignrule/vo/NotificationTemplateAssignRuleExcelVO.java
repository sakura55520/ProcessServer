package com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 通知策略 Excel VO
 *
 * @author 管理员
 */
@Data
public class NotificationTemplateAssignRuleExcelVO {

    @ExcelProperty("编号")
    private Long id;

    @ExcelProperty("通知模版的编号")
    private Long templateId;

    @ExcelProperty("规则类型")
    private Byte type;

    @ExcelProperty("规则值，JSON 数组，或者字符串")
    private String options;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("内部消息key")
    private String eventKey;

    @ExcelProperty("通知方式的key")
    private String channelKey;

    @ExcelProperty("通知事件（时间限制）的key")
    private String timeEventKey;

    @ExcelProperty("通知事件（时间限制）的 value")
    private Long timeEventValue;

}
