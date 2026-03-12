package com.cczn.pms.module.notification.controller.admin.notificationutil.vo;


import com.cczn.pms.module.notification.dal.dataobject.notificationtemplateassignrule.NotificationTemplateAssignRuleDO;
import lombok.Data;

import java.util.Set;

@Data
public class NotificationAssign {
    private Set<Long> userIds;
    private NotificationTemplateAssignRuleDO assignRule;
}
