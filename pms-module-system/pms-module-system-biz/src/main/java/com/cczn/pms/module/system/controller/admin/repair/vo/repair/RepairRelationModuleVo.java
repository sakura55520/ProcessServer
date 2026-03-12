package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RepairRelationModuleVo {

  private Long id;

  @Schema(
      description = "关联备件库主键ID",
      example = "1"
  )
  private Long repairId;

  @Schema(
      description = "设备Id 关联 system_eqp 表",
      example = "1"
  )
  private Long eqpId;

  @Schema(
      description = "组件Id 关联 system_eqp_module 表",
      example = "1"
  )
  private Long moduleId;


}
