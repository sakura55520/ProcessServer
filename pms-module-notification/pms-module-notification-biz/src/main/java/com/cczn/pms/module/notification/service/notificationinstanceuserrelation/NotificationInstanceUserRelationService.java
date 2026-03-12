package com.cczn.pms.module.notification.service.notificationinstanceuserrelation;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo.*;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstanceuserrelation.NotificationInstanceUserRelationDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 消息实例 和 接收人 关联 Service 接口
 *
 * @author 管理员
 */
public interface NotificationInstanceUserRelationService {

    void ackInstanceUserRelation(Long loginUserId, NotificationInstanceUserRelationAckReqVO updateReqVO);

    void updateSendStatus(Long relationId, Integer status);

//    void mock(Long id, Long userId, String message, Boolean needRing, Long instanceRelationId, String taskType, String taskTypeDetail);
}
