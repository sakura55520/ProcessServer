package com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * BPM 机器维修工作流 DO
 *
 * @author 管理员
 */
@TableName("bpm_device_repair")
@KeySequence("bpm_device_repair_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BpmDeviceRepairDO extends BaseDO {

    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 触发人
     */
    private Long userId;
    /**
     * 维修类型
     */
    private String type;
    /**
     * 维修原因
     */
    private String reason;
    /**
     * 维修结果
     */
    private Integer result;
    /**
     * 业务层维修结果
     */
    private Integer wrapResult;
    /**
     * 维修表单主键
     */
    @TableId
    private Long id;

    /**
     * 表单内容
     */
    private String formData;

    /**
     * 关联的模型树的节点
     */
    private Long bpmProcessTreeId;

    /**
     * 责任人
     */
    private String director;

    /**
     * 工单结束时间
     */
    private LocalDateTime endTime;

    /**
     * 关联工单id
     */
    private String relationProcessInstanceId;

    /**
     * 是否展示 默认展示
     */
    private Boolean displayFlag;

    /**
     * 是否修改时间标识
     */
    private Boolean updateTimeFlag;
}
