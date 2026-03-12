package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule;

import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * 工厂设备模块
 */
@Data
public class EqpModuleVo {

  @Schema(
      description = "主键ID",
      example = "1001"
  )
  private Long id;

  @NotNull(message = "设备id不能为空")
  @Schema(
      description = "设备名",
      example = "1"
  )
  private Long eqpId;

  @NotBlank(message = "组件名称不能为空")
  @Schema(
      description = "组件名",
      example = "CHA"
  )
  private String moduleName;

  @NotBlank(message = "组件类型不能为空")
  @Schema(
      description = "组件类型 main，port, unit",
      example = "main"
  )
  private String moduleTypeName;

  @Schema(
      description = "树节点唯一标识码,自动生成; 防止tree节点上ID冲突",
      example = "11aa110010d"
  )
  private String moduleNumber;

  /**
   * 树节点是否隐藏 0:否 1:是
   */
  @Schema(
      description = "是否在树节点上展示或隐藏",
      example = "显示:true, 不显示:false "
  )
  private Boolean isHide;

  /**
   * 树节点是否隐藏 0:否 1:是
   */
  @Schema(
          description = "关键备件集合"
  )
  private List<ModuleRepairVo> repairVos;
}
