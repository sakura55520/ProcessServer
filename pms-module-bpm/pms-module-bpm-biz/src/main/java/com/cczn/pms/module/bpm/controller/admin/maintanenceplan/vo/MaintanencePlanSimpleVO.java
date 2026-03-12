package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MaintanencePlanSimpleVO {
    /**
     * 保养计划主键
     */
    private Long id;

    /**
     * 保养类型
     */
    private String type;

    /**
     * 保养归属
     */
    private String belong;

    /**
     * 排期时间
     */
    private LocalDateTime scheduleTime;

    /**
     * eqpId
     */
    private Long eqpId;

    /**
     * 保养计划 关联的 eqp name
     */
    private String eqpName;

    /**
     * 当前操作 0新增 1修改 2删除
     */
    private Integer operateFlag;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
