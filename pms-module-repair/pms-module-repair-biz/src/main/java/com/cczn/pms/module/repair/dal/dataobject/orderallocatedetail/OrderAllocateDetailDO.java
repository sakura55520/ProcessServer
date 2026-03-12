package com.cczn.pms.module.repair.dal.dataobject.orderallocatedetail;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 备件调拨详情 DO
 *
 * @author 管理员
 */
@TableName("repair_order_allocate_detail")
@KeySequence("repair_order_allocate_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderAllocateDetailDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 调拨id
     */
    private Long repairOrderAllocateId;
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
     * 调拨数量
     */
    private Integer quantity;

}
