package com.cczn.pms.module.repair.dal.dataobject.monitorstock;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 仓库配件监控规则 DO
 *
 * @author 管理员
 */
@TableName("repair_monitor_stock")
@KeySequence("repair_monitor_stock_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MonitorStockDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * warehouse_repair 仓库配件库存关联表ID
     */
    private Long repairWarehouseStockId;
    /**
     * 数量
     */
    private Integer stockUpperLimit;

}
