package com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 备件出库明细创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderOutboundDetailCreateReqVO extends OrderOutboundDetailBaseVO {

}
