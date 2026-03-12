package com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation;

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

import com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationDO;
import com.cczn.pms.module.bpm.convert.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationConvert;
import com.cczn.pms.module.bpm.service.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationService;

@Tag(name = "管理后台 - 流程定义 和设备（腔室）关联")
@RestController
@RequestMapping("/bpm/process-definition-module-relation")
@Validated
public class BpmProcessDefinitionModuleRelationController {

    @Resource
    private BpmProcessDefinitionModuleRelationService processDefinitionModuleRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建流程定义 和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:process-definition-module-relation:create')")
    public CommonResult<Long> createProcessDefinitionModuleRelation(@Valid @RequestBody BpmProcessDefinitionModuleRelationCreateReqVO createReqVO) {
        return success(processDefinitionModuleRelationService.createProcessDefinitionModuleRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新流程定义 和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:process-definition-module-relation:update')")
    public CommonResult<Boolean> updateProcessDefinitionModuleRelation(@Valid @RequestBody BpmProcessDefinitionModuleRelationUpdateReqVO updateReqVO) {
        processDefinitionModuleRelationService.updateProcessDefinitionModuleRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除流程定义 和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:process-definition-module-relation:delete')")
    public CommonResult<Boolean> deleteProcessDefinitionModuleRelation(@RequestParam("id") Long id) {
        processDefinitionModuleRelationService.deleteProcessDefinitionModuleRelation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得流程定义 和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:process-definition-module-relation:query')")
    public CommonResult<BpmProcessDefinitionModuleRelationRespVO> getProcessDefinitionModuleRelation(@RequestParam("id") Long id) {
        BpmProcessDefinitionModuleRelationDO processDefinitionModuleRelation = processDefinitionModuleRelationService.getProcessDefinitionModuleRelation(id);
        return success(BpmProcessDefinitionModuleRelationConvert.INSTANCE.convert(processDefinitionModuleRelation));
    }

    @GetMapping("/list")
    @Operation(summary = "获得流程定义 和设备（腔室）关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:process-definition-module-relation:query')")
    public CommonResult<List<BpmProcessDefinitionModuleRelationRespVO>> getProcessDefinitionModuleRelationList(@RequestParam("ids") Collection<Long> ids) {
        List<BpmProcessDefinitionModuleRelationDO> list = processDefinitionModuleRelationService.getProcessDefinitionModuleRelationList(ids);
        return success(BpmProcessDefinitionModuleRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得流程定义 和设备（腔室）关联分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-definition-module-relation:query')")
    public CommonResult<PageResult<BpmProcessDefinitionModuleRelationRespVO>> getProcessDefinitionModuleRelationPage(@Valid BpmProcessDefinitionModuleRelationPageReqVO pageVO) {
        PageResult<BpmProcessDefinitionModuleRelationDO> pageResult = processDefinitionModuleRelationService.getProcessDefinitionModuleRelationPage(pageVO);
        return success(BpmProcessDefinitionModuleRelationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出流程定义 和设备（腔室）关联 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:process-definition-module-relation:export')")
    @OperateLog(type = EXPORT)
    public void exportProcessDefinitionModuleRelationExcel(@Valid BpmProcessDefinitionModuleRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<BpmProcessDefinitionModuleRelationDO> list = processDefinitionModuleRelationService.getProcessDefinitionModuleRelationList(exportReqVO);
        // 导出 Excel
        List<BpmProcessDefinitionModuleRelationExcelVO> datas = BpmProcessDefinitionModuleRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "流程定义 和设备（腔室）关联.xls", "数据", BpmProcessDefinitionModuleRelationExcelVO.class, datas);
    }

}
