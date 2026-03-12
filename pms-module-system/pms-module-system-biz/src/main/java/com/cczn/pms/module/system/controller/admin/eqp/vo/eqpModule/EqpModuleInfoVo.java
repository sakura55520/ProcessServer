package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 设备最小维度- eqp+module
 */
@Data
public class EqpModuleInfoVo {

  @Schema(
      description = "主键ID",
      example = "1001"
  )
  private Long id;

  @Schema(
      description = "腔教名",
      example = "CHA"
  )
  @TableField(value = "module_name")
  private String moduleName;

  @Schema(
      description = "设备Id",
      example = "1001"
  )
  @TableField(value = "eqp_id")
  private Long eqpId;

  @Schema(
      description = "设备名称",
      example = "1001"
  )
  @TableField(value = "eqp_name")
  private String eqpName;

  @Schema(
      description = "模块类型名称",
      example = "unit、port"
  )
  @TableField(value = "module_type_name")
  private String moduleTypeName;

  @Schema(
      description = "树节点唯一标识码,自动生成; 防止tree节点上ID冲突",
      example = "11aa110010d"
  )
  @TableField(value = "module_number")
  private String moduleNumber;

  /**
   * 树节点是否隐藏 0:否 1:是
   */
  @Schema(
      description = "是否在树节点上展示或隐藏",
      example = "显示:true, 不显示:false "
  )
  @TableField(value = "is_hide")
  private Boolean isHide;

}
