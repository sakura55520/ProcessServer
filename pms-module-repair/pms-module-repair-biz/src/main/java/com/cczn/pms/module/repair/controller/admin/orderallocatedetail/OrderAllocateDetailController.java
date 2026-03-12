package com.cczn.pms.module.repair.controller.admin.orderallocatedetail;

import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailRespVO;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.pojo.CommonResult;
import static com.cczn.pms.framework.common.pojo.CommonResult.success;

import com.cczn.pms.framework.excel.core.util.ExcelUtils;

import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderallocatedetail.OrderAllocateDetailDO;
import com.cczn.pms.module.repair.convert.orderallocatedetail.OrderAllocateDetailConvert;
import com.cczn.pms.module.repair.service.orderallocatedetail.OrderAllocateDetailService;

@Tag(name = "管理后台 - 备件调拨详情")
@RestController
@RequestMapping("/repair/order-allocate-detail")
@Validated
public class OrderAllocateDetailController {

    @Resource
    private OrderAllocateDetailService orderAllocateDetailService;

//    @PostMapping("/create")
//    @Operation(summary = "创建备件调拨详情")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate-detail:create')")
//    public CommonResult<Long> createOrderAllocateDetail(@Valid @RequestBody OrderAllocateDetailCreateReqVO createReqVO) {
//        return success(orderAllocateDetailService.createOrderAllocateDetail(createReqVO));
//    }
//
//    @PutMapping("/update")
//    @Operation(summary = "更新备件调拨详情")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate-detail:update')")
//    public CommonResult<Boolean> updateOrderAllocateDetail(@Valid @RequestBody OrderAllocateDetailUpdateReqVO updateReqVO) {
//        orderAllocateDetailService.updateOrderAllocateDetail(updateReqVO);
//        return success(true);
//    }
//
//    @DeleteMapping("/delete")
//    @Operation(summary = "删除备件调拨详情")
//    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate-detail:delete')")
//    public CommonResult<Boolean> deleteOrderAllocateDetail(@RequestParam("id") Long id) {
//        orderAllocateDetailService.deleteOrderAllocateDetail(id);
//        return success(true);
//    }
//
//    @GetMapping("/get")
//    @Operation(summary = "获得备件调拨详情")
//    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate-detail:query')")
//    public CommonResult<OrderAllocateDetailRespVO> getOrderAllocateDetail(@RequestParam("id") Long id) {
//        OrderAllocateDetailDO orderAllocateDetail = orderAllocateDetailService.getOrderAllocateDetail(id);
//        return success(OrderAllocateDetailConvert.INSTANCE.convert(orderAllocateDetail));
//    }
//
//    @GetMapping("/list")
//    @Operation(summary = "获得备件调拨详情列表")
//    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate-detail:query')")
//    public CommonResult<List<OrderAllocateDetailRespVO>> getOrderAllocateDetailList(@RequestParam("ids") Collection<Long> ids) {
//        List<OrderAllocateDetailDO> list = orderAllocateDetailService.getOrderAllocateDetailList(ids);
//        return success(OrderAllocateDetailConvert.INSTANCE.convertList(list));
//    }

//    @GetMapping("/page")
//    @Operation(summary = "获得备件调拨详情分页")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate-detail:query')")
//    public CommonResult<PageResult<OrderAllocateDetailRespVO>> getOrderAllocateDetailPage(@Valid OrderAllocateDetailPageReqVO pageVO) {
//        PageResult<OrderAllocateDetailDO> pageResult = orderAllocateDetailService.getOrderAllocateDetailPage(pageVO);
//        return success(OrderAllocateDetailConvert.INSTANCE.convertPage(pageResult));
//    }

//    @GetMapping("/export-excel")
//    @Operation(summary = "导出备件调拨详情 Excel")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate-detail:export')")
//    @OperateLog(type = EXPORT)
//    public void exportOrderAllocateDetailExcel(@Valid OrderAllocateDetailExportReqVO exportReqVO,
//              HttpServletResponse response) throws IOException {
//        List<OrderAllocateDetailDO> list = orderAllocateDetailService.getOrderAllocateDetailList(exportReqVO);
//        // 导出 Excel
//        List<OrderAllocateDetailExcelVO> datas = OrderAllocateDetailConvert.INSTANCE.convertList02(list);
//        ExcelUtils.write(response, "备件调拨详情.xls", "数据", OrderAllocateDetailExcelVO.class, datas);
//    }

    @GetMapping("/details")
    @Operation(summary = "获得调拨明细分页")
    @PreAuthorize("@ss.hasPermission('repair:order-allocate-detail:query')")
    public CommonResult<PageResult<OrderAllocateDetailRespVO>> getOrderAllocateDetailPage(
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

        OrderAllocateDetailPageReqVO pageReqVO = new OrderAllocateDetailPageReqVO();
        pageReqVO.setRepairName(repairName);
        pageReqVO.setRepairNumber(repairNumber);
        pageReqVO.setPageNo(pageNo);
        pageReqVO.setPageSize(pageSize);

        PageResult<OrderAllocateDetailRespVO> pageResult = orderAllocateDetailService.getOrderAllocateDetailPage(pageReqVO);
        return success(pageResult);
    }
}
