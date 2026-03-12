package com.cczn.pms.module.system.controller.admin.factory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import lombok.Data;

@Schema(description = "管理后台- 工厂列表 Request tree VO")
@Data
public class FactoryChildrenTreesVO {

  @Schema(
      description = "主键ID",
      example = "1000"
  )
  private Long id;

  @Schema(
      description = "唯一编码",
      example = "a10011"
  )
  private String number;

  @Schema(
      description = "节点名称",
      example = "超材智能"
  )
  private String name;

  @Schema(
      description = "层级名称",
      example = "factory"
  )
  private String levelName;

  @Schema(
      description = "父节点ID",
      example = "99"
  )
  private Long parentId;

  @Schema(
      description = "设备组件ID",
      example = "1001"
  )
  private Long moduleId;

  @Schema(
      description = "设备ID",
      example = "1001"
  )
  private Long eqpId;

  /**
   * 是否隐藏
   */
  private boolean isHide;

  List<FactoryChildrenTreesVO> childrenTrees;

  /**
   * 节点下设备
   */
  List<FactoryChildrenTreesVO> childrenEqpTrees;

}
