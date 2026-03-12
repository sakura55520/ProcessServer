package com.cczn.pms.module.repair.controller.admin.orderinbounddetail;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailRespVO;
import com.cczn.pms.module.repair.service.orderinbounddetail.OrderInboundDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 入库配件明细")
@RestController
@RequestMapping("/repair/order-inbound-detail")
@Validated
public class OrderInboundDetailController {

    @Resource
    private OrderInboundDetailService orderInboundDetailService;
//
//    @PostMapping("/create")
//    @Operation(summary = "创建入库配件明细")
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound-detail:create')")
//    public CommonResult<Long> createOrderInboundDetail(@Valid @RequestBody OrderInboundDetailCreateReqVO createReqVO) {
//        return success(orderInboundDetailService.createOrderInboundDetail(createReqVO));
//    }
//
//    @PutMapping("/update")
//    @Operation(summary = "更新入库配件明细")
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound-detail:update')")
//    public CommonResult<Boolean> updateOrderInboundDetail(@Valid @RequestBody OrderInboundDetailUpdateReqVO updateReqVO) {
//        orderInboundDetailService.updateOrderInboundDetail(updateReqVO);
//        return success(true);
//    }
//
//    @DeleteMapping("/delete")
//    @Operation(summary = "删除入库配件明细")
//    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound-detail:delete')")
//    public CommonResult<Boolean> deleteOrderInboundDetail(@RequestParam("id") Long id) {
//        orderInboundDetailService.deleteOrderInboundDetail(id);
//        return success(true);
//    }
//
//    @GetMapping("/{id}")
//    @Operation(summary = "通过仓库ID获得配件库存明细")
//    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound-detail:query')")
//    public CommonResult<OrderInboundDetailRespVO> getOrderInboundDetail(@PathVariable Long id) {
//        OrderInboundDetailDO orderInboundDetail = orderInboundDetailService.getOrderInboundDetail(id);
//        return success(OrderInboundDetailConvert.INSTANCE.convert(orderInboundDetail));
//    }

//    @GetMapping("/list")
//    @Operation(summary = "获得入库配件明细列表")
//    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound-detail:query')")
//    public CommonResult<List<OrderInboundDetailRespVO>> getOrderInboundDetailList(@RequestParam("ids") Collection<Long> ids) {
//        List<OrderInboundDetailDO> list = orderInboundDetailService.getOrderInboundDetailList(ids);
//        return success(OrderInboundDetailConvert.INSTANCE.convertList(list));
//    }

    @GetMapping("/details")
    @Operation(summary = "获得入库明细分页")
    @PreAuthorize("@ss.hasPermission('repair:order-inbound-detail:query')")
    public CommonResult<PageResult<OrderInboundDetailRespVO>> getOrderInboundDetailPage(
            @RequestParam(
                    value = "repairName",
                    required = false
            ) String repairName,
            @RequestParam(
                    value = "pageNo",
                    defaultValue = "1"
            ) int pageNo,
            @RequestParam(
                    value = "pageSize",
                    defaultValue = "20"
            ) int pageSize,
            @RequestParam(
                    value = "repairNumber",
                    required = false
            ) String repairNumber) {

        OrderInboundDetailPageReqVO pageReqVO = new OrderInboundDetailPageReqVO();
        pageReqVO.setRepairName(repairName);
        pageReqVO.setRepairNumber(repairNumber);
        pageReqVO.setPageNo(pageNo);
        pageReqVO.setPageSize(pageSize);

        PageResult<OrderInboundDetailRespVO> pageResult = orderInboundDetailService.getOrderInboundDetailPage(pageReqVO);
        return success(pageResult);
    }

//    @GetMapping("/export-excel")
//    @Operation(summary = "导出入库配件明细 Excel")
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound-detail:export')")
//    @OperateLog(type = EXPORT)
//    public void exportOrderInboundDetailExcel(@Valid OrderInboundDetailExportReqVO exportReqVO,
//              HttpServletResponse response) throws IOException {
//        List<OrderInboundDetailDO> list = orderInboundDetailService.getOrderInboundDetailList(exportReqVO);
//        // 导出 Excel
//        List<OrderInboundDetailExcelVO> datas = OrderInboundDetailConvert.INSTANCE.convertList02(list);
//        ExcelUtils.write(response, "入库配件明细.xls", "数据", OrderInboundDetailExcelVO.class, datas);
//    }

}
