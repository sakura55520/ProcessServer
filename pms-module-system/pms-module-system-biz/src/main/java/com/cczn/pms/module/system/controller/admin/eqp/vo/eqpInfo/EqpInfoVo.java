package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleInfoVo;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import com.cczn.pms.module.system.controller.admin.eqpuser.vo.EqpUserVO;
import lombok.Data;

/**
 * eqp 设备包含所有 module
 * */
@Data
public class EqpInfoVo {

  /**
   * 设备id
   */
  private Long id;

  /**
   * 设备名
   */
  @TableField(value = "eqp_name")
  private String eqpName;

  // 工厂层级节点id
  @TableField(value = "tree_id")
  private Long treeId;

  // 设备编号
  @TableField(value = "eqp_number")
  private String eqpNumber;

  // 设备分类;用于首页查询
  @TableField(value = "category")
  private String category;

  // 设备型号
  @TableField(value = "eqp_model")
  private String eqpModel;

  // 资产编号
  @TableField(value = "asset_number")
  private String assetNumber;

  // 关联部门id
  @TableField(value = "department")
  private String department;

  // 安装地点
  @TableField(value = "install_location")
  private String installLocation;

  // 生产厂家
  @TableField(value = "manufacturer")
  private String manufacturer;

  // 安装日期
  @TableField(value = "manufacture_date")
  private LocalDateTime manufactureDate;

  // 使用期限
  @TableField(value = "expiry_period")
  private Integer expiryPeriod;

  // 使用期限单位/年/月/日
  @TableField(value = "expiry_period_unit")
  private String expiryPeriodUnit;

  // 负责人
  @TableField(value = "contact_person")
  private String contactPerson;

  // 联系方式
  @TableField(value = "contact_info")
  private String contactInfo;

  // 设备照片
  @TableField(value = "equipment_photo")
  private List<EqpFileInfoVo> equipmentPhotos;

  // 设备文档
  @TableField(value = "document_data")
  private List<EqpFileInfoVo> documentDatas;

  //关联moduleId
  @TableField(exist = false)
  private List<EqpModuleInfoVo> eqpModuleInfoVos;
  /**
   * 联系人
   */
  private List<EqpUserVO> persons;

}
