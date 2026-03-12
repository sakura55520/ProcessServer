package com.cczn.pms.module.bpm.controller.admin.definition;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.io.IoUtils;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.*;
import com.cczn.pms.module.bpm.convert.definition.BpmModelConvert;
import com.cczn.pms.module.bpm.service.definition.BpmModelService;
import com.cczn.pms.module.bpm.service.definition.ModelBatchServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import javax.annotation.Resource;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 流程模型")
@RestController
@RequestMapping("/bpm/model")
@Validated
public class BpmModelController {

    @Resource
    private BpmModelService modelService;

    @Resource
    private ModelBatchServiceImpl modelBatchService;

    @GetMapping("/page")
    @Operation(summary = "获得模型分页")
    public CommonResult<PageResult<BpmModelPageItemRespVO>> getModelPage(BpmModelPageReqVO pageVO) {
        return success(modelService.getModelPage(pageVO));
    }

    @GetMapping("/simplePage")
    @Operation(summary = "获得模型分页")
    public CommonResult<PageResult<BpmModelPageItemRespVO>> getModelSimplePage(BpmModelPageReqVO pageVO) {
        return success(modelService.getModelSimplePage(pageVO));
    }

    @GetMapping("/simpleList")
    @Operation(summary = "获得模型列表")
    public CommonResult<List<BpmModelPageItemRespVO>> simpleList(BpmModelPageReqVO pageVO) {
        return success(modelService.simpleList(pageVO));
    }

    @GetMapping("/app/list")
    @Operation(summary = "获得app端除去禁用的模型")
    public CommonResult<PageResult<BpmModelPageItemRespVO>> getModelAppList(BpmModelPageReqVO pageVO) {
        return success(modelService.getModelAppList(pageVO));
    }

    @GetMapping("/get")
    @Operation(summary = "获得模型")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('bpm:model:query')")
    public CommonResult<BpmModelRespVO> getModel(@RequestParam(value = "id") String id) {
        BpmModelRespVO model = modelService.getModel(id);
        return success(model);
    }

    @GetMapping("/get/eqp")
    @Operation(summary = "获得模型下设备")
    @Parameter(
        name = "id",
        description = "编号",
        required = true,
        example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('bpm:model:query')")
    public CommonResult<BpmModelPageItemRespVO> getItemModel(@RequestParam(value = "id", required = false) String id) {

        if (id == null){
            return success(new BpmModelPageItemRespVO());
        }

        BpmModelPageItemRespVO model = modelService.getItemModel(id,null);

        return success(model);
    }


    @PostMapping("/create")
    @Operation(summary = "新建模型")
    @PreAuthorize("@ss.hasPermission('bpm:model:create')")
    public CommonResult<String> createModel(@Valid @RequestBody BpmModelCreateReqVO createRetVO) {
        return success(modelService.createModel(createRetVO, null));
    }

    @PutMapping("/update")
    @Operation(summary = "修改模型")
    @PreAuthorize("@ss.hasPermission('bpm:model:update')")
    public CommonResult<Boolean> updateModel(@Valid @RequestBody BpmModelUpdateReqVO modelVO) {
        modelService.updateModel(modelVO);
        return success(true);
    }

    @PostMapping("/import")
    @Operation(summary = "导入模型")
    @PreAuthorize("@ss.hasPermission('bpm:model:import')")
    public CommonResult<String> importModel(@Valid BpmModeImportReqVO importReqVO) throws IOException {
        BpmModelCreateReqVO createReqVO = BpmModelConvert.INSTANCE.convert(importReqVO);
        // 读取文件
        String bpmnXml = IoUtils.readUtf8(importReqVO.getBpmnFile().getInputStream(), false);
        return success(modelService.createModel(createReqVO, bpmnXml));
    }

    @PostMapping("/deploy")
    @Operation(summary = "部署模型")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('bpm:model:deploy')")
    public CommonResult<Boolean> deployModel(@RequestParam("id") String id) {
        modelService.deployModel(id);
        return success(true);
    }

    @PutMapping("/update-state")
    @Operation(
            summary = "修改模型的状态",
            description = "实际更新的部署的流程定义的状态"
    )
    @PreAuthorize("@ss.hasPermission('bpm:model:update')")
    public CommonResult<Boolean> updateModelState(@Valid @RequestBody BpmModelUpdateStateReqVO reqVO) {
        modelService.updateModelState(reqVO.getId(), reqVO.getState());
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除模型")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('bpm:model:delete')")
    public CommonResult<Boolean> deleteModel(@RequestParam("id") String id) {
        modelService.deleteModel(id);
        return success(true);
    }

    @PostMapping("/batch-update")
    @Operation(summary = "批量修改模型")
    @PreAuthorize("@ss.hasPermission('bpm:model:update')")
    public CommonResult<BpmModelBatchUpdateRespVO> batchUpdateModel(@RequestBody BpmModelUpdateReqListVO modelListVO) {
        BpmModelBatchUpdateRespVO result = modelBatchService.batchUpdateModel(modelListVO.getModelUpdateList());
        return success(result);
    }


    @PostMapping("/batch-deploy")
    @Operation(summary = "批量发布")
    @PreAuthorize("@ss.hasPermission('bpm:model:deploy')")
    public CommonResult<BpmModelBatchUpdateRespVO> batchDeployModel(@RequestBody BpmModelUpdateReqListVO idVO) {
        BpmModelBatchUpdateRespVO result = modelBatchService.batchDeployModel(idVO.getModelUpdateList());
        return success(result);
    }

    @GetMapping("/findbyeqpidandtype")
    @Operation(summary = "根据设备id与类型找流程")
    public CommonResult<BpmModelPageItemRespVO> findbyeqpidandtype(@RequestParam String type , @RequestParam Long eqpId) {
        BpmModelPageItemRespVO result = modelService.findByEqpIdAndType(type,eqpId);
        return success(result);
    }
}
