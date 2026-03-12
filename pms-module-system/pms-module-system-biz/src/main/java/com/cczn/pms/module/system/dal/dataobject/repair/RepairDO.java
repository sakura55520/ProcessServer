package com.cczn.pms.module.system.dal.dataobject.repair;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.type.JsonLongSetTypeHandler;
import com.cczn.pms.framework.mybatis.core.type.LongListTypeHandler;
import com.cczn.pms.framework.mybatis.core.type.StringListTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Base64;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


/**
 * 管理后台的 备件库  DO
 *
 * PMS
 */

@Data
@TableName(value = "system_repair", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepairDO extends BaseDO {

  @TableId
  private Long id;

  //备件名
  private String repairName;

  //物料编码
  private String repairNumber;

  //备件型号
  private String repairModel;

  //备件等级
  private String repairLevel;

  //0:不是, 1:是 默认值为0
  private Boolean oemPart;

  //生产厂家审批资料
  @TableField(typeHandler = LongListTypeHandler.class)
  private List<Long> approvalDocument;

  //生产厂家
  private String manufacturer;

  //寿命监控
  private String lifeMonitor;

  //寿命监控单位
  private String lifeMonitorUnit;

  //参考单价
  private Integer repairCost;

  //配件单位
  private String repairUnit;

  //设备照片
  @TableField(typeHandler = LongListTypeHandler.class)
  private List<Long> repairPhoto;

  //设备文档
  @TableField(typeHandler = LongListTypeHandler.class)
  private List<Long> repairDocument;


}
