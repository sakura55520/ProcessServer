package com.cczn.pms.module.system.api.warehouse.DTO;

import lombok.Data;

@Data
public class WarehouseDTO {

  private Long id;

  //节点名称不能为空
  private String nodeName;

  //层级名称不能为空
  private String levelName;

  //父节点
  private Long parentId;

  //描述
  private String remark;

  // 出库入库调拨标识
  private Integer inOutFlittingFlag;

}
