package com.cczn.pms.module.repair.dal.dataobject.orderitem;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 出入库明细记录 DO
 *
 * @author 管理员
 */
@TableName("repair_order_item")
@KeySequence("repair_order_item_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 出入库单号
     */
    private String number;
    /**
     * 备件名称
     */
    private String repairName;

    /**
     * 备件Id
     */
    @TableField(value = "repair_id")
    private Long repairId;

    /**
     * 数量
     */
    private Integer quantity;
    /**
     * 类型：出库，入库
     */
    private String repairOrderType;
    /**
     * 出入库方式
     */
    private String type;
    /**
     * 仓库名
     */
    private String warehouse;

    /**
     * 仓库ID
     */
    @TableField(value = "warehouse_id")
    private Long warehouseId;

    /**
     * 出入库日期
     */
    private LocalDateTime date;
    /**
     * 关联过程工单号
     */
    private String taskOrderNumber;

}
