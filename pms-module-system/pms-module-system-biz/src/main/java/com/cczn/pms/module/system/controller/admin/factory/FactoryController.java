package com.cczn.pms.module.system.controller.admin.factory;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

import com.cczn.pms.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.module.system.controller.admin.factory.vo.FactoryChildrenTreesVO;
import com.cczn.pms.module.system.controller.admin.factory.vo.FactoryReqVo;
import com.cczn.pms.module.system.service.factory.FactoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.ArrayList;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "管理后台 - 工厂管理")
@RestController
@RequestMapping("/system/factory")
@Validated
public class FactoryController {

  @Autowired
  private FactoryService factoryService;

  @PostMapping("")
  @Operation(summary = "创建工厂节点")
  @PreAuthorize("@ss.hasPermission('system:factory:create')")
  public CommonResult<Long> create(@Validated @RequestBody FactoryReqVo factoryReqVo) {

      return success(factoryService.addFactoryNode(factoryReqVo));

  }

  @PutMapping("/{factoryId}")
  @Operation(summary = "更新工厂节点")
  @PreAuthorize("@ss.hasPermission('system:factory:update')")
  public CommonResult<Long> update(@PathVariable Long factoryId, @Validated @RequestBody FactoryReqVo factoryReqVo) {

    if (factoryId <= 0) {
      return CommonResult.error(GlobalErrorCodeConstants.BAD_REQUEST.getCode(),"无效的工厂节点ID.");
    }

    return success(factoryService.updateFactoryNode(factoryId, factoryReqVo));

  }

  @DeleteMapping("/{id}")
  @Operation(summary = "删除工厂节点")
  @PreAuthorize("@ss.hasPermission('system:factory:delete')")
  public CommonResult<Boolean> deleteFactory(@PathVariable Long id) {

    if (id <= 0) {
      return CommonResult.error(GlobalErrorCodeConstants.BAD_REQUEST.getCode(),"无效的工厂节点ID.");
    }

    factoryService.deleteFactoryNode(id);

    return success(true);
  }

  @GetMapping("")
  @Operation(summary = "工厂模型节点")
  public CommonResult<List<FactoryChildrenTreesVO>> getFactoryTree() {
    List<FactoryChildrenTreesVO> respVOS = new ArrayList<>();
    return success(factoryService.queryFactoryTreeModel());
  }

  @GetMapping("/eqp")
  @Operation(summary = "工厂模型下,设备下所有节点")
  public CommonResult<List<FactoryChildrenTreesVO>> getFactoryNodeTree(@RequestParam int type) {
    return success(factoryService.queryFactoryIncludeEqpTree(type));
  }

}
