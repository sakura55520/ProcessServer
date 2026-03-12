package com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 维修单和设备（腔室）关联 DO
 *
 * @author 管理员
 */
@TableName("bpm_device_repair_module_relation")
@KeySequence("bpm_device_repair_module_relation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BpmDeviceRepairModuleRelationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 维修单 id
     */
    private Long deviceRepairId;
    /**
     * 维修单 关联的 eqp id
     */
    private Long eqpId;
    /**
     * 维修单 关联的 eqp name
     */
    private String eqpName;

}
