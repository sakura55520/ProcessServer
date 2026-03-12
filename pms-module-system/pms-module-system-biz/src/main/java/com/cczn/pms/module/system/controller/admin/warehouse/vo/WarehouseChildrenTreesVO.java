package com.cczn.pms.module.system.controller.admin.warehouse.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import lombok.Data;

@Schema(description = "备件库 Request tree VO")
@Data
public class WarehouseChildrenTreesVO {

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

  /**
   * 出库入库调拨标识
   */
  private Integer inOutFlittingFlag;

  /**
   * 子节点
   */
  private List<WarehouseChildrenTreesVO> childrenTrees;

  /**
   * 树下备件列表
   */
  private List<RepairVO> repairList;

  public static class RepairVO{
    private Long repairId;
    private String repairName;
    private String repairNumber;

    public Long getRepairId() {
      return repairId;
    }

    public void setRepairId(Long repairId) {
      this.repairId = repairId;
    }

    public String getRepairName() {
      return repairName;
    }

    public void setRepairName(String repairName) {
      this.repairName = repairName;
    }

    public String getRepairNumber() {
      return repairNumber;
    }

    public void setRepairNumber(String repairNumber) {
      this.repairNumber = repairNumber;
    }
  }


}
