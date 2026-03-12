package com.cczn.pms.module.system.dal.dataobject.repair;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * PMS 管理后台 备件库-备件关联替代配件  DO
 *
 */
@Data
@TableName(value = "system_repair_relation_replace", autoResultMap = true)
@EqualsAndHashCode
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepairRelationReplaceDO {

  @TableId
  private Long id;

  //system_repair表id
  private Long repairId;

  //替代备件，关联system_repair表id
  private Long replaceId;

  //替代备件名
  private String replaceName;

}
