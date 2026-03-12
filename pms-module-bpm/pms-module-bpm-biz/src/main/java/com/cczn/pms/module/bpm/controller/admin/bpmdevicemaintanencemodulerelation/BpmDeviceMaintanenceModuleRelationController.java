package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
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

import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo.*;
import com.cczn.pms.module.bpm.convert.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationConvert;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationService;

@Tag(name = "管理后台 - 保养单和设备（腔室）关联")
@RestController
@RequestMapping("/bpm/device-maintanence-module-relation")
@Validated
public class BpmDeviceMaintanenceModuleRelationController {

    @Resource
    private BpmDeviceMaintanenceModuleRelationService deviceMaintanenceModuleRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建保养单和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:device-maintanence-module-relation:create')")
    public CommonResult<Long> createDeviceMaintanenceModuleRelation(@Valid @RequestBody BpmDeviceMaintanenceModuleRelationCreateReqVO createReqVO) {
        return success(deviceMaintanenceModuleRelationService.createDeviceMaintanenceModuleRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新保养单和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:device-maintanence-module-relation:update')")
    public CommonResult<Boolean> updateDeviceMaintanenceModuleRelation(@Valid @RequestBody BpmDeviceMaintanenceModuleRelationUpdateReqVO updateReqVO) {
        deviceMaintanenceModuleRelationService.updateDeviceMaintanenceModuleRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除保养单和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:device-maintanence-module-relation:delete')")
    public CommonResult<Boolean> deleteDeviceMaintanenceModuleRelation(@RequestParam("id") Long id) {
        deviceMaintanenceModuleRelationService.deleteDeviceMaintanenceModuleRelation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得保养单和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:device-maintanence-module-relation:query')")
    public CommonResult<BpmDeviceMaintanenceModuleRelationRespVO> getDeviceMaintanenceModuleRelation(@RequestParam("id") Long id) {
        BpmDeviceMaintanenceModuleRelationDO deviceMaintanenceModuleRelation = deviceMaintanenceModuleRelationService.getDeviceMaintanenceModuleRelation(id);
        return success(BpmDeviceMaintanenceModuleRelationConvert.INSTANCE.convert(deviceMaintanenceModuleRelation));
    }

    @GetMapping("/list")
    @Operation(summary = "获得保养单和设备（腔室）关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:device-maintanence-module-relation:query')")
    public CommonResult<List<BpmDeviceMaintanenceModuleRelationRespVO>> getDeviceMaintanenceModuleRelationList(@RequestParam("ids") Collection<Long> ids) {
        List<BpmDeviceMaintanenceModuleRelationDO> list = deviceMaintanenceModuleRelationService.getDeviceMaintanenceModuleRelationList(ids);
        return success(BpmDeviceMaintanenceModuleRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得保养单和设备（腔室）关联分页")
    @PreAuthorize("@ss.hasPermission('bpm:device-maintanence-module-relation:query')")
    public CommonResult<PageResult<BpmDeviceMaintanenceModuleRelationRespVO>> getDeviceMaintanenceModuleRelationPage(@Valid BpmDeviceMaintanenceModuleRelationPageReqVO pageVO) {
        PageResult<BpmDeviceMaintanenceModuleRelationDO> pageResult = deviceMaintanenceModuleRelationService.getDeviceMaintanenceModuleRelationPage(pageVO);
        return success(BpmDeviceMaintanenceModuleRelationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出保养单和设备（腔室）关联 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:device-maintanence-module-relation:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceMaintanenceModuleRelationExcel(@Valid BpmDeviceMaintanenceModuleRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<BpmDeviceMaintanenceModuleRelationDO> list = deviceMaintanenceModuleRelationService.getDeviceMaintanenceModuleRelationList(exportReqVO);
        // 导出 Excel
        List<BpmDeviceMaintanenceModuleRelationExcelVO> datas = BpmDeviceMaintanenceModuleRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "保养单和设备（腔室）关联.xls", "数据", BpmDeviceMaintanenceModuleRelationExcelVO.class, datas);
    }

}
