package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleVo;
import com.cczn.pms.module.system.controller.admin.eqpuser.vo.EqpUserVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import lombok.*;

import javax.validation.constraints.*;

/**
 * 新增 eqp
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode
public class EqpReqVo {

  @Schema(description = "主键ID")
  private Long id;

  @NotBlank(message = "设备名称不能为空")
  @Size(
      max = 20,
      message = "设备名长度不能超过20个字符"
  )
  @Schema(
      description = "设备名称",
      example = "A01"
  )
  private String eqpName;

  @Size(
      max = 64,
      message = "设备名长度不能超过64个字符"
  )
  @NotBlank(message = "设备编号不允许为空")
  private String eqpNumber;

  @Schema(
      description = "类别",
      example = "长晶炉"
  )
  @NotBlank(message = "设备类别不允许为空")
  private String category;

  @NotNull(message = "工厂层级节点不允许为空")
  @Schema(
      description = "工厂层级节点id",
      example = "1024"
  )
  private Long treeId;

  @Schema(
      description = "规格型号",
      example = "PN-v1.10"
  )
  @NotBlank(message = "规格型号不允许为空")
  private String eqpModel;

  @Schema(
      description = "固定资产编号",
      example = "a1ckd1a1c1nlk"
  )
  private String assetNumber;

  @Schema(
      description = "使用生产部门",
      example = "101"
  )
  private String department;

  @Schema(
      description = "安装地点",
      example = "超材智能-A01车间"
  )
  private String installLocation;

  @NotBlank(message = "生产厂家不允许为空")
  @Schema(
      description = "生产厂家",
      example = "超材"
  )
  private String manufacturer;

  @NotNull(message = "出厂日期不允许为空")
  @Schema(description = "出厂日期", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
  private LocalDateTime manufactureDate;

  @Schema(
      description = "使用期限",
      example = "10"
  )
  @NotNull(message = "使用期限不允许为空")
  private Integer expiryPeriod;

  @Schema(
      description = "使用期限单位: 年、月、日、小时",
      example = "年"
  )
  private String expiryPeriodUnit;

  @Schema(
      description = "负责人",
      example = "李三"
  )
  private String contactPerson;

  @Schema(
      description = "联系方式",
      example = "18888888888"
  )
  private String contactInfo;

  @NotNull(message = "设备组件不能为空")
  @Schema(
      description = "设备组件"
  )
  private List<EqpModuleVo> eqpModuleVos;

  @Schema(
      description = "设备图片",
      example = "[\"1.jpg\",\"2.jpg\"]"
  )
  private List<EqpFileInfoVo> equipmentPhotos;

  @Schema(
      description = "设备资料",
      example = "[\"1.doc\",\"2.doc\"]"
  )
  private List<EqpFileInfoVo> documentDatas;


  /**
   * 联系人
   */
  private List<EqpUserVO> persons;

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


  /**
   * 计划验收时间
   */
  @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
  private LocalDateTime planInspectionTime;

  /**
   * 实际验收时间
   */
  @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
  private LocalDateTime actualInspectionTime;


}
