package com.cczn.pms.module.system.dal.dataobject.repair;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * PMS 管理后台 备件库-类别关联表  DO
 *
 */
@Data
@TableName(value = "system_repair_relation_category", autoResultMap = true)
@EqualsAndHashCode
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepairRelationCategoryDO {

  @TableId
  private Long id;

  //system_repair表id
  private Long repairId;

  //类别
  private String category;

}
