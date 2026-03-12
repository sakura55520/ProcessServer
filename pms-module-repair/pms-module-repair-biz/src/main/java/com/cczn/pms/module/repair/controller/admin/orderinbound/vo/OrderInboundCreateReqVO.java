package com.cczn.pms.module.repair.controller.admin.orderinbound.vo;

import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailCreateReqVO;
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
public class OrderInboundCreateReqVO extends OrderInboundBaseVO {

    @Schema(description = "入库配件")
    @NotEmpty(message = "orderInboundDetailList should not be empty")
    private List<OrderInboundDetailCreateReqVO> orderInboundDetailList;

}
