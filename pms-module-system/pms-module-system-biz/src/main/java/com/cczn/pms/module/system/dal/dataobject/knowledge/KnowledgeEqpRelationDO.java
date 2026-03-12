package com.cczn.pms.module.system.dal.dataobject.knowledge;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 知识与设备关联 DO
 *
 * @author 管理员
 */
@TableName("system_knowledge_eqp_relation")
@KeySequence("system_knowledge_eqp_relation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeEqpRelationDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 知识id
     */
    private Long knowledgeId;
    /**
     * 设备id
     */
    private Long eqpId;
    /**
     * 设备名
     */
    private String eqpName;

}
