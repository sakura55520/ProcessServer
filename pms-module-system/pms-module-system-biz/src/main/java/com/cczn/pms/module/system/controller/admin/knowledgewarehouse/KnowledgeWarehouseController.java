package com.cczn.pms.module.system.controller.admin.knowledgewarehouse;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo.KnowledgeWarehouseCreateReqVO;
import com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo.KnowledgeWarehousePageReqVO;
import com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo.KnowledgeWarehouseRespVO;
import com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo.KnowledgeWarehouseUpdateReqVO;
import com.cczn.pms.module.system.convert.knowledgewarehouse.KnowledgeWarehouseConvert;
import com.cczn.pms.module.system.dal.dataobject.knowledgewarehouse.KnowledgeWarehouseDO;
import com.cczn.pms.module.system.service.knowledgewarehouse.KnowledgeWarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 知识库")
@RestController
@RequestMapping("/system/knowledge-warehouse")
@Validated
public class KnowledgeWarehouseController {

    @Resource
    private KnowledgeWarehouseService knowledgeWarehouseService;

    @PostMapping("/create")
    @Operation(summary = "创建知识库")
    @PreAuthorize("@ss.hasPermission('system:knowledge:create')")
    public CommonResult<Long> createKnowledgeWarehouse(@Valid @RequestBody KnowledgeWarehouseCreateReqVO createReqVO) {
        return success(knowledgeWarehouseService.createKnowledgeWarehouse(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新知识库")
    @PreAuthorize("@ss.hasPermission('system:knowledge:update')")
    public CommonResult<Boolean> updateKnowledgeWarehouse(@Valid @RequestBody KnowledgeWarehouseUpdateReqVO updateReqVO) {
        knowledgeWarehouseService.updateKnowledgeWarehouse(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除知识库")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:knowledge:delete')")
    public CommonResult<Boolean> deleteKnowledgeWarehouse(@RequestParam("id") Long id) {
        knowledgeWarehouseService.deleteKnowledgeWarehouse(id);
        return success(true);
    }


    @GetMapping("/listByEqpId")
    @Operation(summary = "根据设备id获取获得知识库列表")
    @PreAuthorize("@ss.hasPermission('system:knowledge:query')")
    public CommonResult<List<KnowledgeWarehouseRespVO>> getKnowledgeWarehouseList(@RequestParam(required = false) Long eqpId) {
        List<KnowledgeWarehouseDO> list = knowledgeWarehouseService.getKnowledgeWarehouseList(eqpId);
        return success(KnowledgeWarehouseConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得知识库分页")
    @PreAuthorize("@ss.hasPermission('system:knowledge:query')")
    public CommonResult<PageResult<KnowledgeWarehouseRespVO>> getKnowledgeWarehousePage(@Valid KnowledgeWarehousePageReqVO pageVO) {
        return success(knowledgeWarehouseService.getKnowledgeWarehousePage(pageVO));
    }

    @GetMapping("/changeStatus")
    @Operation(summary = "更新状态")
    @PreAuthorize("@ss.hasPermission('system:knowledge:update')")
    public CommonResult<Boolean> changeStatus(@RequestParam Long warehouseId, Integer status) {
        return success(knowledgeWarehouseService.changeStatus(warehouseId, status));
    }
}
