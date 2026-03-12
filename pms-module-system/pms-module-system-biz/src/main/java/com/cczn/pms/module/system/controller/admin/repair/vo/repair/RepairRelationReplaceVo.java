package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RepairRelationReplaceVo {

  private Long id;

  @Schema(
      description = "替代配件主键ID",
      example = "1001"
  )
  private Long repairId;

  @Schema(
      description = "替代备件",
      example = "1002"
  )
  private Long replaceId;

  @Schema(
      description = "替代备件名",
      example = "A01"
  )
  private String replaceName;


}
