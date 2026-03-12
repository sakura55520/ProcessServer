package com.cczn.pms.module.system.controller.admin.status.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "管理后台 - 状态模型-互斥配置创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EqpStatusMutexCreateReqVO extends EqpStatusMutexBaseVO {

}
