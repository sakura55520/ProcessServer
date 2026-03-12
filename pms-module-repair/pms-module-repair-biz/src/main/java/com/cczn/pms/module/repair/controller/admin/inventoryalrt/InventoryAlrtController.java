package com.cczn.pms.module.repair.controller.admin.inventoryalrt;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.*;
import com.cczn.pms.module.repair.convert.inventoryalrt.InventoryAlrtConvert;
import com.cczn.pms.module.repair.dal.dataobject.inventoryalrt.InventoryAlrtDO;
import com.cczn.pms.module.repair.job.RepairInventoryAlertJob;
import com.cczn.pms.module.repair.job.RepairLifeManageJob;
import com.cczn.pms.module.repair.service.inventoryalrt.InventoryAlrtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 备件库存预警")
@RestController
@RequestMapping("/repair/inventory-alrt")
@Validated
public class InventoryAlrtController {

    @Resource
    private InventoryAlrtService inventoryAlrtService;

    @PostMapping("/create")
    @Operation(summary = "创建备件库存预警")
    @PreAuthorize("@ss.hasPermission('repair:inventory-alrt:create')")
    public CommonResult<Long> createInventoryAlrt(@Valid @RequestBody InventoryAlrtCreateReqVO createReqVO) {
        return success(inventoryAlrtService.createInventoryAlrt(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新备件库存预警")
    @PreAuthorize("@ss.hasPermission('repair:inventory-alrt:update')")
    public CommonResult<Boolean> updateInventoryAlrt(@Valid @RequestBody InventoryAlrtUpdateReqVO updateReqVO) {
        inventoryAlrtService.updateInventoryAlrt(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除备件库存预警")
    @Parameter(
            name = "id",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('repair:inventory-alrt:delete')")
    public CommonResult<Boolean> deleteInventoryAlrt(@RequestParam("id") Long id) {
        inventoryAlrtService.deleteInventoryAlrt(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得备件库存预警")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('repair:inventory-alrt:query')")
    public CommonResult<InventoryAlrtRespVO> getInventoryAlrt(@RequestParam("id") Long id) {
        InventoryAlrtDO inventoryAlrt = inventoryAlrtService.getInventoryAlrt(id);
        return success(InventoryAlrtConvert.INSTANCE.convert(inventoryAlrt));
    }

    @GetMapping("/list")
    @Operation(summary = "获得备件库存预警列表")
    @Parameter(
            name = "ids",
            description = "编号列表",
            required = true,
            example = "1024,2048"
    )
    @PreAuthorize("@ss.hasPermission('repair:inventory-alrt:query')")
    public CommonResult<List<InventoryAlrtRespVO>> getInventoryAlrtList(@RequestParam("ids") Collection<Long> ids) {
        List<InventoryAlrtDO> list = inventoryAlrtService.getInventoryAlrtList(ids);
        return success(InventoryAlrtConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得备件库存预警分页")
    @PreAuthorize("@ss.hasPermission('repair:inventory-alrt:query')")
    public CommonResult<PageResult<InventoryAlrtRespVO>> getInventoryAlrtPage(@Valid InventoryAlrtPageReqVO pageVO) {
        PageResult<InventoryAlrtRespVO> pageResult = inventoryAlrtService.getInventoryAlrtPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出备件库存预警 Excel")
    @PreAuthorize("@ss.hasPermission('repair:inventory-alrt:export')")
    @OperateLog(type = EXPORT)
    public void exportInventoryAlrtExcel(@Valid InventoryAlrtExportReqVO exportReqVO,
                                         HttpServletResponse response) throws IOException {
        List<InventoryAlrtDO> list = inventoryAlrtService.getInventoryAlrtList(exportReqVO);
        // 导出 Excel
        List<InventoryAlrtExcelVO> datas = InventoryAlrtConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "备件库存预警.xls", "数据", InventoryAlrtExcelVO.class, datas);
    }

    @Resource
    RepairInventoryAlertJob repairInventoryAlertJob;

    @GetMapping("/test")
    @Operation(summary = "测试库存预警")
    public void test() throws IOException {
        repairInventoryAlertJob.execute(null, "");
    }

    @Resource
    RepairLifeManageJob repairLifeManageJob;
    @GetMapping("/testLife")
    @Operation(summary = "测试寿命管理")
    public void testLife() throws IOException {
        repairLifeManageJob.execute(null, "");
    }
}
