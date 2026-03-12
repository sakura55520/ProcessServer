package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleInfoVo;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RepairVo {

  @Schema(
      description = "备件名",
      example = "abc"
  )
  @NotBlank(message = "备件名称不能为空")
  private String repairName;

  @Schema(
      description = "物料编码",
      example = "1001"
  )
  @NotBlank(message = "物料编码不能为空")
  private String repairNumber;

  @Schema(
      description = "备件类型, 区别长晶炉、合成炉、抛光机等",
      example = "长晶炉"
  )
  @NotNull(message = "备件类型不能为空")
  private List<RepairRelationCategoryVo> categoryVos;

  @Schema(
      description = "备件型号",
      example = "长晶炉"
  )
  @NotBlank(message = "规则型号不能为空")
  private String repairModel;

  @Schema(
      description = "备件等级",
      example = "一级备件"
  )
  private String repairLevel;

  @Schema(
      description = "是否原厂配件 是:true 否:false",
      example = "true"
  )
  private boolean oemPart;

  @Schema(
      description = "isOemPart为 false 需上传; 生产厂家审批资料;备件是否为原厂备件，针对非原厂备件需要提供备件审批文件",
      example = "[\"1.doc\",\"2.doc\"]"
  )
  private List<RepairFileInfoVo> approvalDocuments;

  @Schema(
      description = "生产厂家",
      example = "超材智能"
  )
  @NotBlank(message = "生产厂家不能为空")
  private String manufacturer;

  @Schema(
      description = "替代备件",
      example = "[{\"id\":1,\"repairId\":1,\"category\":\"单晶炉\"}]\n"
  )
  private List<RepairRelationReplaceVo> replacePartInfos;

  @Schema(
      description = "寿命监控",
      example = "1"
  )
  @NotNull(message = "监控寿命不能为空")
  private int lifeMonitor;

  @Schema(
      description = "寿命监控单位 年，月，日，时，分，秒等等",
      example = "年"
  )
  @NotBlank(message = "备件监控寿命单位不能为空")
  private String lifeMonitorUnit;

  @Schema(
      description = "配件单位",
      example = "个"
  )
  @NotBlank(message = "配件单位不能为空")
  private String repairUnit;

  @Schema(
      description = "单价/元",
      example = "100"
  )
  private String repairCost;

  @Schema(
      description = "关联设备",
      example = "[\"1.pic\",\"2.pic\"]"
  )
  @NotEmpty(message = "关联设备不能为空")
  private List<RepairRelationModuleVo> eqpModules;

  @Schema(
      description = "设备图片",
      example = "[\"1.pic\",\"2.pic\"]"
  )
  private List<RepairFileInfoVo> repairPhotos;

  @Schema(
      description = "设备文档",
      example = "[\"1.pic\",\"2.pic\"]"
  )
  private List<RepairFileInfoVo> repairDocuments;

}
