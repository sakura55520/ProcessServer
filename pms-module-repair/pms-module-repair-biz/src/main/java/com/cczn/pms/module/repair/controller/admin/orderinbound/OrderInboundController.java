package com.cczn.pms.module.repair.controller.admin.orderinbound;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundExcelRespVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundExcelVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundExportReqVO;
import com.cczn.pms.module.repair.service.orderinbound.OrderInboundService;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairExcelRespVO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairExcelVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 备件入库记录")
@RestController
@RequestMapping("/repair/order-inbound")
@Validated
public class OrderInboundController {

    @Resource
    private OrderInboundService orderInboundService;

    @PostMapping("")
    @Operation(summary = "创建备件入库记录")
    @PreAuthorize("@ss.hasPermission('repair:order-inbound:create')")
    public CommonResult<Long> createOrderInbound(@Valid @RequestBody OrderInboundCreateReqVO createReqVO) {
        createReqVO.setRepairOrderType("入库");
        return success(orderInboundService.createOrderInbound(createReqVO));
    }

    @GetMapping("/close/{inboundDetailId}")
    @Operation(summary = "关闭备件入库记录")
    @Parameter(
            name = "inboundDetailId",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('repair:order-inbound:close')")
    public CommonResult<Boolean> deleteOrderInbound(@PathVariable Long inboundDetailId) {
        orderInboundService.closeOrderInbound(inboundDetailId);
        return success(true);
    }


    @GetMapping("/exportTemplate")
    @Operation(summary = "备件批量入库导入模板")
    @PreAuthorize("@ss.hasPermission('repair:order-inbound:template')")
    @OperateLog(type = EXPORT)
    public void exportTemplate(HttpServletResponse response) throws IOException {
        OrderInboundExcelVO template = new OrderInboundExcelVO("分仓库1","采购入库","040410000498",2);
        List<OrderInboundExcelVO> repairExcelList = Collections.singletonList(template);
        // 输出
        ExcelUtils.write(response, "备件批量入库模板.xls", "批量入库列表", OrderInboundExcelVO.class, repairExcelList);
    }

    @PostMapping("/import")
    @Operation(summary = "批量入库")
    @Parameters(
            {
                    @Parameter(
                            name = "file",
                            description = "Excel 文件",
                            required = true
                    ),
                    @Parameter(
                            name = "updateSupport",
                            description = "是否支持更新，默认为 false",
                            example = "true"
                    )
            }
    )
    @PreAuthorize("@ss.hasPermission('repair:order-inbound:batch')")
    public CommonResult<OrderInboundExcelRespVO> importExcel(@RequestParam("file") MultipartFile file) throws Exception {

        List<OrderInboundExcelVO> inboundList = ExcelUtils.read(file, OrderInboundExcelVO.class);
        return success(orderInboundService.batchInbound(inboundList));
    }

//    @GetMapping("/get")
//    @Operation(summary = "获得备件入库记录")
//    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound:query')")
//    public CommonResult<OrderInboundRespVO> getOrderInbound(@RequestParam("id") Long id) {
//        OrderInboundDO orderInbound = orderInboundService.getOrderInbound(id);
//        return success(OrderInboundConvert.INSTANCE.convert(orderInbound));
//    }
//
//    @GetMapping("/page")
//    @Operation(summary = "获得备件入库记录分页")
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound:query')")
//    public CommonResult<PageResult<OrderInboundRespVO>> getOrderInboundPage(@Valid OrderInboundPageReqVO pageVO) {
//        PageResult<OrderInboundDO> pageResult = orderInboundService.getOrderInboundPage(pageVO);
//        return success(OrderInboundConvert.INSTANCE.convertPage(pageResult));
//    }

//
//    @GetMapping("/list")
//    @Operation(summary = "获得备件入库记录列表")
//    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound:query')")
//    public CommonResult<List<OrderInboundRespVO>> getOrderInboundList(@RequestParam("ids") Collection<Long> ids) {
//        List<OrderInboundDO> list = orderInboundService.getOrderInboundList(ids);
//        return success(OrderInboundConvert.INSTANCE.convertList(list));
//    }

//    @GetMapping("/export-excel")
//    @Operation(summary = "导出备件入库记录 Excel")
//    @PreAuthorize("@ss.hasPermission('repair:order-inbound:export')")
//    @OperateLog(type = EXPORT)
//    public void exportOrderInboundExcel(@Valid OrderInboundExportReqVO exportReqVO,
//              HttpServletResponse response) throws IOException {
//        List<OrderInboundDO> list = orderInboundService.getOrderInboundList(exportReqVO);
//        // 导出 Excel
//        List<OrderInboundExcelVO> datas = OrderInboundConvert.INSTANCE.convertList02(list);
//        ExcelUtils.write(response, "备件入库记录.xls", "数据", OrderInboundExcelVO.class, datas);
//    }

}
