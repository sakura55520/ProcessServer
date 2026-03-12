package com.cczn.pms.module.repair.controller.admin.eqplife;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.*;
import com.cczn.pms.module.repair.convert.eqplife.EqpLifeConvert;
import com.cczn.pms.module.repair.dal.dataobject.eqplife.EqpLifeDO;
import com.cczn.pms.module.repair.service.eqplife.EqpLifeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 设备寿命管理")
@RestController
@RequestMapping("/bpm/eqp-life")
@Validated
public class EqpLifeController {

    @Resource
    private EqpLifeService eqpLifeService;

    @PostMapping("/create/eqp")
    @Operation(summary = "创建设备寿命管理")
    @PreAuthorize("@ss.hasPermission('bpm:eqp-life:create')")
    public CommonResult<Long> createEqpLife(@Valid @RequestBody EqpLifeCreateReqVO createReqVO) {
        createReqVO.setType("设备");
        return success(eqpLifeService.createEqpLife(createReqVO));
    }
    @PostMapping("/create/repair")
    @Operation(summary = "创建备件寿命管理")
    @PreAuthorize("@ss.hasPermission('bpm:eqp-life:create')")
    public CommonResult<Long> createRepairLife(@Valid @RequestBody EqpLifeCreateReqVO createReqVO) {
        createReqVO.setType("备件");
        return success(eqpLifeService.createEqpLife(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备寿命管理")
    @PreAuthorize("@ss.hasPermission('bpm:eqp-life:update')")
    public CommonResult<Boolean> updateEqpLife(@Valid @RequestBody EqpLifeUpdateReqVO updateReqVO) {
        eqpLifeService.updateEqpLife(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备寿命管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:eqp-life:delete')")
    public CommonResult<Boolean> deleteEqpLife(@RequestParam("id") Long id) {
        eqpLifeService.deleteEqpLife(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备寿命管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:eqp-life:query')")
    public CommonResult<EqpLifeRespVO> getEqpLife(@RequestParam("id") Long id) {
        EqpLifeDO eqpLife = eqpLifeService.getEqpLife(id);
        return success(EqpLifeConvert.INSTANCE.convert(eqpLife));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备寿命管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:eqp-life:query')")
    public CommonResult<List<EqpLifeRespVO>> getEqpLifeList(@RequestParam("ids") Collection<Long> ids) {
        List<EqpLifeDO> list = eqpLifeService.getEqpLifeList(ids);
        return success(EqpLifeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page/eqp")
    @Operation(summary = "获得设备寿命管理分页")
    @PreAuthorize("@ss.hasPermission('bpm:eqp-life:query')")
    public CommonResult<PageResult<EqpLifeRespVO>> getEqpLifePage(@Valid EqpLifePageReqVO pageVO) {
        pageVO.setType("设备");
        PageResult<EqpLifeDO> pageResult = eqpLifeService.getEqpLifePage(pageVO);
        return success(EqpLifeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/page/repair")
    @Operation(summary = "获得备件寿命管理分页")
    @PreAuthorize("@ss.hasPermission('bpm:eqp-life:query')")
    public CommonResult<PageResult<EqpLifeRespVO>> getRepairLifePage(@Valid EqpLifePageReqVO pageVO) {
        pageVO.setType("备件");
        PageResult<EqpLifeDO> pageResult = eqpLifeService.getEqpLifePage(pageVO);
        return success(EqpLifeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备寿命管理 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:eqp-life:export')")
    @OperateLog(type = EXPORT)
    public void exportEqpLifeExcel(@Valid EqpLifeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<EqpLifeDO> list = eqpLifeService.getEqpLifeList(exportReqVO);
        // 导出 Excel
        List<EqpLifeExcelVO> datas = EqpLifeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "设备寿命管理.xls", "数据", EqpLifeExcelVO.class, datas);
    }

}
