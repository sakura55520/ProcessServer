package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "系统配置 - 配件建模-分页 Request VO")
@Data
public class RepairReqVo{

  @Schema(
      description = "配件主键ID")
  private Long id;

  @Schema(
      description = "配件名称，模糊匹配",
      example = "超材"
  )
  private String repairName;
  @Schema(
      description = "配件编码，模糊匹配",
      example = "v1001"
  )

  private String repairNumber;

}
