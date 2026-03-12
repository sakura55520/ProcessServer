package com.cczn.pms.module.notification.dal.dataobject.notificationinstance;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 消息实例 DO
 *
 * @author 管理员
 */
@TableName("notification_instance")
@KeySequence("notification_instance_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationInstanceDO extends BaseDO {

    /**
     * 用户ID
     */
    @TableId
    private Long id;
    /**
     * 事件名称
     */
    private String eventName;
    /**
     * 事件key
     */
    private String eventKey;
    /**
     * 模版编号
     */
    private Long templateId;
    /**
     * 模版参数
     */
    private String templateParams;
    /**
     * 是否已读（只记录第一个已读人）
     */
    private Integer ackStatus;
    /**
     * 阅读时间
     */
    private LocalDateTime ackTime;
    /**
     * 渲染后的模版内容
     */
    private String templateRendered;
    /**
     * 模版原始内容
     */
    private String templateContent;
    /**
     * 处理人
     */
    private Long ackUserId;

}
