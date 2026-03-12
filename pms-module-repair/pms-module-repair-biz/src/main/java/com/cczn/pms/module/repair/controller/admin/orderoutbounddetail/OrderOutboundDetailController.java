package com.cczn.pms.module.repair.controller.admin.orderoutbounddetail;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailRespVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OutRepairNumberVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OutRepairVO;
import com.cczn.pms.module.repair.service.orderoutbounddetail.OrderOutboundDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 备件出库明细")
@RestController
@RequestMapping("/repair/order-outbound-detail")
@Validated
public class OrderOutboundDetailController {

    @Resource
    private OrderOutboundDetailService orderOutboundDetailService;

    @GetMapping("/details")
    @Operation(summary = "获得入库明细分页")
    @PreAuthorize("@ss.hasPermission('repair:order-outbound-detail:query')")
    public CommonResult<PageResult<OrderOutboundDetailRespVO>> getOrderInboundDetailPage(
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

        OrderOutboundDetailPageReqVO pageReqVO = new OrderOutboundDetailPageReqVO();
        pageReqVO.setRepairName(repairName);
        pageReqVO.setRepairNumber(repairNumber);
        pageReqVO.setPageNo(pageNo);
        pageReqVO.setPageSize(pageSize);

        PageResult<OrderOutboundDetailRespVO> pageResult = orderOutboundDetailService.getOrderOutboundDetailPage(pageReqVO);
        return success(pageResult);
    }

  @GetMapping("/taskOrderNumber/details")
  @Operation(summary = "获得出库明细分页")
  @PreAuthorize("@ss.hasPermission('repair:order-outbound-detail:query')")
  public CommonResult<PageResult<OrderOutboundDetailRespVO>> getOrderOutboundDetailPage(
      @RequestParam(value = "taskOrderNumber", required = false) String taskOrderNumber,
      @RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
      @RequestParam(value = "pageSize", defaultValue = "20") int pageSize) {

    OrderOutboundDetailPageReqVO pageReqVO = new OrderOutboundDetailPageReqVO();
    pageReqVO.setTaskOrderNumber(taskOrderNumber);
    pageReqVO.setPageNo(pageNo);
    pageReqVO.setPageSize(pageSize);

    if (pageReqVO.getTaskOrderNumber() == null){
        return success(new PageResult());
      }

    PageResult<OrderOutboundDetailRespVO> pageResult = orderOutboundDetailService.getOrderOutboundDetailPage(pageReqVO);
    return success(pageResult);
  }

    @GetMapping("/get-info-byoutid")
    @Operation(summary = "出库单号集合查出库物料数据集合")
    public CommonResult<List<OutRepairVO>> getInfoByOutId(@RequestParam String outIds) {
        return success(orderOutboundDetailService.getInfoByOutId(outIds));
    }

//    @GetMapping("/get-outid-byprocessid")
//    @Operation(summary = "根据工单号查出库单号")
//    public CommonResult<List<String>> getOutIdByProcessInstanceId(@RequestParam String processInstanceId) {
//        return success(orderOutboundDetailService.getOutIdByProcessInstanceId(processInstanceId));
//    }

//    @PostMapping("/create")
//    @Operation(summary = "创建备件出库明细")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound-detail:create')")
//    public CommonResult<Long> createOrderOutboundDetail(@Valid @RequestBody OrderOutboundDetailCreateReqVO createReqVO) {
//        return success(orderOutboundDetailService.createOrderOutboundDetail(createReqVO));
//    }
//
//    @PutMapping("/update")
//    @Operation(summary = "更新备件出库明细")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound-detail:update')")
//    public CommonResult<Boolean> updateOrderOutboundDetail(@Valid @RequestBody OrderOutboundDetailUpdateReqVO updateReqVO) {
//        orderOutboundDetailService.updateOrderOutboundDetail(updateReqVO);
//        return success(true);
//    }
//
//    @DeleteMapping("/delete")
//    @Operation(summary = "删除备件出库明细")
//    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound-detail:delete')")
//    public CommonResult<Boolean> deleteOrderOutboundDetail(@RequestParam("id") Long id) {
//        orderOutboundDetailService.deleteOrderOutboundDetail(id);
//        return success(true);
//    }
//
//    @GetMapping("/get")
//    @Operation(summary = "获得备件出库明细")
//    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound-detail:query')")
//    public CommonResult<OrderOutboundDetailRespVO> getOrderOutboundDetail(@RequestParam("id") Long id) {
//        OrderOutboundDetailDO orderOutboundDetail = orderOutboundDetailService.getOrderOutboundDetail(id);
//        return success(OrderOutboundDetailConvert.INSTANCE.convert(orderOutboundDetail));
//    }
//
//    @GetMapping("/list")
//    @Operation(summary = "获得备件出库明细列表")
//    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound-detail:query')")
//    public CommonResult<List<OrderOutboundDetailRespVO>> getOrderOutboundDetailList(@RequestParam("ids") Collection<Long> ids) {
//        List<OrderOutboundDetailDO> list = orderOutboundDetailService.getOrderOutboundDetailList(ids);
//        return success(OrderOutboundDetailConvert.INSTANCE.convertList(list));
//    }
//
//    @GetMapping("/page")
//    @Operation(summary = "获得备件出库明细分页")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound-detail:query')")
//    public CommonResult<PageResult<OrderOutboundDetailRespVO>> getOrderOutboundDetailPage(@Valid OrderOutboundDetailPageReqVO pageVO) {
//        PageResult<OrderOutboundDetailDO> pageResult = orderOutboundDetailService.getOrderOutboundDetailPage(pageVO);
//        return success(OrderOutboundDetailConvert.INSTANCE.convertPage(pageResult));
//    }
//
//    @GetMapping("/export-excel")
//    @Operation(summary = "导出备件出库明细 Excel")
//    @PreAuthorize("@ss.hasPermission('repair:order-outbound-detail:export')")
//    @OperateLog(type = EXPORT)
//    public void exportOrderOutboundDetailExcel(@Valid OrderOutboundDetailExportReqVO exportReqVO,
//              HttpServletResponse response) throws IOException {
//        List<OrderOutboundDetailDO> list = orderOutboundDetailService.getOrderOutboundDetailList(exportReqVO);
//        // 导出 Excel
//        List<OrderOutboundDetailExcelVO> datas = OrderOutboundDetailConvert.INSTANCE.convertList02(list);
//        ExcelUtils.write(response, "备件出库明细.xls", "数据", OrderOutboundDetailExcelVO.class, datas);
//    }

}
