package com.cczn.pms.module.bpm.dal.dataobject.treenodebind;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * Bpm 流程定义的拓展 DO
 *
 * @author 管理员
 */
@TableName("bpm_tree_node_bind")
@KeySequence("bpm_tree_node_bind_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TreeNodeBindDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 名称
     */
    private String name;
    /**
     * 流程模型的编号
     */
    private String modelId;
    private String processDefinitionId;
    /**
     * 描述
     */
    private String description;
    /**
     * 树id
     */
    private Long processTreeId;

    private Long quartzId;

}
