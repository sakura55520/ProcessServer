package com.cczn.pms.module.nc.dal.dataobject.warehousestock;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 配件所在仓库的库存量 DO
 *
 * @author 管理员
 */
@TableName("repair_warehouse_stock")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NcWarehouseStockDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * system_warehouse表id
     */
    private Long warehouseId;
    /**
     * system_repair表id
     */
    private Long repairId;
    /**
     * 库存量
     */
    private Integer stock;

    /**
     * 版本号
     */
    private int version;

    /**
     * 配件名
     */
    private String repairName;

    /**
     * 配件编号
     */
    private String repairNumber;

    /**
     * 定期删除标识 0不删除 1删除  默认不删除
     */
    private Integer deleteFlag;

}
