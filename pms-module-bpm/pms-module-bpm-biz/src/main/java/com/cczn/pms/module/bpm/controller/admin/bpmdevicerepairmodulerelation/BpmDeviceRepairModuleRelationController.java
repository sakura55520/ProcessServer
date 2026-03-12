package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation;

import com.cczn.pms.module.bpm.convert.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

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

import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo.*;
import com.cczn.pms.module.bpm.service.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationService;

@Tag(name = "管理后台 - 维修单和设备（腔室）关联")
@RestController
@RequestMapping("/bpm/device-repair-module-relation")
@Validated
public class BpmDeviceRepairModuleRelationController {

    @Resource
    private BpmDeviceRepairModuleRelationService deviceRepairModuleRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建维修单和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:device-repair-module-relation:create')")
    public CommonResult<Long> createDeviceRepairModuleRelation(@Valid @RequestBody BpmDeviceRepairModuleRelationCreateReqVO createReqVO) {
        return success(deviceRepairModuleRelationService.createDeviceRepairModuleRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新维修单和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:device-repair-module-relation:update')")
    public CommonResult<Boolean> updateDeviceRepairModuleRelation(@Valid @RequestBody BpmDeviceRepairModuleRelationUpdateReqVO updateReqVO) {
        deviceRepairModuleRelationService.updateDeviceRepairModuleRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除维修单和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:device-repair-module-relation:delete')")
    public CommonResult<Boolean> deleteDeviceRepairModuleRelation(@RequestParam("id") Long id) {
        deviceRepairModuleRelationService.deleteDeviceRepairModuleRelation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得维修单和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:device-repair-module-relation:query')")
    public CommonResult<BpmDeviceRepairModuleRelationRespVO> getDeviceRepairModuleRelation(@RequestParam("id") Long id) {
        BpmDeviceRepairModuleRelationDO deviceRepairModuleRelation = deviceRepairModuleRelationService.getDeviceRepairModuleRelation(id);
        return success(BpmDeviceRepairModuleRelationConvert.INSTANCE.convert(deviceRepairModuleRelation));
    }

    @GetMapping("/list")
    @Operation(summary = "获得维修单和设备（腔室）关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:device-repair-module-relation:query')")
    public CommonResult<List<BpmDeviceRepairModuleRelationRespVO>> getDeviceRepairModuleRelationList(@RequestParam("ids") Collection<Long> ids) {
        List<BpmDeviceRepairModuleRelationDO> list = deviceRepairModuleRelationService.getDeviceRepairModuleRelationList(ids);
        return success(BpmDeviceRepairModuleRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得维修单和设备（腔室）关联分页")
    @PreAuthorize("@ss.hasPermission('bpm:device-repair-module-relation:query')")
    public CommonResult<PageResult<BpmDeviceRepairModuleRelationRespVO>> getDeviceRepairModuleRelationPage(@Valid BpmDeviceRepairModuleRelationPageReqVO pageVO) {
        PageResult<BpmDeviceRepairModuleRelationDO> pageResult = deviceRepairModuleRelationService.getDeviceRepairModuleRelationPage(pageVO);
        return success(BpmDeviceRepairModuleRelationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出维修单和设备（腔室）关联 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:device-repair-module-relation:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceRepairModuleRelationExcel(@Valid BpmDeviceRepairModuleRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<BpmDeviceRepairModuleRelationDO> list = deviceRepairModuleRelationService.getDeviceRepairModuleRelationList(exportReqVO);
        // 导出 Excel
        List<BpmDeviceRepairModuleRelationExcelVO> datas = BpmDeviceRepairModuleRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "维修单和设备（腔室）关联.xls", "数据", BpmDeviceRepairModuleRelationExcelVO.class, datas);
    }

}
