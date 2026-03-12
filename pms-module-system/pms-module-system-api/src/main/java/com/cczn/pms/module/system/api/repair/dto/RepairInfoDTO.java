package com.cczn.pms.module.system.api.repair.dto;

import java.util.List;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import lombok.Data;

/**
 * 配件信息
 *
 * PMS
 */
@Data
public class RepairInfoDTO {

  //备件名
  private String repairName;

  //物料编码
  private String repairNumber;

  //备件类型不能为空
  private List<RepairRelationCategoryDTO> categoryVos;

  //备件型号
  private String repairModel;

  //是否原厂配件 是:true 否:false
  private boolean isOemPart;

  //isOemPart为 false 需上传; 生产厂家审批资料;备件是否为原厂备件，针对非原厂备件需要提供备件审批文件",
  private List<RepairFileInfoDTO> approvalDocuments;

  //生产厂家
  private String manufacturer;

  //替代备件
  private List<RepairRelationReplaceDTO> replacePartInfo;

  //寿命监控
  private int lifeMonitor;

  //寿命监控单位
  private String lifeMonitorUnit;

  //配件单位
  private String repairUnit;

  //单价/元
  private String repairCost;

  //关联设备
  private List<RepairRelationModuleDTO> eqpModules;

  //设备图片
  private List<RepairFileInfoDTO> repairPhotos;

  //设备文档
  private List<RepairFileInfoDTO> repairDocuments;

}
