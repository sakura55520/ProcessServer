package com.cczn.pms.module.notification.dal.dataobject.notificationtemplate;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 通知模版 DO
 *
 * @author 管理员
 */
@TableName("notification_template")
@KeySequence("notification_template_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationTemplateDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 通知模版
     */
    private String template;
    /**
     * 事件名称
     */
    private String eventName;
    /**
     * 事件key
     */
    private String eventKey;
    /**
     * 是否开启
     */
    private Boolean enable;

}
