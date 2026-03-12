package com.cczn.pms.module.notification.dal.mysql.notificationinstanceuserrelation;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstanceuserrelation.NotificationInstanceUserRelationDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 消息实例 和 接收人 关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface NotificationInstanceUserRelationMapper extends BaseMapperX<NotificationInstanceUserRelationDO> {

    default List<NotificationInstanceUserRelationDO> selectList(Integer sendStatus,Integer ackStatus,
                                                                LocalDateTime now) {
        MPJLambdaWrapper<NotificationInstanceUserRelationDO> wrapper = JoinWrappers.lambda(NotificationInstanceUserRelationDO.class)
                .selectAll(NotificationInstanceUserRelationDO.class)
                .innerJoin(NotificationInstanceDO.class,
                        NotificationInstanceDO::getId,
                        NotificationInstanceUserRelationDO::getNotificationInstanceId)
                .eqIfAbsent(NotificationInstanceUserRelationDO::getSendStatus, sendStatus)
                .eqIfAbsent(NotificationInstanceDO::getAckStatus,ackStatus)
                .le(NotificationInstanceUserRelationDO::getSendPlanTime, now);
        return selectList(wrapper);
    }

    default List<NotificationInstanceUserRelationDO> selectList(Long instanceId) {
        return selectList(new LambdaQueryWrapperX<NotificationInstanceUserRelationDO>()
                .eqIfPresent(NotificationInstanceUserRelationDO::getNotificationInstanceId,
                        instanceId));

    }

    default List<NotificationInstanceUserRelationDO> selectList(Long assignRuleId,String processInstanceId) {
        return selectList(new LambdaQueryWrapperX<NotificationInstanceUserRelationDO>()
                .eqIfPresent(NotificationInstanceUserRelationDO::getNotificationAssignRuleId, assignRuleId)
                .eqIfPresent(NotificationInstanceUserRelationDO::getProcessInstanceId,processInstanceId));

    }
}
