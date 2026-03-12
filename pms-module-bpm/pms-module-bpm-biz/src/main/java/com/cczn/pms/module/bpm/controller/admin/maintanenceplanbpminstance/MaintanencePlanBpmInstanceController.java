package com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance;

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

import com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance.MaintanencePlanBpmInstanceDO;
import com.cczn.pms.module.bpm.convert.maintanenceplanbpminstance.MaintanencePlanBpmInstanceConvert;
import com.cczn.pms.module.bpm.service.maintanenceplanbpminstance.MaintanencePlanBpmInstanceService;

@Tag(name = "管理后台 - 保养计划-流程实例关联")
@RestController
@RequestMapping("/bpm/maintanence-plan-bpm-instance")
@Validated
public class MaintanencePlanBpmInstanceController {

    @Resource
    private MaintanencePlanBpmInstanceService maintanencePlanBpmInstanceService;

    @PostMapping("/create")
    @Operation(summary = "创建保养计划-流程实例关联")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-bpm-instance:create')")
    public CommonResult<Long> createMaintanencePlanBpmInstance(@Valid @RequestBody MaintanencePlanBpmInstanceCreateReqVO createReqVO) {
        return success(maintanencePlanBpmInstanceService.createMaintanencePlanBpmInstance(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新保养计划-流程实例关联")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-bpm-instance:update')")
    public CommonResult<Boolean> updateMaintanencePlanBpmInstance(@Valid @RequestBody MaintanencePlanBpmInstanceUpdateReqVO updateReqVO) {
        maintanencePlanBpmInstanceService.updateMaintanencePlanBpmInstance(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除保养计划-流程实例关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-bpm-instance:delete')")
    public CommonResult<Boolean> deleteMaintanencePlanBpmInstance(@RequestParam("id") Long id) {
        maintanencePlanBpmInstanceService.deleteMaintanencePlanBpmInstance(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得保养计划-流程实例关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-bpm-instance:query')")
    public CommonResult<MaintanencePlanBpmInstanceRespVO> getMaintanencePlanBpmInstance(@RequestParam("id") Long id) {
        MaintanencePlanBpmInstanceDO maintanencePlanBpmInstance = maintanencePlanBpmInstanceService.getMaintanencePlanBpmInstance(id);
        return success(MaintanencePlanBpmInstanceConvert.INSTANCE.convert(maintanencePlanBpmInstance));
    }

    @GetMapping("/list")
    @Operation(summary = "获得保养计划-流程实例关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-bpm-instance:query')")
    public CommonResult<List<MaintanencePlanBpmInstanceRespVO>> getMaintanencePlanBpmInstanceList(@RequestParam("ids") Collection<Long> ids) {
        List<MaintanencePlanBpmInstanceDO> list = maintanencePlanBpmInstanceService.getMaintanencePlanBpmInstanceList(ids);
        return success(MaintanencePlanBpmInstanceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得保养计划-流程实例关联分页")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-bpm-instance:query')")
    public CommonResult<PageResult<MaintanencePlanBpmInstanceRespVO>> getMaintanencePlanBpmInstancePage(@Valid MaintanencePlanBpmInstancePageReqVO pageVO) {
        PageResult<MaintanencePlanBpmInstanceDO> pageResult = maintanencePlanBpmInstanceService.getMaintanencePlanBpmInstancePage(pageVO);
        return success(MaintanencePlanBpmInstanceConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出保养计划-流程实例关联 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-bpm-instance:export')")
    @OperateLog(type = EXPORT)
    public void exportMaintanencePlanBpmInstanceExcel(@Valid MaintanencePlanBpmInstanceExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<MaintanencePlanBpmInstanceDO> list = maintanencePlanBpmInstanceService.getMaintanencePlanBpmInstanceList(exportReqVO);
        // 导出 Excel
        List<MaintanencePlanBpmInstanceExcelVO> datas = MaintanencePlanBpmInstanceConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "保养计划-流程实例关联.xls", "数据", MaintanencePlanBpmInstanceExcelVO.class, datas);
    }

}
