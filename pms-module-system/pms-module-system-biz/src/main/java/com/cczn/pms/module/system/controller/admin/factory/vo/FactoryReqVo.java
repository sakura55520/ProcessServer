package com.cczn.pms.module.system.controller.admin.factory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 工厂模型，工厂树型目录节点
 */
@Data
public class FactoryReqVo {

  @NotBlank(message = "节点名称不能为空")
  @Schema(
      description = "节点名称",
      example = "超材智能"
  )
  private String nodeName;

  @NotBlank(message = "层级名称不能为空")
  @Schema(
      description = "层级名称",
      example = "factory"
  )
  private String levelName;

  @Schema(
      description = "父节点",
      example = "1"
  )
  private Long parentId;

  @Schema(
      description = "描述",
      example = "1"
  )
  private String remark;

}
