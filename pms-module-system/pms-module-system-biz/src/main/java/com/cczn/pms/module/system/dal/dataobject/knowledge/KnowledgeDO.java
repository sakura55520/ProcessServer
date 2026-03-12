package com.cczn.pms.module.system.dal.dataobject.knowledge;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 知识内容 DO
 *
 * @author 管理员
 */
@TableName("system_knowledge")
@KeySequence("system_knowledge_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 知识名
     */
    private String name;
    /**
     * 所属知识库id
     */
    private Long warehouseId;
    /**
     * 关键词
     */
    private String keyWord;
    /**
     * 富文本内容
     */
    private String content;

}
