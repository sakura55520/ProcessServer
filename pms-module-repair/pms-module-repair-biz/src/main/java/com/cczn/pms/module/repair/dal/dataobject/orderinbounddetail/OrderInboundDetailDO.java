package com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 入库配件明细 DO
 *
 * @author 管理员
 */
@TableName("repair_order_inbound_detail")
@KeySequence("repair_order_inbound_detail_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderInboundDetailDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * repair_order_inbound_detail 表ID
     */
    private Long repairOrderInboundId;
    /**
     * system_repair表ID
     */
    private Long repairId;
    /**
     * 配件编号
     */
    private String repairNumber;
    /**
     * 配件名称
     */
    private String repairName;
    /**
     * 备件型号
     */
    private String repairModel;
    /**
     * 入库数量
     */
    private Integer quantity;

    /**
     * 使用期限
     */
    private Integer expiryDate;

}
