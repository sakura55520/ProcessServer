package com.cczn.pms.module.system.dal.dataobject.eqpcardconfig;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 设备台账卡片配置 DO
 *
 * @author 管理员
 */
@TableName("system_eqp_card_config")
@KeySequence("system_eqp_card_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EqpCardConfigDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 属性字段
     */
    private String field;
    /**
     * 属性名
     */
    private String fieldName;
    /**
     * 0禁用 1启用
     */
    private Boolean enabled;
    /**
     * 排序
     */
    private Integer sort;

}
