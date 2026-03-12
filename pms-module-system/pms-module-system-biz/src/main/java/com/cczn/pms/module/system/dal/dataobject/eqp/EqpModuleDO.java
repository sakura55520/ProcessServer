package com.cczn.pms.module.system.dal.dataobject.eqp;

import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@TableName(
    value = "system_eqp_module",
    autoResultMap = true
)
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class EqpModuleDO extends BaseDO {

  @TableId(type = IdType.AUTO)
  private Long id;

  //设备id
  @TableField("eqp_id")
  private Long eqpId;

  //模块名称
  @TableField("module_name")
  private String moduleName;

  //模块类型:main、chamber, port
  @TableField("module_type_name")
  private String moduleTypeName;

  //模块编码唯一标识码
  @TableField("module_number")
  private String moduleNumber;

  //树节点是否隐藏 0:否 1:是 defalut: 0
  @TableField("is_hide")
  private Boolean isHide;

}
