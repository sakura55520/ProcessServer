package com.cczn.pms.module.system.dal.dataobject.knowledgewarehouse;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 知识库 DO
 *
 * @author 管理员
 */
@TableName("system_knowledge_warehouse")
@KeySequence("system_knowledge_warehouse_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeWarehouseDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 知识库名称
     */
    private String name;
    /**
     * 知识库树id
     */
    private Long treeId;
    /**
     * 描述
     */
    private String remark;
    /**
     * 0下线 1发布
     */
    private Integer status;
    /**
     * 修改时间
     */
    private LocalDateTime modifyTime;

}
