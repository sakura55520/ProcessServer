package com.cczn.pms.module.system.dal.dataobject.status;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 状态模型-互斥配置 DO
 *
 * @author 管理员
 */
@TableName("system_eqp_status_mutex")
@KeySequence("system_eqp_status_mutex_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EqpStatusMutexDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 设备状态模型id
     */
    private Long statusModelId;
    /**
     * 状态id
     */
    private Long statusFromId;
    /**
     * 状态id
     */
    private Long statusToId;
    /**
     * 状态名
     */
    private String  statusFromName;
    /**
     * 状态名
     */
    private String statusToName;

    /**
     * 互斥状态 0禁止变化 1允许变化
     */
    private Boolean enabled;

}
