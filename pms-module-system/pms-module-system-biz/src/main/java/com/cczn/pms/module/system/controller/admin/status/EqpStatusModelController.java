package com.cczn.pms.module.system.controller.admin.status;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.pojo.CommonResult;
import static com.cczn.pms.framework.common.pojo.CommonResult.success;

import com.cczn.pms.module.system.controller.admin.status.vo.*;
import com.cczn.pms.module.system.service.status.EqpStatusModelService;

import java.util.List;

@Tag(name = "管理后台 - 设备状态模型")
@RestController
@RequestMapping("/system/eqp-status-model")
@Validated
public class EqpStatusModelController {

    @Resource
    private EqpStatusModelService eqpStatusModelService;

    @PostMapping("/create")
    @Operation(summary = "创建设备状态模型")
    @PreAuthorize("@ss.hasPermission('system:eqp-status-model:create')")
    public CommonResult<Long> createEqpStatusModel(@Valid @RequestBody EqpStatusModelCreateReqVO createReqVO) {
        return success(eqpStatusModelService.createEqpStatusModel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备状态模型")
    @PreAuthorize("@ss.hasPermission('system:eqp-status-model:update')")
    public CommonResult<Boolean> updateEqpStatusModel(@Valid @RequestBody EqpStatusModelUpdateReqVO updateReqVO) {
        eqpStatusModelService.updateEqpStatusModel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备状态模型")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:eqp-status-model:delete')")
    public CommonResult<Boolean> deleteEqpStatusModel(@RequestParam("id") Long id) {
        eqpStatusModelService.deleteEqpStatusModel(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备状态模型")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:eqp-status-model:query')")
    public CommonResult<EqpStatusModelRespVO> getEqpStatusModel(@RequestParam("id") Long id) {
        return success(eqpStatusModelService.getEqpStatusModel(id));
    }


    @GetMapping("/page")
    @Operation(summary = "获得设备状态模型分页")
    @PreAuthorize("@ss.hasPermission('system:eqp-status-model:query')")
    public CommonResult<PageResult<EqpStatusModelRespVO>> getEqpStatusModelPage(@Valid EqpStatusModelPageReqVO pageVO) {
        return success(eqpStatusModelService.getEqpStatusModelPage(pageVO));
    }

    @GetMapping("/getDefinition")
    @Operation(summary = "获取设备可变更的状态")
    public CommonResult<List<EqpStatusDefinitionRespVO>> getDefinition(@RequestParam Long eqpId) {
        return success(eqpStatusModelService.getDefinition(eqpId));
    }

    @PutMapping("/change")
    @Operation(summary = "更改设备状态")
    public CommonResult<Boolean> change(@RequestParam Long eqpId, @RequestParam String logic) {
        return success(eqpStatusModelService.changeStatus(eqpId,logic));
    }

}
