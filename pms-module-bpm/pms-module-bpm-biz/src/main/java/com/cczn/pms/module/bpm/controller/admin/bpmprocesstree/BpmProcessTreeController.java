package com.cczn.pms.module.bpm.controller.admin.bpmprocesstree;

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

import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.convert.bpmprocesstree.BpmProcessTreeConvert;
import com.cczn.pms.module.bpm.service.bpmprocesstree.BpmProcessTreeService;

@Tag(name = "管理后台 - 过程分类树")
@RestController
@RequestMapping("/bpm/process-tree")
@Validated
public class BpmProcessTreeController {

    @Resource
    private BpmProcessTreeService processTreeService;

    @PostMapping("/create")
    @Operation(summary = "创建过程分类树")
    @PreAuthorize("@ss.hasPermission('bpm:process-tree:create')")
    public CommonResult<Long> createProcessTree(@Valid @RequestBody BpmProcessTreeCreateReqVO createReqVO) {
        return success(processTreeService.createProcessTree(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新过程分类树")
    @PreAuthorize("@ss.hasPermission('bpm:process-tree:update')")
    public CommonResult<Boolean> updateProcessTree(@Valid @RequestBody BpmProcessTreeUpdateReqVO updateReqVO) {
        processTreeService.updateProcessTree(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除过程分类树")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:process-tree:delete')")
    public CommonResult<Boolean> deleteProcessTree(@RequestParam("id") Long id) {
        processTreeService.deleteProcessTree(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得过程分类树")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:process-tree:query')")
    public CommonResult<BpmProcessTreeRespVO> getProcessTree(@RequestParam("id") Long id) {
        BpmProcessTreeDO processTree = processTreeService.getProcessTree(id);
        return success(BpmProcessTreeConvert.INSTANCE.convert(processTree));
    }

    @GetMapping("/list")
    @Operation(summary = "获得过程分类树列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:process-tree:query')")
    public CommonResult<List<BpmProcessTreeRespVO>> getProcessTreeList(@RequestParam("ids") Collection<Long> ids) {
        List<BpmProcessTreeDO> list = processTreeService.getProcessTreeList(ids);
        return success(BpmProcessTreeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/repair/list")
    @Operation(summary = "获得维修过程分类树列表")
    public CommonResult<List<BpmProcessTreeRespVO>> getProcessRepairTreeList() {
        BpmProcessTreeExportReqVO exportReqVO = new BpmProcessTreeExportReqVO();
        exportReqVO.setDictType("process_repair_type");
        List<BpmProcessTreeDO> processTree = processTreeService.getAppProcessTreeList(exportReqVO);
        return success(BpmProcessTreeConvert.INSTANCE.convertList(processTree));
    }

    @GetMapping("/check/list")
    @Operation(summary = "获得点检过程分类树列表")
    public CommonResult<List<BpmProcessTreeRespVO>> getProcessCheckTreeList() {
        BpmProcessTreeExportReqVO exportReqVO = new BpmProcessTreeExportReqVO();
        exportReqVO.setDictType("process_check_type");
        List<BpmProcessTreeDO> processTree =
                processTreeService.getAppProcessTreeList(exportReqVO);
        return success(BpmProcessTreeConvert.INSTANCE.convertList(processTree));
    }

    @GetMapping("/all")
    @Operation(summary = "获得过程分类树")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:process-tree:query')")
    public CommonResult<List<BpmProcessTreeRespVO>> getProcessTreeAll() {
        List<BpmProcessTreeDO> processTree = processTreeService.getProcessAll();
        return success(BpmProcessTreeConvert.INSTANCE.convertList(processTree));
    }

    @GetMapping("/page")
    @Operation(summary = "获得过程分类树分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-tree:query')")
    public CommonResult<PageResult<BpmProcessTreeRespVO>> getProcessTreePage(@Valid BpmProcessTreePageReqVO pageVO) {
        PageResult<BpmProcessTreeDO> pageResult = processTreeService.getProcessTreePage(pageVO);
        return success(BpmProcessTreeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出过程分类树 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:process-tree:export')")
    @OperateLog(type = EXPORT)
    public void exportProcessTreeExcel(@Valid BpmProcessTreeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<BpmProcessTreeDO> list = processTreeService.getProcessTreeList(exportReqVO);
        // 导出 Excel
        List<BpmProcessTreeExcelVO> datas = BpmProcessTreeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "过程分类树.xls", "数据", BpmProcessTreeExcelVO.class, datas);
    }

    @GetMapping("/other/list")
    @Operation(summary = "获得其他过程分类树列表")
    public CommonResult<List<BpmProcessTreeRespVO>> getProcessOtherTreeList() {
        List<BpmProcessTreeDO> processTree = processTreeService.getProcessOtherTreeList();
        return success(BpmProcessTreeConvert.INSTANCE.convertList(processTree));
    }

}
