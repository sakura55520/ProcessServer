package com.cczn.pms.module.system.dal.dataobject.factory;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@TableName("system_factory_tree")
@EqualsAndHashCode(callSuper = true)
public class FactoryDO extends BaseDO {

  /**
   * 菜单编号 - 根节点
   */
  public static final Long ID_ROOT = 0L;

  @TableId
  private Long id;

  //节点名称
  private String nodeName;

  //层级名称
  private String levelName;

  //上一层级id
  private Long parentId;

  //描述
  private String remark;


}
