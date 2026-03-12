package com.cczn.pms.module.bpm.controller.admin.treenodebind;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.*;
import com.cczn.pms.module.bpm.convert.treenodebind.TreeNodeBindConvert;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;
import com.cczn.pms.module.bpm.service.treenodebind.TreeNodeBindService;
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

@Tag(name = "管理后台 - Bpm 流程定义的拓展")
@RestController
@RequestMapping("/bpm/tree-node-bind")
@Validated
public class TreeNodeBindController {

    @Resource
    private TreeNodeBindService treeNodeBindService;


    @PostMapping("/migration")
    @Operation(summary = "创建Bpm 流程定义的拓展")
    public CommonResult<String> createTreeNodeBind() {
        return success(treeNodeBindService.migration());
    }

    @PostMapping("/create")
    @Operation(summary = "创建Bpm 流程定义的拓展")
    @PreAuthorize("@ss.hasPermission('bpm:model:create')")
    public CommonResult<Long> createTreeNodeBind(@Valid @RequestBody TreeNodeBindCreateReqVO createReqVO) {
        return success(treeNodeBindService.createTreeNodeBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新Bpm 流程定义的拓展")
    @PreAuthorize("@ss.hasPermission('bpm:model:update')")
    public CommonResult<Boolean> updateTreeNodeBind(@Valid @RequestBody TreeNodeBindUpdateReqVO updateReqVO) {
        treeNodeBindService.updateTreeNodeBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除Bpm 流程定义的拓展")
    @Parameter(
            name = "id",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('bpm:model:delete')")
    public CommonResult<Boolean> deleteTreeNodeBind(@RequestParam("id") Long id) {
        treeNodeBindService.deleteTreeNodeBind(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得Bpm 流程定义的拓展")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('bpm:model:query')")
    public CommonResult<TreeNodeBindRespVO> getTreeNodeBind(@RequestParam("id") Long id) {
        TreeNodeBindRespVO treeNodeBind = treeNodeBindService.getTreeNodeBind(id);
        return success((treeNodeBind));
    }

    @GetMapping("/list")
    @Operation(summary = "获得Bpm 流程定义的拓展列表")
    @Parameter(
            name = "ids",
            description = "编号列表",
            required = true,
            example = "1024,2048"
    )
    @PreAuthorize("@ss.hasPermission('bpm:model:query')")
    public CommonResult<List<TreeNodeBindRespVO>> getTreeNodeBindList(@RequestParam("ids") Collection<Long> ids) {
        List<TreeNodeBindRespVO> list = treeNodeBindService.getTreeNodeBindList(ids);
        return success((list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得Bpm 流程定义的拓展分页")
    @PreAuthorize("@ss.hasPermission('bpm:model:query')")
    public CommonResult<PageResult<TreeNodeBindRespVO>> getTreeNodeBindPage(@Valid TreeNodeBindPageReqVO pageVO) {
        PageResult<TreeNodeBindRespVO> pageResult = treeNodeBindService.getTreeNodeBindPage(pageVO);
        return success((pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出Bpm 流程定义的拓展 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:model:export')")
    @OperateLog(type = EXPORT)
    public void exportTreeNodeBindExcel(@Valid TreeNodeBindExportReqVO exportReqVO,
                                        HttpServletResponse response) throws IOException {
        List<TreeNodeBindDO> list = treeNodeBindService.getTreeNodeBindList(exportReqVO);
        // 导出 Excel
        List<TreeNodeBindExcelVO> datas = TreeNodeBindConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "Bpm 流程定义的拓展.xls", "数据", TreeNodeBindExcelVO.class, datas);
    }

}
