package com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 保养计划-流程实例关联 DO
 *
 * @author 管理员
 */
@TableName("bpm_maintanence_plan_bpm_instance")
@KeySequence("bpm_maintanence_plan_bpm_instance_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaintanencePlanBpmInstanceDO extends BaseDO {

    /**
     * 保养计划主键
     */
    @TableId
    private Long id;
    /**
     * 保养单的id
     */
    private Long bpmMaintanenceId;
    /**
     * 保养计划的id
     */
    private Long bpmMaintanencePlanId;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;

}
