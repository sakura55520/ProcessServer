package com.cczn.pms.module.notification.service.notificationchannel;

import com.cczn.pms.module.system.api.user.dto.AdminUserFullInfoRespDTO;

import java.util.Map;

public interface NotificationChannelService {

    void invoke(Map<String, Object> config, Long instanceRelationId, AdminUserFullInfoRespDTO user,
                String subject,
                String message) throws Exception;
}
