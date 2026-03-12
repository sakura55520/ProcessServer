package com.cczn.pms.module.repair.controller.admin.monitorstock;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.*;
import com.cczn.pms.module.repair.convert.monitorstock.MonitorStockConvert;
import com.cczn.pms.module.repair.dal.dataobject.monitorstock.MonitorStockDO;
import com.cczn.pms.module.repair.service.monitorstock.MonitorStockService;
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

@Tag(name = "管理后台 - 仓库配件监控规则")
@RestController
@RequestMapping("/repair/monitor-stock")
@Validated
public class MonitorStockController {

    @Resource
    private MonitorStockService monitorStockService;

    @PostMapping("/create")
    @Operation(summary = "创建仓库配件监控规则")
    @PreAuthorize("@ss.hasPermission('repair:monitor-stock:create')")
    public CommonResult<Long> createMonitorStock(@Valid @RequestBody MonitorStockCreateReqVO createReqVO) {
        return success(monitorStockService.createMonitorStock(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新仓库配件监控规则")
    @PreAuthorize("@ss.hasPermission('repair:monitor-stock:update')")
    public CommonResult<Boolean> updateMonitorStock(@Valid @RequestBody MonitorStockUpdateReqVO updateReqVO) {
        monitorStockService.updateMonitorStock(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除仓库配件监控规则")
    @Parameter(
            name = "id",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('repair:monitor-stock:delete')")
    public CommonResult<Boolean> deleteMonitorStock(@RequestParam("id") Long id) {
        monitorStockService.deleteMonitorStock(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得仓库配件监控规则")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('repair:monitor-stock:query')")
    public CommonResult<MonitorStockRespVO> getMonitorStock(@RequestParam("id") Long id) {
        MonitorStockDO monitorStock = monitorStockService.getMonitorStock(id);
        return success(MonitorStockConvert.INSTANCE.convert(monitorStock));
    }

    @GetMapping("/list")
    @Operation(summary = "获得仓库配件监控规则列表")
    @Parameter(
            name = "ids",
            description = "编号列表",
            required = true,
            example = "1024,2048"
    )
    @PreAuthorize("@ss.hasPermission('repair:monitor-stock:query')")
    public CommonResult<List<MonitorStockRespVO>> getMonitorStockList(@RequestParam("ids") Collection<Long> ids) {
        List<MonitorStockDO> list = monitorStockService.getMonitorStockList(ids);
        return success(MonitorStockConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得仓库配件监控规则分页")
    @PreAuthorize("@ss.hasPermission('repair:monitor-stock:query')")
    public CommonResult<PageResult<MonitorStockRespVO>> getMonitorStockPage(@Valid MonitorStockPageReqVO pageVO) {
        PageResult<MonitorStockDO> pageResult = monitorStockService.getMonitorStockPage(pageVO);
        return success(MonitorStockConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出仓库配件监控规则 Excel")
    @PreAuthorize("@ss.hasPermission('repair:monitor-stock:export')")
    @OperateLog(type = EXPORT)
    public void exportMonitorStockExcel(@Valid MonitorStockExportReqVO exportReqVO,
                                        HttpServletResponse response) throws IOException {
        List<MonitorStockDO> list = monitorStockService.getMonitorStockList(exportReqVO);
        // 导出 Excel
        List<MonitorStockExcelVO> datas = MonitorStockConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "仓库配件监控规则.xls", "数据", MonitorStockExcelVO.class, datas);
    }

}
