package com.cczn.pms.module.repair.dal.dataobject.orderallocate;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 备件调拨 DO
 *
 * @author 管理员
 */
@TableName("repair_order_allocate")
@KeySequence("repair_order_allocate_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderAllocateDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 调拨单号
     */
    private String allocateNumber;
    /**
     * 类型：调拨
     */
    private String repairOrderType;
    /**
     * 调拨类型
     */
    private String allocateType;
    /**
     * 调拨出库id
     */
    private Long fromWarehouseId;
    /**
     * 调拨入库id
     */
    private Long toWarehouseId;
    /**
     * 调拨日期
     */
    private LocalDateTime allocateDate;

}
