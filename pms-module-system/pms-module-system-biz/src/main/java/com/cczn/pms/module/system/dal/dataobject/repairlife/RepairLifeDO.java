package com.cczn.pms.module.system.dal.dataobject.repairlife;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 备件寿命 DO
 *
 * @author 管理员
 */
@TableName("system_repair_life")
@KeySequence("system_repair_life_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepairLifeDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 备件id
     */
    private Long repairId;
    /**
     * 备件名
     */
    private String repairName;
    /**
     * 物料编码
     */
    private String repairNumber;
    /**
     * 关联设备id
     */
    private Long eqpId;
    /**
     * 关联设备名
     */
    private String eqpName;
    /**
     * 寿命
     */
    private Integer life;
    /**
     * 组件
     */
    private String component;


    /**
     * 手动标识 false 系统生成 true 手动录入
     */
    private Boolean manualFlag;

    /**
     * 关键备件
     */
    private String keyRepair;
}
