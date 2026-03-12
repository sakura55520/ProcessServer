package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "系统配置 - 配件建模-分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class RepairPageReqVo extends PageParam {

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

  @Schema(
          description = "备件型号",
          example = "v1001"
  )

  private String repairModel;
}
