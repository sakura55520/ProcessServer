package com.cczn.pms.module.repair.dal.dataobject.eqplife;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 设备寿命管理 DO
 *
 * @author 管理员
 */
@TableName("bpm_eqp_life")
@KeySequence("bpm_eqp_life_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EqpLifeDO extends BaseDO {

    /**
     * 寿命管理主键
     */
    @TableId
    private Long id;
    /**
     * 寿命管理 关联的 eqp id repair_id
     */
    private Long eqpRepairId;
    /**
     * 寿命管理 关联的设备名/备件名
     */
    private String eqpRepairName;
    /**
     * 寿命管理 关联的设备/备件编码
     */
    private String eqpRepairNumber;
    /**
     * 设备/备件 规格型号
     */
    private String eqpRepairModel;
    /**
     * 类型(备件/设备)
     */
    private String type;
    /**
     * 寿命预警值（天）
     */
    private Integer lifeAlarm;
    /**
     * 事件通知方式id
     */
    private String messageKey;

}
