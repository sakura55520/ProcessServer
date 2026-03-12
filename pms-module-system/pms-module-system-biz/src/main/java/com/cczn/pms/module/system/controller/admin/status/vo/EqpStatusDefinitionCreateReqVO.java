package com.cczn.pms.module.system.controller.admin.status.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "管理后台 - 设备状态模型状态定义创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EqpStatusDefinitionCreateReqVO extends EqpStatusDefinitionBaseVO {

}
