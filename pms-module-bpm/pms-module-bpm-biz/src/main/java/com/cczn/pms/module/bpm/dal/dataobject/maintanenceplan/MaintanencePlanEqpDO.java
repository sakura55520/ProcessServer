package com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance.MaintanencePlanBpmInstanceDO;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 保养计划 DO
 *
 * @author 管理员
 */
@TableName("bpm_maintanence_plan")
@KeySequence("bpm_maintanence_plan_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaintanencePlanEqpDO extends BaseDO {

    /**
     * 保养计划主键
     */
    @TableId
    private Long id;
    /**
     * 创建人
     */
    private Long userId;
    /**
     * 保养类型
     */
    private String type;

    /*
     * 流程实例关联
     * */
    private List<MaintanencePlanBpmInstanceDO> processInstances;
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
     * 实际完成时间
     */
    private LocalDateTime actualCompleteTime;
    /**
     * 备注
     */
    private String comment;
    /**
     * 保养计划 关联的 eqp id
     */
    private Long eqpId;
    /**
     * 保养计划 关联的 eqp name
     */
    private String eqpName;

    /**
     * 任务状态
     */
    private Integer status;
    /*
     *  保养计划关联的设备 分类
     * */
    private String category;

    private String department;

    /**
     * 审批状态 0草稿  1审批中 2生效中（通过审批） 3 被驳回  4 待删除
     */
    private Integer approvalStatus;

    /**
     * 当前操作 0新增 1修改 2删除
     */
    private Integer operateFlag;
}
