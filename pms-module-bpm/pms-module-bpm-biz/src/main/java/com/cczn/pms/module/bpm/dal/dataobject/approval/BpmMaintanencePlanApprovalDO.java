package com.cczn.pms.module.bpm.dal.dataobject.approval;

import lombok.*;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 保养计划审批 DO
 *
 * @author 管理员
 */
@TableName("bpm_maintanence_plan_approval")
@KeySequence("bpm_maintanence_plan_approval_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BpmMaintanencePlanApprovalDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 触发人
     */
    private Long userId;
    /**
     * 审批类型
     */
    private String type;
    /**
     * 审批原因
     */
    private String reason;
    /**
     * 业务层结果 1 待办 10已办
     */
    private Integer wrapResult;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 过程模型树的编号
     */
    private Long bpmProcessTreeId;
    /**
     * 审批结果
     */
    private Integer result;
    /**
     * 表单数据
     */
    private String formData;
    /**
     * 工单完成时间
     */
    private LocalDateTime endTime;

}
