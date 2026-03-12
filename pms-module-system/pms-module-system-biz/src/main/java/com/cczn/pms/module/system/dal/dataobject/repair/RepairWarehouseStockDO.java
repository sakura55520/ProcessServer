package com.cczn.pms.module.system.dal.dataobject.repair;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * PMS 备件管理 备件台账-备件当前的库存表  DO
 *
 */
@Data
@TableName(value = "repair_warehouse_stock", autoResultMap = true)
@EqualsAndHashCode
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepairWarehouseStockDO {

  @TableId
  private Long id;

  //仓库ID system_warehouse表id
  private Long warehouseId;

  //备件ID system_repair表id
  private Long repairId;

  //库存量
  private int stock;

}
