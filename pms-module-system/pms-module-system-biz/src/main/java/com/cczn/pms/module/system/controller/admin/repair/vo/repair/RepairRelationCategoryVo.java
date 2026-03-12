package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RepairRelationCategoryVo {

  private Long id;

  @Schema(
      description = "关联备件库主键ID",
      example = "1"
  )
  private Long repairId;

  @Schema(
      description = "类别名称",
      example = "8寸单晶炉"
  )
  private String category;

}
