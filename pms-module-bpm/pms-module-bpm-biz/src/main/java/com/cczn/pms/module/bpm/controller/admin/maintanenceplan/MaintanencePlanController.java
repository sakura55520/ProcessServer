package com.cczn.pms.module.bpm.controller.admin.maintanenceplan;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.*;
import com.cczn.pms.module.bpm.convert.maintanenceplan.MaintanencePlanConvert;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanEqpDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanoperate.MaintanencePlanOperateDO;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplanoperate.MaintanencePlanOperateMapper;
import com.cczn.pms.module.bpm.service.maintanenceplan.MaintanencePlanService;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.pojo.CommonResult.error;
import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 保养计划")
@RestController
@RequestMapping("/bpm/maintanence-plan")
@Validated
public class MaintanencePlanController {

    @Resource
    private MaintanencePlanService maintanencePlanService;

    @PostMapping("/start")
    @Operation(summary = "开！始！保！养！")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:create')")
    public CommonResult<Long> startMaintanencePlan(@Valid @RequestBody MaintanencePlanStartReqVO createReqVO) {
        try {
            return success(maintanencePlanService.startMaintanence(getLoginUserId(),
                    createReqVO));
        } catch (Exception e) {
            return error(500, e.getMessage());
        }
    }

    @PostMapping("/create")
    @Operation(summary = "创建保养计划")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:create')")
    public CommonResult<Long> createMaintanencePlan(@Valid @RequestBody MaintanencePlanCreateReqVO createReqVO) {
        return success(maintanencePlanService.createMaintanencePlan(getLoginUserId(), createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新保养计划")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:update')")
    public CommonResult<Boolean> updateMaintanencePlan(@Valid @RequestBody MaintanencePlanUpdateReqVO updateReqVO) {
        maintanencePlanService.updateMaintanencePlan(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除保养计划")
    @Parameter(
            name = "id",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:delete')")
    public CommonResult<Boolean> deleteMaintanencePlan(@RequestParam("id") Long id) {
        maintanencePlanService.deleteMaintanencePlan(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得保养计划")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:query')")
    public CommonResult<MaintanencePlanEqpDO> getMaintanencePlan(@RequestParam("id") Long id) {
        MaintanencePlanEqpDO maintanencePlan = maintanencePlanService.getMaintanencePlan(id);
        return success(maintanencePlan);
    }

    @GetMapping("/getEqpsByLocation")
    @Operation(summary = "获得设备车间")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:query')")
    public CommonResult<Map<String, List<EqpDO>>> getEqpsByLocation() {
        Map<String, List<EqpDO>> eqps = maintanencePlanService.getEqpsByLocation();
        return success(eqps);
    }


    @GetMapping("/list")
    @Operation(summary = "获得保养计划列表")
    @Parameter(
            name = "ids",
            description = "编号列表",
            required = true,
            example = "1024,2048"
    )
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:query')")
    public CommonResult<List<MaintanencePlanRespVO>> getMaintanencePlanList(@RequestParam("ids") Collection<Long> ids) {
        List<MaintanencePlanDO> list = maintanencePlanService.getMaintanencePlanList(ids);
        return success(MaintanencePlanConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得保养计划分页")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:query')")
    public CommonResult<PageResult<MaintanencePlanEqpDO>> getMaintanencePlanPage(@Valid MaintanencePlanPageReqVO pageVO) {
        PageResult<MaintanencePlanEqpDO> pageResult = maintanencePlanService.getMaintanencePlanPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/types")
    @Operation(summary = "获得保养保养类型")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:query')")
    public CommonResult<List<String>> getMaintancePlanTypes() {
        List<String> pageResult = maintanencePlanService.getMaintanencePlanTypes();
        return success(pageResult);
    }

    @GetMapping("/belongs")
    @Operation(summary = "获得保养保养归属")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:query')")
    public CommonResult<List<String>> getMaintancePlanBelongs() {
        List<String> pageResult = maintanencePlanService.getMaintanencePlanBelongs();
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出保养计划 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:export')")
    @OperateLog(type = EXPORT)
    public void exportMaintanencePlanExcel(@Valid MaintanencePlanExportReqVO exportReqVO, HttpServletResponse response) throws IOException {
        List<MaintanencePlanExcelVO> list = maintanencePlanService.getMaintanencePlanList(exportReqVO);

        ExcelUtils.write(response, "保养计划.xls", "数据",
                MaintanencePlanExcelVO.class, list);
    }

    @GetMapping("/export-template-excel")
    @Operation(summary = "导出保养计划 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:export')")
    @OperateLog(type = EXPORT)
    public void exportMaintanencePlanTemplateExcel(HttpServletResponse response) throws IOException {
        List<MaintanencePlanExcelTemplateVO> list =
                maintanencePlanService.getMaintanencePlanTemplateList();

        ExcelUtils.write(response, "保养计划-模版.xls", "数据",
                MaintanencePlanExcelTemplateVO.class, list);
    }

    @PostMapping("/import")
    @Operation(summary = "导入用户")
    @Parameters(
            {@Parameter(
                    name = "file",
                    description = "Excel 文件",
                    required = true
            ), @Parameter(
                    name = "updateSupport",
                    description = "是否支持更新，默认为 false",
                    example = "true"
            )}
    )
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:import')")
    public CommonResult<MaintanencePlanImportRespVO> importExcel(@RequestParam("file") MultipartFile file, @RequestParam(
            value = "updateSupport",
            required = false,
            defaultValue = "false"
    ) Boolean updateSupport) throws Exception {
        List<MaintanencePlanExcelVO> list = ExcelUtils.read(file, MaintanencePlanExcelVO.class);
        return success(maintanencePlanService.importPlanList(getLoginUserId()
                , list, updateSupport));
    }

    @PostMapping("/approval")
    @Operation(summary = "保养计划审批")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:approval')")
    public CommonResult<Boolean> startMaintanencePlanApproval(@Valid @RequestBody BpmMaintanencePlanApprovalCreateReqVO createReqVO) {
        return success(maintanencePlanService.startMaintanencePlanApproval(getLoginUserId(), createReqVO));
    }

    @GetMapping("/total-list")
    @Operation(summary = "获得保养计划全量")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:query')")
    public CommonResult<List<MaintanencePlanEqpDO>> getMaintanencePlanTotalList(@Valid MaintanencePlanPageReqVO pageVO) {
        List<MaintanencePlanEqpDO> listResult = maintanencePlanService.getMaintanencePlanTotalList(pageVO);
        return success(listResult);
    }

    @PostMapping("/batch-create")
    @Operation(summary = "批量创建保养计划")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:create')")
    public CommonResult<MaintanencePlanBatchRespVO> batchCreateMaintanencePlan(@Valid @RequestBody MaintanenceBatchCreateReqVO createReqVO) {
        return success(maintanencePlanService.batchCreateMaintanencePlan(getLoginUserId(), createReqVO));
    }

    @PostMapping("/batch-update")
    @Operation(summary = "批量编辑保养计划")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:update')")
    public CommonResult<MaintanencePlanBatchRespVO> batchUpdateMaintanencePlan(@Valid @RequestBody MaintanenceBatchCreateReqVO updateReqVO) {
        return success(maintanencePlanService.batchUpdateMaintanencePlan(getLoginUserId(), updateReqVO));
    }

    @GetMapping("/approval-list")
    @Operation(summary = "获得需审批的保养计划")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:query')")
    public CommonResult<List<MaintanencePlanSimpleVO>> getMaintanencePlanApprovalList() {
        List<MaintanencePlanSimpleVO> listResult = maintanencePlanService.getMaintanencePlanApprovalList();
        return success(listResult);
    }

    @Resource
    private MaintanencePlanOperateMapper operateMapper;

    @GetMapping("/approval-list-byinstanceid")
    @Operation(summary = "根据工单instanceId获得本次提交审批的保养计划")
    @PreAuthorize("@ss.hasPermission('bpm:maintanence-plan:query')")
    public CommonResult<List<MaintanencePlanOperateDO>> getApprovalPlan(@RequestParam String processInstanceId) {
        return success(operateMapper.selectByProcessInstanceId(processInstanceId));
    }
}
