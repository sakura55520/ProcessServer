package com.cczn.pms.module.system.controller.admin.repairlife;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.system.controller.admin.repairlife.vo.*;
import com.cczn.pms.module.system.convert.repairlife.RepairLifeConvert;
import com.cczn.pms.module.system.dal.dataobject.repairlife.RepairLifeDO;
import com.cczn.pms.module.system.service.repairlife.RepairLifeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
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

@Tag(name = "管理后台 - 备件寿命")
@RestController
@RequestMapping("/system/repair-life")
@Validated
public class RepairLifeController {

    @Resource
    private RepairLifeService repairLifeService;

    @PostMapping("/create")
    @Operation(summary = "创建备件寿命")
    public CommonResult<Long> createRepairLife(@Valid @RequestBody RepairLifeCreateReqVO createReqVO) {
        return success(repairLifeService.createRepairLife(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新备件寿命")
    public CommonResult<Boolean> updateRepairLife(@Valid @RequestBody RepairLifeUpdateReqVO updateReqVO) {
        repairLifeService.updateRepairLife(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除备件寿命")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteRepairLife(@RequestParam("id") Long id) {
        repairLifeService.deleteRepairLife(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得备件寿命")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<RepairLifeRespVO> getRepairLife(@RequestParam("id") Long id) {
        RepairLifeDO repairLife = repairLifeService.getRepairLife(id);
        return success(RepairLifeConvert.INSTANCE.convert(repairLife));
    }

    @GetMapping("/page")
    @Operation(summary = "获得备件寿命分页")
    public CommonResult<PageResult<RepairLifeRespVO>> getRepairLifePage(@Valid RepairLifePageReqVO pageVO) {
        PageResult<RepairLifeRespVO> pageResult = repairLifeService.getRepairLifePage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/countLife")
    @Operation(summary = "计算寿命")
    public CommonResult<Integer> countLife(@RequestParam(required = false) Long eqpId,
                                                   @RequestParam(required = false) Long repairId) {
        return success(repairLifeService.countLife(eqpId,repairId));
    }

    @PostMapping("/import")
    @Operation(summary = "导入设备")
    @Parameters(
            {
                    @Parameter(name = "file", description = "Excel 文件", required = true),
                    @Parameter(name = "eqpId", description = "设备id", required = true)
            }
    )
    public CommonResult<LifeExcelRespVO> importExcel(@RequestParam("file") MultipartFile file, @RequestParam Long eqpId) throws Exception {
        List<RepairLifeExcelVO> importLifes = ExcelUtils.read(file, RepairLifeExcelVO.class);
        return success(repairLifeService.importLifeList(importLifes, eqpId));
    }

    @GetMapping("/exportTemplate")
    @Operation(summary = "关键备件导入模板")
    @OperateLog(type = EXPORT)
    public void exportTemplate(HttpServletResponse response) throws IOException {
        RepairLifeExcelVO template = new RepairLifeExcelVO("关键备件", "A01","125103000049", "1");
        List<RepairLifeExcelVO> lifeExcelVOList = Collections.singletonList(template);
        // 输出
        ExcelUtils.write(response, "关键备件模板(导入用).xls", "关键备件列表", RepairLifeExcelVO.class, lifeExcelVOList);
    }
}
