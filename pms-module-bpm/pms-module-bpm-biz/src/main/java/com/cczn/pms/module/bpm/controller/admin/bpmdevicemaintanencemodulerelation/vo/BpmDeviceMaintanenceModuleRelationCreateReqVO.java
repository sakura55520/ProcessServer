package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "管理后台 - 保养单和设备（腔室）关联创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceMaintanenceModuleRelationCreateReqVO extends BpmDeviceMaintanenceModuleRelationBaseVO {

}
