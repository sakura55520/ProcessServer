package com.cczn.pms.module.system.dal.dataobject.eqp;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 报表——设备状态
 *
 * @author 管理员
 */
@TableName("report_eqp_status")
@KeySequence("report_eqp_status_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportEqpStatusDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;


    /**
     * 设备类别
     */
    private String category;

    /**
     * 设备id
     */
    private Long eqpId;

    /**
     * 设备名
     */
    private String eqpName;

    /**
     * 设备所属树id
     */
    private Long treeId;

    /**
     * 状态 生产/维修/保养
     */
    private String status;

    /**
     * 距离上次保养天数
     */
    private Integer lastMaintanence;

    /**
     * 距离上次月度保养天数
     */
    private Integer lastMonth;

    /**
     * 距离上次季度保养天数
     */
    private Integer lastSeason;

    /**
     * 距离上次半年度保养天数
     */
    private Integer lastHalfYear;

    /**
     * 距离上次年度保养天数
     */
    private Integer lastYear;
}
