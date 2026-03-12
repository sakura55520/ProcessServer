package com.cczn.pms.module.repair.controller.admin.warehousestock;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.*;
import com.cczn.pms.module.repair.service.warehousestock.WarehouseStockService;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseChildrenTreesVO;
import com.cczn.pms.module.system.service.warehouse.WarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import java.util.List;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 配件所在仓库的库存量")
@RestController
@RequestMapping("/repair/warehouse-stock")
@Validated
public class WarehouseStockController {

    @Resource
    private WarehouseStockService warehouseStockService;
    @Resource
    private WarehouseService warehouseService;

    @PostMapping("/list")
    @Operation(summary = "获得配件所在仓库的库存量分页")
    @PreAuthorize("@ss.hasPermission('repair:warehouse-stock:query')")
    public CommonResult<PageResult<WarehouseStockRespVO>> getWarehouseStockPage(@RequestBody WarehouseStockPageReqVO pageVO) {
        return success(warehouseStockService.getWarehouseStockPage(pageVO));
    }

    @PostMapping("/get-repair-total")
    @Operation(summary = "实时获得备件库存")
    public CommonResult<List<WarehouseRepairVO.Item>> getTotal(@RequestBody WarehouseRepairVO vo) {
        return success(warehouseStockService.getTotal(vo.getRepairs()));
    }

    @GetMapping("")
    @Operation(summary = "仓库模型节点（带备件信息）")
    public CommonResult<List<WarehouseChildrenTreesVO>> getFactoryTree() {
        return success(warehouseStockService.queryWarehouseTree());
    }


    @GetMapping("/replace")
    @Operation(summary = "更换记录")
    @PreAuthorize("@ss.hasPermission('repair:warehouse-stock:query')")
    public CommonResult<PageResult<RepairReplaceRespVO>> getReplaceRecord(RepairReplaceReqVO vo){
        PageResult<RepairReplaceRespVO> result = warehouseStockService.getReplace(vo);
        return success(result);
    }

    @PostMapping("/all/list")
    @Operation(summary = "获得全量配件所在仓库的库存量")
    @PreAuthorize("@ss.hasPermission('repair:warehouse-stock:query')")
    public CommonResult<List<WarehouseStockRespVO>> getWarehouseStockAll(@RequestBody WarehouseStockPageReqVO pageVO) {
        return success(warehouseStockService.getWarehouseStockAll(pageVO));
    }
}
