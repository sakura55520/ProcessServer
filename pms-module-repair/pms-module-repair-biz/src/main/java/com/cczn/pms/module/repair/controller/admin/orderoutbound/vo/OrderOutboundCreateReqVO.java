package com.cczn.pms.module.repair.controller.admin.orderoutbound.vo;

import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailCreateReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;
import javax.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - 备件入库记录创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderOutboundCreateReqVO extends OrderOutboundBaseVO {

    @Schema(description = "出库配件")
    @NotEmpty(message = "orderOutboundDetailList should not be empty")
    private List<OrderOutboundDetailCreateReqVO> orderOutboundDetailList;


}
