package com.cczn.pms.module.repair.controller.admin.orderallocate.vo;

import com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo.OrderAllocateDetailCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo.OrderAllocateDetailRespVO;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailCreateReqVO;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 备件调拨创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderAllocateCreateReqVO extends OrderAllocateBaseVO {
    @Schema(description = "调拨配件")
    @NotEmpty(message = "allocateDetailList should not be empty")
    private List<OrderAllocateDetailCreateReqVO> orderAllocateDetailList;
}
