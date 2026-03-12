package com.cczn.pms.module.repair.controller.admin.orderitem;

import com.cczn.pms.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemRespVO;
import com.cczn.pms.module.repair.service.orderitem.OrderItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static com.cczn.pms.framework.common.pojo.CommonResult.error;
import static com.cczn.pms.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 出入库明细记录")
@RestController
@RequestMapping("/repair/order-item")
@Validated
public class OrderItemController {

    @Resource
    private OrderItemService orderItemService;

    @GetMapping("/warehouse/{warehouseId}/repair/{repairId}")
    @Operation(summary = "获得出入库明细记录")
    @PreAuthorize("@ss.hasPermission('repair:order-item:query')")
    public CommonResult<PageResult<OrderItemRespVO>> getOrderItem(
            @PathVariable Long warehouseId,
            @PathVariable (required = false) Long repairId,
            @RequestParam(
                    value = "pageNo",
                    defaultValue = "1"
            ) int pageNo,
            @RequestParam(
                    value = "pageSize",
                    defaultValue = "20"
            ) int pageSize) {

        if(warehouseId == null){
            return error(GlobalErrorCodeConstants.BAD_REQUEST);
        }

        OrderItemPageReqVO orderItemPageReqVO = new OrderItemPageReqVO();
        orderItemPageReqVO.setWarehouseId(warehouseId);
        orderItemPageReqVO.setRepairId(repairId);
        orderItemPageReqVO.setPageNo(pageNo);
        orderItemPageReqVO.setPageSize(pageSize);

        return success(orderItemService.getOrderItemPage(orderItemPageReqVO));
    }

}
