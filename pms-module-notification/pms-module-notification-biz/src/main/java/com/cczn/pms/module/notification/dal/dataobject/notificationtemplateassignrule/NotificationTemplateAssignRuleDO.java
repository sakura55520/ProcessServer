package com.cczn.pms.module.notification.dal.dataobject.notificationtemplateassignrule;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 通知策略 DO
 *
 * @author 管理员
 */
@TableName("notification_template_assign_rule")
@KeySequence("notification_template_assign_rule_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationTemplateAssignRuleDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 通知模版的编号
     */
    private Long templateId;
    /**
     * 规则类型
     */
    private Integer type;
    /**
     * 规则值，JSON 数组，或者字符串
     */
    private String options;
    /**
     * 通知方式的key
     */
    private String eventKey;
    /**
     * 通知方式的key
     */
    private String channelKey;
    /**
     * 通知事件（时间限制）的key
     */
    private String timeEventKey;
    /**
     * 通知事件（时间限制）的 value
     */
    private Long timeEventValue;

}
