package com.cczn.pms.module.repair.dal.dataobject.orderoutbounddetail;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 备件出库明细 DO
 *
 * @author 管理员
 */
@TableName("repair_order_outbound_detail")
@KeySequence("repair_order_outbound_detail_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderOutboundDetailDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 关联出库ID
     */
    private Long repairOrderOutboundId;
    /**
     * system_repair表ID
     */
    private Long repairId;
    /**
     * 配件名称
     */
    private String repairName;
    /**
     * 工单编号
     */
    private String repairNumber;
    /**
     * 备件模型
     */
    private String repairModel;
    /**
     * 入库数量
     */
    private Integer quantity;
    /**
     * 设备ID
     */
    private Long eqpId;
    /**
     * 关联过程工单号
     */
    private String taskOrderNumber;
    /**
     * 申请出库原因
     */
    private String reason;
    /**
     * 领用人
     */
    private String owner;

}
