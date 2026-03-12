package com.cczn.pms.module.system.api.repair.dto;

import lombok.Data;

@Data
public class RepairRelationCategoryDTO {

  private Long id;

  //关联备件库主键ID
  private Long repairId;

  //类别名称
  private String category;

}
