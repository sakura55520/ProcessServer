package com.cczn.pms.module.notification.dal.dataobject.notificationinstanceuserrelation;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 消息实例 和 接收人 关联 DO
 *
 * @author 管理员
 */
@TableName("notification_instance_user_relation")
@KeySequence("notification_instance_user_relation_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationInstanceUserRelationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 消息实例 关联的 user id
     */
    private Long userId;
    /**
     * 是否已读
     */
    private Integer ackStatus;
    /**
     * 阅读时间
     */
    private LocalDateTime ackTime;
    /**
     * 消息实例的编号
     */
    private Long notificationInstanceId;
    /**
     * 该消息对应的原始推送规则
     */
    private Long notificationAssignRuleId;
    /**
     * 发送状态
     */
    private Integer sendStatus;
    /**
     * 阅读时间
     */
    private LocalDateTime sendPlanTime;

    /**
     * 流程instanceId
     */
    private String processInstanceId;

}
