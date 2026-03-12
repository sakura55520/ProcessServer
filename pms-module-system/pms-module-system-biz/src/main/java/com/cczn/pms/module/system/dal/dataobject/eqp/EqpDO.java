package com.cczn.pms.module.system.dal.dataobject.eqp;

import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.type.JsonLongSetTypeHandler;
import com.cczn.pms.framework.mybatis.core.type.LongListTypeHandler;
import com.cczn.pms.framework.mybatis.core.type.StringListTypeHandler;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@TableName(
    value = "system_eqp",
    autoResultMap = true
)
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class EqpDO extends BaseDO {

  /**
   * 设备id
   */
  @TableId(type = IdType.AUTO)
  private Long id;

  /**
   * 设备名
   */
  private String eqpName;

  // 工厂层级节点id
  private Long treeId;

  // 设备编号
  private String eqpNumber;

  // 设备分类;用于首页查询
  private String category;

  // 设备型号
  private String eqpModel;

  // 资产编号
  private String assetNumber;

  // 使用部门
  private String department;

  // 安装地点
  private String installLocation;

  // 生产厂家
  private String manufacturer;

  // 安装日期
  private LocalDateTime manufactureDate;

  // 使用期限
  private Integer expiryPeriod;

  // 使用期限单位/年/月/日
  private String expiryPeriodUnit;

  // 负责人
  private String contactPerson;

  // 联系方式
  private String contactInfo;

  // 设备照片
  @TableField(typeHandler = LongListTypeHandler.class)
  private List<Long> equipmentPhoto;

  // 设备文档
  @TableField(typeHandler = LongListTypeHandler.class)
  private List<Long> documentData;
  /**
   * 备注
   */
  private String remark;
  /**
   * 出厂编号
   */
  private String factoryNumber;
  /**
   * 工序 0：烧结 1：CVD 2：纯化
   */
  private String process;
  /**
   * 设备类型 A、C
   */
  private String eqpType;
  /**
   * 验收状态 0:否 1：是
   */
  private String inspectionStatus;
  /**
   * 设备状态 0:开启 1：待机 2：维修 3：调试
   */
  private String eqpStatus;

  // 计划验收时间
  private LocalDateTime planInspectionTime;

  // 实际验收时间
  private LocalDateTime actualInspectionTime;
}
