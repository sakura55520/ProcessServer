package com.cczn.pms.module.system.dal.dataobject.repair;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * PMS 管理后台 备件库-关联设备表 DO
 *
 */
@Data
@TableName(value = "system_repair_relation_module", autoResultMap = true)
@EqualsAndHashCode
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepairRelationModuleDO {

  @TableId
  private Long id;

  //备件ID
  private Long repairId;

  //设备ID
  private Long eqpId;

  //腔室ID
  private Long moduleId;

}
