package com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate;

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

import com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanoperate.MaintanencePlanOperateDO;
import com.cczn.pms.module.bpm.convert.maintanenceplanoperate.MaintanencePlanOperateConvert;
import com.cczn.pms.module.bpm.service.maintanenceplanoperate.MaintanencePlanOperateService;

@Tag(name = "管理后台 - 保养计划历史操作")
@RestController
@RequestMapping("/bpm/maintanence-plan-operate")
@Validated
public class MaintanencePlanOperateController {

    @Resource
    private MaintanencePlanOperateService maintanencePlanOperateService;

    @PostMapping("/create")
    @Operation(summary = "创建保养计划历史操作")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-operate:create')")
    public CommonResult<Long> createMaintanencePlanOperate(@Valid @RequestBody MaintanencePlanOperateCreateReqVO createReqVO) {
        return success(maintanencePlanOperateService.createMaintanencePlanOperate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新保养计划历史操作")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-operate:update')")
    public CommonResult<Boolean> updateMaintanencePlanOperate(@Valid @RequestBody MaintanencePlanOperateUpdateReqVO updateReqVO) {
        maintanencePlanOperateService.updateMaintanencePlanOperate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除保养计划历史操作")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-operate:delete')")
    public CommonResult<Boolean> deleteMaintanencePlanOperate(@RequestParam("id") Long id) {
        maintanencePlanOperateService.deleteMaintanencePlanOperate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得保养计划历史操作")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-operate:query')")
    public CommonResult<MaintanencePlanOperateRespVO> getMaintanencePlanOperate(@RequestParam("id") Long id) {
        MaintanencePlanOperateDO maintanencePlanOperate = maintanencePlanOperateService.getMaintanencePlanOperate(id);
        return success(MaintanencePlanOperateConvert.INSTANCE.convert(maintanencePlanOperate));
    }

    @GetMapping("/list")
    @Operation(summary = "获得保养计划历史操作列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-operate:query')")
    public CommonResult<List<MaintanencePlanOperateRespVO>> getMaintanencePlanOperateList(@RequestParam("ids") Collection<Long> ids) {
        List<MaintanencePlanOperateDO> list = maintanencePlanOperateService.getMaintanencePlanOperateList(ids);
        return success(MaintanencePlanOperateConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得保养计划历史操作分页")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-operate:query')")
    public CommonResult<PageResult<MaintanencePlanOperateRespVO>> getMaintanencePlanOperatePage(@Valid MaintanencePlanOperatePageReqVO pageVO) {
        PageResult<MaintanencePlanOperateDO> pageResult = maintanencePlanOperateService.getMaintanencePlanOperatePage(pageVO);
        return success(MaintanencePlanOperateConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出保养计划历史操作 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan-operate:export')")
    @OperateLog(type = EXPORT)
    public void exportMaintanencePlanOperateExcel(@Valid MaintanencePlanOperateExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<MaintanencePlanOperateDO> list = maintanencePlanOperateService.getMaintanencePlanOperateList(exportReqVO);
        // 导出 Excel
        List<MaintanencePlanOperateExcelVO> datas = MaintanencePlanOperateConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "保养计划历史操作.xls", "数据", MaintanencePlanOperateExcelVO.class, datas);
    }

}
