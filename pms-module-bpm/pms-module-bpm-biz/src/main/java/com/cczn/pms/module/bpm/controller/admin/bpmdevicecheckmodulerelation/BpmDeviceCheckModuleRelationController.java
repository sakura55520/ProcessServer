package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation;

import com.cczn.pms.module.bpm.convert.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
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

import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.*;
import com.cczn.pms.module.bpm.service.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationService;

@Tag(name = "管理后台 - 点检单和设备（腔室）关联")
@RestController
@RequestMapping("/bpm/device-check-module-relation")
@Validated
public class BpmDeviceCheckModuleRelationController {

    @Resource
    private BpmDeviceCheckModuleRelationService deviceCheckModuleRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建点检单和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:device-check-module-relation:create')")
    public CommonResult<Long> createDeviceCheckModuleRelation(@Valid @RequestBody BpmDeviceCheckModuleRelationCreateReqVO createReqVO) {
        return success(deviceCheckModuleRelationService.createDeviceCheckModuleRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新点检单和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:device-check-module-relation:update')")
    public CommonResult<Boolean> updateDeviceCheckModuleRelation(@Valid @RequestBody BpmDeviceCheckModuleRelationUpdateReqVO updateReqVO) {
        deviceCheckModuleRelationService.updateDeviceCheckModuleRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除点检单和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:device-check-module-relation:delete')")
    public CommonResult<Boolean> deleteDeviceCheckModuleRelation(@RequestParam("id") Long id) {
        deviceCheckModuleRelationService.deleteDeviceCheckModuleRelation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得点检单和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:device-check-module-relation:query')")
    public CommonResult<BpmDeviceCheckModuleRelationRespVO> getDeviceCheckModuleRelation(@RequestParam("id") Long id) {
        BpmDeviceCheckModuleRelationDO deviceCheckModuleRelation = deviceCheckModuleRelationService.getDeviceCheckModuleRelation(id);
        return success(BpmDeviceCheckModuleRelationConvert.INSTANCE.convert(deviceCheckModuleRelation));
    }

    @GetMapping("/list")
    @Operation(summary = "获得点检单和设备（腔室）关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:device-check-module-relation:query')")
    public CommonResult<List<BpmDeviceCheckModuleRelationRespVO>> getDeviceCheckModuleRelationList(@RequestParam("ids") Collection<Long> ids) {
        List<BpmDeviceCheckModuleRelationDO> list = deviceCheckModuleRelationService.getDeviceCheckModuleRelationList(ids);
        return success(BpmDeviceCheckModuleRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得点检单和设备（腔室）关联分页")
    @PreAuthorize("@ss.hasPermission('bpm:device-check-module-relation:query')")
    public CommonResult<PageResult<BpmDeviceCheckModuleRelationRespVO>> getDeviceCheckModuleRelationPage(@Valid BpmDeviceCheckModuleRelationPageReqVO pageVO) {
        PageResult<BpmDeviceCheckModuleRelationDO> pageResult = deviceCheckModuleRelationService.getDeviceCheckModuleRelationPage(pageVO);
        return success(BpmDeviceCheckModuleRelationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出点检单和设备（腔室）关联 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:device-check-module-relation:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceCheckModuleRelationExcel(@Valid BpmDeviceCheckModuleRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<BpmDeviceCheckModuleRelationDO> list = deviceCheckModuleRelationService.getDeviceCheckModuleRelationList(exportReqVO);
        // 导出 Excel
        List<BpmDeviceCheckModuleRelationExcelVO> datas = BpmDeviceCheckModuleRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "点检单和设备（腔室）关联.xls", "数据", BpmDeviceCheckModuleRelationExcelVO.class, datas);
    }

}
