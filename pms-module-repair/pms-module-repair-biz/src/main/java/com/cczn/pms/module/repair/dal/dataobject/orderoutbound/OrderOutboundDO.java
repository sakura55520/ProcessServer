package com.cczn.pms.module.repair.dal.dataobject.orderoutbound;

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
@TableName("repair_order_outbound")
@KeySequence("repair_order_outbound_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderOutboundDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 出库单号
     */
    private String outboundNumber;
    /**
     * 类型：出库
     */
    private String repairOrderType;
    /**
     * 出库类型
     */
    private String outboundType;
    /**
     * 仓库ID
     */
    private Long warehouseId;
    /**
     * 出库日期
     */
    private LocalDateTime outboundDate;

}
