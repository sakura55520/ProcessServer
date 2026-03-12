package com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 通知模版 Excel VO
 *
 * @author 管理员
 */
@Data
public class NotificationTemplateExcelVO {

    @ExcelProperty("编号")
    private Long id;

    @ExcelProperty("通知模版")
    private String template;

    @ExcelProperty("事件名称")
    private String eventName;

    @ExcelProperty("事件key")
    private String eventKey;

    @ExcelProperty("是否开启")
    private Boolean enable;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
