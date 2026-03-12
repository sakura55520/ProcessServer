package com.cczn.pms.module.repair.dal.dataobject.orderinbound;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 备件入库记录 DO
 *
 * @author 管理员
 */
@TableName("repair_order_inbound")
@KeySequence("repair_order_inbound_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderInboundDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 出库单号
     */
    private String inboundNumber;
    /**
     * 类型：入库
     */
    private String repairOrderType;
    /**
     * 入库类型
     */
    private String inboundType;
    /**
     * 仓库库存ID
     */
    private Long warehouseId;
    /**
     * 入库日期
     */
    private LocalDateTime inBoundDate;

}
