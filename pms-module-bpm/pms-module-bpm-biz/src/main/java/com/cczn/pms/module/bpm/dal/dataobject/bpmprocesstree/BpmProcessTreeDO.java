package com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 过程分类树 DO
 *
 * @author 管理员
 */
@TableName("bpm_process_tree")
@KeySequence("bpm_process_tree_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BpmProcessTreeDO extends BaseDO {

    /**
     * 节点id
     */
    @TableId
    private Long id;
    /**
     * 节点名称
     */
    private String name;
    /**
     * 父节点id
     */
    private Long parentId;
    /**
     * 显示顺序
     */
    private Integer sort;
    /**
     * 部门状态（0正常 1停用）
     */
    private Byte status;
    /**
     * 字典键值
     */
    private String dictValue;
    /**
     * 字典类型
     */
    private String dictType;

}
