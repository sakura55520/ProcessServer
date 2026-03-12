package com.cczn.pms.module.bpm.controller.admin.otherprocess;

import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.BpmDeviceCheckBatchDeleteVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.UpdateDisplayVO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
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
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

import com.cczn.pms.module.bpm.controller.admin.otherprocess.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.otherprocess.OtherProcessDO;
import com.cczn.pms.module.bpm.convert.otherprocess.OtherProcessConvert;
import com.cczn.pms.module.bpm.service.otherprocess.OtherProcessService;

@Tag(name = "管理后台 - 其他流程")
@RestController
@RequestMapping("/bpm/other-process")
@Validated
public class OtherProcessController {

    @Resource
    private OtherProcessService otherProcessService;

    @PostMapping("/create")
    @Operation(summary = "创建其他流程")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:create')")
    public CommonResult<Long> createOtherProcess(@Valid @RequestBody OtherProcessCreateReqVO createReqVO) {
        return success(otherProcessService.createOtherProcess(getLoginUserId(),createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新其他流程")
    @PreAuthorize("@ss.hasPermission('bpm:other-process:update')")
    public CommonResult<Boolean> updateOtherProcess(@Valid @RequestBody OtherProcessUpdateReqVO updateReqVO) {
        otherProcessService.updateOtherProcess(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除其他流程")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:other-process:delete')")
    public CommonResult<Boolean> deleteOtherProcess(@Valid @RequestBody BpmDeviceCheckBatchDeleteVO vo) {
        for (Long id : vo.getIdList()) {
            otherProcessService.deleteOtherProcess(id,vo.getBatchFlag());
        }
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得其他流程")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:other-process:query')")
    public CommonResult<OtherProcessRespVO> getOtherProcess(@RequestParam("id") Long id) {
        OtherProcessDO otherProcess = otherProcessService.getOtherProcess(id);
        return success(OtherProcessConvert.INSTANCE.convert(otherProcess));
    }

    @GetMapping("/list")
    @Operation(summary = "获得其他流程列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('bpm:other-process:query')")
    public CommonResult<List<OtherProcessRespVO>> getOtherProcessList(@RequestParam("ids") Collection<Long> ids) {
        List<OtherProcessDO> list = otherProcessService.getOtherProcessList(ids);
        return success(OtherProcessConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出其他流程 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:other-process:export')")
    @OperateLog(type = EXPORT)
    public void exportOtherProcessExcel(@Valid OtherProcessExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<OtherProcessDO> list = otherProcessService.getOtherProcessList(exportReqVO);
        // 导出 Excel
        List<OtherProcessExcelVO> datas = OtherProcessConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "其他流程.xls", "数据", OtherProcessExcelVO.class, datas);
    }

    @GetMapping("/count")
    @Operation(summary = "获得其他流程数量")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<OtherCountVO>> getOtherCount(@Valid OtherProcessPageReqVO pageVO) {
        List<OtherCountVO> countResult = otherProcessService.getAppOtherMyCount(getLoginUserId(), pageVO);
        return success(countResult);
    }

    @GetMapping("/page")
    @Operation(summary = "获取其他流程分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<OtherRespVO>> getOtherPage(@Valid OtherProcessPageReqVO pageVO) {
        PageResult<OtherRespVO> countResult = otherProcessService.getOtherPage(getLoginUserId(), pageVO);
        return success(countResult);
    }

    @PostMapping("/display")
    @Operation(summary = "是否展示修改")
    public CommonResult<Boolean> updateDisplay(@Valid @RequestBody UpdateDisplayVO vo) {
        return success(otherProcessService.updateDisplay(vo.getIds(),vo.getDisplayFlag()));
    }

    @GetMapping("/getTaskTime")
    @Operation(summary = "获取节点时间")
    public CommonResult<List<TaskTimeConsumeDO>> getTaskTime(@RequestParam("id") Long id) {
        return success(otherProcessService.getTaskTime(id));
    }
    @PostMapping("/updateTime")
    @Operation(summary = "更新工单时间")
    public CommonResult<Boolean> updateTime(@RequestBody List<TaskTimeConsumeDO> list) {
        return success(otherProcessService.updateTime(list));
    }
}
