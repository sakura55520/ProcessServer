package com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanoperate;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 保养计划历史操作 DO
 *
 * @author 管理员
 */
@TableName("bpm_maintanence_plan_operate")
@KeySequence("bpm_maintanence_plan_operate_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaintanencePlanOperateDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 保养计划主键id
     */
    private Long bpmMaintanencePlanId;

    /**
     * 审批原因
     */
    private String approvalReason;

    /**
     * 当前操作 0当前操作 0新增 1修改 2删除 3无
     */
    private Integer operateFlag;
    /**
     * 保养类型
     */
    private String type;
    /**
     * 保养归属
     */
    private String belong;
    /**
     * 计划时间
     */
    private LocalDateTime planTime;
    /**
     * 排期时间
     */
    private LocalDateTime scheduleTime;

    /**
     * 审批单流程实例的编号
     */
    private String processInstanceId;

    /**
     * 设备名
     */
    private String eqpName;

    /**
     * 设备id
     */
    private Long eqpId;

    /**
     * 备注
     */
    private String remark;
}
