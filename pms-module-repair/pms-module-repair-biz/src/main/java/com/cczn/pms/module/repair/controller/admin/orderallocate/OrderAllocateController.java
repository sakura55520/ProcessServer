package com.cczn.pms.module.repair.controller.admin.orderallocate;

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

import com.cczn.pms.module.repair.controller.admin.orderallocate.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderallocate.OrderAllocateDO;
import com.cczn.pms.module.repair.convert.orderallocate.OrderAllocateConvert;
import com.cczn.pms.module.repair.service.orderallocate.OrderAllocateService;

@Tag(name = "管理后台 - 备件调拨")
@RestController
@RequestMapping("/repair/order-allocate")
@Validated
public class OrderAllocateController {

    @Resource
    private OrderAllocateService orderAllocateService;

    @PostMapping("/create")
    @Operation(summary = "创建备件调拨")
    @PreAuthorize("@ss.hasPermission('repair:order-allocate:create')")
    public CommonResult<Long> createOrderAllocate(@Valid @RequestBody OrderAllocateCreateReqVO createReqVO) {
        createReqVO.setRepairOrderType("调拨");
        return success(orderAllocateService.createOrderAllocate(createReqVO));
    }

    @GetMapping("/close/{allocateDetailId}")
    @Operation(summary = "关闭备件调拨记录")
    @Parameter(
            name = "allocateDetailId",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('repair:order-allocate:close')")
    public CommonResult<Boolean> deleteOrderAllocate(@PathVariable Long allocateDetailId) {
        orderAllocateService.closeOrderAllocate(allocateDetailId);
        return success(true);
    }

//    @PutMapping("/update")
//    @Operation(summary = "更新备件调拨")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate:update')")
//    public CommonResult<Boolean> updateOrderAllocate(@Valid @RequestBody OrderAllocateUpdateReqVO updateReqVO) {
//        orderAllocateService.updateOrderAllocate(updateReqVO);
//        return success(true);
//    }
//
//    @DeleteMapping("/delete")
//    @Operation(summary = "删除备件调拨")
//    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate:delete')")
//    public CommonResult<Boolean> deleteOrderAllocate(@RequestParam("id") Long id) {
//        orderAllocateService.deleteOrderAllocate(id);
//        return success(true);
//    }
//
//    @GetMapping("/get")
//    @Operation(summary = "获得备件调拨")
//    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate:query')")
//    public CommonResult<OrderAllocateRespVO> getOrderAllocate(@RequestParam("id") Long id) {
//        OrderAllocateDO orderAllocate = orderAllocateService.getOrderAllocate(id);
//        return success(OrderAllocateConvert.INSTANCE.convert(orderAllocate));
//    }
//
//    @GetMapping("/list")
//    @Operation(summary = "获得备件调拨列表")
//    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate:query')")
//    public CommonResult<List<OrderAllocateRespVO>> getOrderAllocateList(@RequestParam("ids") Collection<Long> ids) {
//        List<OrderAllocateDO> list = orderAllocateService.getOrderAllocateList(ids);
//        return success(OrderAllocateConvert.INSTANCE.convertList(list));
//    }
//
//    @GetMapping("/page")
//    @Operation(summary = "获得备件调拨分页")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate:query')")
//    public CommonResult<PageResult<OrderAllocateRespVO>> getOrderAllocatePage(@Valid OrderAllocatePageReqVO pageVO) {
//        PageResult<OrderAllocateDO> pageResult = orderAllocateService.getOrderAllocatePage(pageVO);
//        return success(OrderAllocateConvert.INSTANCE.convertPage(pageResult));
//    }
//
//    @GetMapping("/export-excel")
//    @Operation(summary = "导出备件调拨 Excel")
//    @PreAuthorize("@ss.hasPermission('repair:order-allocate:export')")
//    @OperateLog(type = EXPORT)
//    public void exportOrderAllocateExcel(@Valid OrderAllocateExportReqVO exportReqVO,
//              HttpServletResponse response) throws IOException {
//        List<OrderAllocateDO> list = orderAllocateService.getOrderAllocateList(exportReqVO);
//        // 导出 Excel
//        List<OrderAllocateExcelVO> datas = OrderAllocateConvert.INSTANCE.convertList02(list);
//        ExcelUtils.write(response, "备件调拨.xls", "数据", OrderAllocateExcelVO.class, datas);
//    }

}
