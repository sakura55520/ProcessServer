package com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 报表——任务时间消耗 DO
 *
 * @author 管理员
 */
@TableName("bpm_task_time_consume")
@KeySequence("bpm_task_time_consume_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskTimeConsumeDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 设备id
     */
    private Long eqpId;
    /**
     * 工单id
     */
    private Long relationId;
    /**
     * 工单类型 点检 维修 保养
     */
    private String type;
    /**
     * 工单流程id
     */
    private String processInstanceId;
    /**
     * 节点操作用户id
     */
    private Long userId;
    /**
     * 节点名
     */
    private String taskName;
    /**
     * 节点结束时间
     */
    private LocalDateTime endTime;

    /**
     * 节点耗时分组
     */
    private Integer costMinute;
}
