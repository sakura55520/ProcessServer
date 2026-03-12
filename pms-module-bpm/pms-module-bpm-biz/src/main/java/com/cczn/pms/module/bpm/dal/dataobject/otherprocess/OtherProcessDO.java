package com.cczn.pms.module.bpm.dal.dataobject.otherprocess;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 其他流程 DO
 *
 * @author 管理员
 */
@TableName("bpm_other_process")
@KeySequence("bpm_other_process_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OtherProcessDO extends BaseDO {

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
     * 类型
     */
    private String type;
    /**
     * 原因
     */
    private String reason;
    /**
     * 流程标识
     */
    private String flowKey;
    /**
     * 业务层结果
     */
    private Integer wrapResult;
    /**
     * 结果
     */
    private Integer result;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 表单数据
     */
    private String formData;
    /**
     * 设备模型树的编号
     */
    private Long bpmProcessTreeId;
    /**
     * 责任人
     */
    private String director;
    /**
     * 工单完成时间
     */
    private LocalDateTime endTime;

    /**
     * 设备id
     */
    private Long eqpId;
    /**
     * 设备名
     */
    private String eqpName;

    /**
     * 是否展示标识
     */
    private Boolean displayFlag;

    /**
     * 是否修改时间标识
     */
    private Boolean updateTimeFlag;

}
