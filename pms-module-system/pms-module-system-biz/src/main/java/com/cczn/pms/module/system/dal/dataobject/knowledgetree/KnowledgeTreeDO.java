package com.cczn.pms.module.system.dal.dataobject.knowledgetree;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 知识库所属树 DO
 *
 * @author 管理员
 */
@TableName("system_knowledge_tree")
@KeySequence("system_knowledge_tree_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeTreeDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 节点名称
     */
    private String nodeName;
    /**
     * 层级名称
     */
    private String levelName;
    /**
     * 上一层级id
     */
    private Long parentId;
    /**
     * 描述
     */
    private String remark;

}
