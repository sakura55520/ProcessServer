package com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过 DO
 *
 * @author 管理员
 */
@TableName("bpm_process_instance_user_relation")
@KeySequence("bpm_process_instance_user_relation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcessInstanceUserRelationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 维修单 关联的 user id
     */
    private Long userId;

    /**
     * 部门id
     */
    private Long deptId;
}
