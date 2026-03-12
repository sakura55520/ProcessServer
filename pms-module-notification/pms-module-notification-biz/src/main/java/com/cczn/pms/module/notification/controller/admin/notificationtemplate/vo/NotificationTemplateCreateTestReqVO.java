package com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo;

import lombok.Data;
import lombok.ToString;

import java.util.Map;


@Data
@ToString(callSuper = true)
public class NotificationTemplateCreateTestReqVO {
    private String key;
    private Map<String, Object> params;
}
