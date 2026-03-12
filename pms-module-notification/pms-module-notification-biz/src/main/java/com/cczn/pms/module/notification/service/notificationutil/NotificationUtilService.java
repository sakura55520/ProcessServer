package com.cczn.pms.module.notification.service.notificationutil;

import com.cczn.pms.module.notification.controller.admin.notificationutil.vo.NotificationAssign;

import java.util.Map;
import java.util.Set;

public interface NotificationUtilService {

    Set<NotificationAssign> getUserIds(Long templateId, Map<String, Object> params);

    Map<String,Object> getChannelConfig(String channelKey);

    String scanUnsend() throws Exception;
}
