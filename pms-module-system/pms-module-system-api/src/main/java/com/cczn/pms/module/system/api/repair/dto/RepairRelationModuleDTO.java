package com.cczn.pms.module.system.api.repair.dto;

import lombok.Data;

@Data
public class RepairRelationModuleDTO {

  private Long id;

  //备件ID
  private Long repairId;

  //设备ID
  private Long eqpId;

  //腔室ID
  private Long moduleId;
}
