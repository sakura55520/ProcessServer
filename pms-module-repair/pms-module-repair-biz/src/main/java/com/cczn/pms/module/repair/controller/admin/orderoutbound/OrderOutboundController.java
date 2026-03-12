package com.cczn.pms.module.repair.controller.admin.orderoutbound;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundCreateReqVO;
import com.cczn.pms.module.repair.service.orderoutbound.OrderOutboundService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 备件入库记录")
@RestController
@RequestMapping("/repair/order-outbound")
@Validated
public class OrderOutboundController {

    @Resource
    private OrderOutboundService orderOutboundService;

    @PostMapping("")
    @Operation(summary = "创建备件出库记录")
    @PreAuthorize("@ss.hasPermission('repair:order-outbound:create')")
    public CommonResult<String> createOrderOutbound(@Valid @RequestBody OrderOutboundCreateReqVO createReqVO) {
        createReqVO.setRepairOrderType("出库");
        return success(orderOutboundService.createOrderOutbound(createReqVO));
    }

    @GetMapping("/close/{outBoundDetailId}")
    @Operation(summary = "关闭备件出库记录")
    @Parameter(
            name = "outBoundDetailId",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('repair:order-outbound:close')")
    public CommonResult<Boolean> deleteOrderOutbound(@PathVariable Long outBoundDetailId) {
        orderOutboundService.closeOrderOutbound(outBoundDetailId);
        return success(true);
    }
//
//    @GetMapping("/get")
//    @Operation(summary = "获得备件入库记录")
//    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound:query')")
//    public CommonResult<OrderOutboundRespVO> getOrderOutbound(@RequestParam("id") Long id) {
//        OrderOutboundDO orderOutbound = orderOutboundService.getOrderOutbound(id);
//        return success(OrderOutboundConvert.INSTANCE.convert(orderOutbound));
//    }
//
//    @GetMapping("/list")
//    @Operation(summary = "获得备件入库记录列表")
//    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound:query')")
//    public CommonResult<List<OrderOutboundRespVO>> getOrderOutboundList(@RequestParam("ids") Collection<Long> ids) {
//        List<OrderOutboundDO> list = orderOutboundService.getOrderOutboundList(ids);
//        return success(OrderOutboundConvert.INSTANCE.convertList(list));
//    }
//
//    @GetMapping("/page")
//    @Operation(summary = "获得备件入库记录分页")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound:query')")
//    public CommonResult<PageResult<OrderOutboundRespVO>> getOrderOutboundPage(@Valid OrderOutboundPageReqVO pageVO) {
//        PageResult<OrderOutboundDO> pageResult = orderOutboundService.getOrderOutboundPage(pageVO);
//        return success(OrderOutboundConvert.INSTANCE.convertPage(pageResult));
//    }

//    @GetMapping("/export-excel")
//    @Operation(summary = "导出备件入库记录 Excel")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound:export')")
//    @OperateLog(type = EXPORT)
//    public void exportOrderOutboundExcel(@Valid OrderOutboundExportReqVO exportReqVO,
//              HttpServletResponse response) throws IOException {
//        List<OrderOutboundDO> list = orderOutboundService.getOrderOutboundList(exportReqVO);
//        // 导出 Excel
//        List<OrderOutboundExcelVO> datas = OrderOutboundConvert.INSTANCE.convertList02(list);
//        ExcelUtils.write(response, "备件入库记录.xls", "数据", OrderOutboundExcelVO.class, datas);
//    }

}
