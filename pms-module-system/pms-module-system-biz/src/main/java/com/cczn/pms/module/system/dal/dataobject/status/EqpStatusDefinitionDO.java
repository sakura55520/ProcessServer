package com.cczn.pms.module.system.dal.dataobject.status;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 设备状态模型状态定义 DO
 *
 * @author 管理员
 */
@TableName("system_eqp_status_definition")
@KeySequence("system_eqp_status_definition_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EqpStatusDefinitionDO extends BaseDO {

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
     * 状态名
     */
    private String statusName;
    /**
     * 逻辑
     */
    private String logic;
    /**
     * 颜色
     */
    private String color;

    /**
     * 内置状态
     */
    private Boolean internal;

}
