package com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation;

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

import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.module.bpm.convert.treenodebindmodulerelation.TreeNodeBindModuleRelationConvert;
import com.cczn.pms.module.bpm.service.treenodebindmodulerelation.TreeNodeBindModuleRelationService;

@Tag(name = "管理后台 - 流程定义 和设备（腔室）关联")
@RestController
@RequestMapping("/bpm/tree-node-bind-module-relation")
@Validated
public class TreeNodeBindModuleRelationController {

    @Resource
    private TreeNodeBindModuleRelationService treeNodeBindModuleRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建流程定义 和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:model:create')")
    public CommonResult<Long> createTreeNodeBindModuleRelation(@Valid @RequestBody TreeNodeBindModuleRelationCreateReqVO createReqVO) {
        return success(treeNodeBindModuleRelationService.createTreeNodeBindModuleRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新流程定义 和设备（腔室）关联")
    @PreAuthorize("@ss.hasPermission('bpm:model:update')")
    public CommonResult<Boolean> updateTreeNodeBindModuleRelation(@Valid @RequestBody TreeNodeBindModuleRelationUpdateReqVO updateReqVO) {
        treeNodeBindModuleRelationService.updateTreeNodeBindModuleRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除流程定义 和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:model:delete')")
    public CommonResult<Boolean> deleteTreeNodeBindModuleRelation(@RequestParam("id") Long id) {
        treeNodeBindModuleRelationService.deleteTreeNodeBindModuleRelation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得流程定义 和设备（腔室）关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:model:query')")
    public CommonResult<TreeNodeBindModuleRelationRespVO> getTreeNodeBindModuleRelation(@RequestParam("id") Long id) {
        TreeNodeBindModuleRelationDO treeNodeBindModuleRelation = treeNodeBindModuleRelationService.getTreeNodeBindModuleRelation(id);
        return success(TreeNodeBindModuleRelationConvert.INSTANCE.convert(treeNodeBindModuleRelation));
    }

    @GetMapping("/list")
    @Operation(summary = "获得流程定义 和设备（腔室）关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:model:query')")
    public CommonResult<List<TreeNodeBindModuleRelationRespVO>> getTreeNodeBindModuleRelationList(@RequestParam("ids") Collection<Long> ids) {
        List<TreeNodeBindModuleRelationDO> list = treeNodeBindModuleRelationService.getTreeNodeBindModuleRelationList(ids);
        return success(TreeNodeBindModuleRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得流程定义 和设备（腔室）关联分页")
    @PreAuthorize("@ss.hasPermission('bpm:model:query')")
    public CommonResult<PageResult<TreeNodeBindModuleRelationRespVO>> getTreeNodeBindModuleRelationPage(@Valid TreeNodeBindModuleRelationPageReqVO pageVO) {
        PageResult<TreeNodeBindModuleRelationDO> pageResult = treeNodeBindModuleRelationService.getTreeNodeBindModuleRelationPage(pageVO);
        return success(TreeNodeBindModuleRelationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出流程定义 和设备（腔室）关联 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:model:export')")
    @OperateLog(type = EXPORT)
    public void exportTreeNodeBindModuleRelationExcel(@Valid TreeNodeBindModuleRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TreeNodeBindModuleRelationDO> list = treeNodeBindModuleRelationService.getTreeNodeBindModuleRelationList(exportReqVO);
        // 导出 Excel
        List<TreeNodeBindModuleRelationExcelVO> datas = TreeNodeBindModuleRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "流程定义 和设备（腔室）关联.xls", "数据", TreeNodeBindModuleRelationExcelVO.class, datas);
    }

}
