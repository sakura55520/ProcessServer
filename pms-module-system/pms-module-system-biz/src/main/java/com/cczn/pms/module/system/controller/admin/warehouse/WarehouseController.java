package com.cczn.pms.module.system.controller.admin.warehouse;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseChildrenTreesVO;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseReqVo;
import com.cczn.pms.module.system.service.warehouse.WarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "管理后台 - 仓库管理")
@RestController
@RequestMapping("/system/warehouse")
@Validated
public class WarehouseController {

  @Autowired
  private WarehouseService warehouseService;

  @PostMapping("")
  @Operation(summary = "创建仓库节点")
  @PreAuthorize("@ss.hasPermission('system:warehouse:create')")
  public CommonResult<Long> warehouseAdd(@Validated @RequestBody WarehouseReqVo warehouseReqVo) {

    Long warehouserId = warehouseService.addWarehouseNode(warehouseReqVo);
    return success(warehouserId);

  }

  @PutMapping("/{id}")
  @Operation(summary = "更新仓库节点")
  @PreAuthorize("@ss.hasPermission('system:warehouse:update')")
  public CommonResult<Long> treeModelUpdate(@PathVariable Long id,@Validated @RequestBody WarehouseReqVo warehouseReqVo) {

    Long warehouserId = warehouseService.updateWarehouseNode(id, warehouseReqVo);

    return success(warehouserId);

  }

  @DeleteMapping("/{id}")
  @Operation(summary = "删除工厂节点")
  @PreAuthorize("@ss.hasPermission('system:warehouse:delete')")
  public CommonResult<Boolean> deleteFactory(@PathVariable Long id) {
    warehouseService.deleteWarehouseNode(id);
    return success(true);
  }

  @GetMapping("")
  @Operation(summary = "仓库模型节点")
  public CommonResult<List<WarehouseChildrenTreesVO>> getFactoryTree() {
    return success(warehouseService.queryWarehouseTree());
  }

}
