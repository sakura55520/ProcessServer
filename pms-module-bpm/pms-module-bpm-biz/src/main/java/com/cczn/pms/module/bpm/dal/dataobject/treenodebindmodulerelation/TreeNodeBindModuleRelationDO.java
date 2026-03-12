package com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 流程定义 和设备（腔室）关联 DO
 *
 * @author 管理员
 */
@TableName("bpm_tree_node_bind_module_relation")
@KeySequence("bpm_tree_node_bind_module_relation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TreeNodeBindModuleRelationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 流程定义 关联的 eqp id
     */
    private Long eqpId;
    /**
     * 流程定义 关联的 eqp name
     */
    private String eqpName;
    /**
     * 流程绑定（mysql自增id）的编号
     */
    private Long treeNodeBindId;

    private Long processTreeId;

    private String flowKey;
}
