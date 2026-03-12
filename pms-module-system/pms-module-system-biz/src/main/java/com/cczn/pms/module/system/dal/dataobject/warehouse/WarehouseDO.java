package com.cczn.pms.module.system.dal.dataobject.warehouse;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@TableName(
    value = "system_warehouse_tree",
    autoResultMap = true
)
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class WarehouseDO extends BaseDO {

  @TableId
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
