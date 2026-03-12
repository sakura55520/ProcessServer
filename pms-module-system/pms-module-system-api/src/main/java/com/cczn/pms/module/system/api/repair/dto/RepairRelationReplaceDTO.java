package com.cczn.pms.module.system.api.repair.dto;

import lombok.Data;

@Data
public class RepairRelationReplaceDTO {

  private Long id;

  //system_repair表id
  private Long repairId;

  //替代备件，关联system_repair表id
  private Long replaceId;

  //替代备件名
  private String replaceName;

}
