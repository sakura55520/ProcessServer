package com.cczn.pms.module.system.controller.admin.repair;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.*;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.service.repair.RepairService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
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
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Tag(name = "管理后台 - 备件管理")
@RestController
@RequestMapping("/system/repair")
@Validated
public class RepairController {

  @Autowired
  private RepairService repairService;

  @PostMapping("")
  @Operation(summary = "创建配件")
  @PreAuthorize("@ss.hasPermission('system:repair:create')")
  public CommonResult<Long> createRepair(@Valid @RequestBody RepairVo repairVo) {
    Long repairId = repairService.createRepair(repairVo);
    return success(repairId);
  }

  @PutMapping("/{id}")
  @Operation(summary = "更新配件")
  @PreAuthorize("@ss.hasPermission('system:repair:update')")
  public CommonResult<Long> updateRepair(@PathVariable Long id, @Valid @RequestBody RepairVo repairVo) {
    Long repairId = repairService.updateRepair(id, repairVo);
    return success(repairId);
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "删除配件")
  @PreAuthorize("@ss.hasPermission('system:repair:delete')")
  public CommonResult<Boolean> deleteRepair(@PathVariable Long id) {
    repairService.deleteRepair(id);
    return success(true);
  }

  @GetMapping("")
  @Operation(summary = "获取备件列表")
  @PreAuthorize("@ss.hasPermission('system:repair:query')")
  public CommonResult<PageResult<RepairPageRespVo>> getPageRepair(
      @RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
      @RequestParam(value = "pageSize", defaultValue = "20") int pageSize,
      @RequestParam(value = "repairName", required = false) String repairName,
      @RequestParam(value = "repairNumber", required = false) String repairNumber,
      @RequestParam(value = "repairModel", required = false) String repairModel) {

    RepairPageReqVo repairPageReqVo = new RepairPageReqVo();
    repairPageReqVo.setRepairName(repairName);
    repairPageReqVo.setRepairNumber(repairNumber);
    repairPageReqVo.setRepairModel(repairModel);
    repairPageReqVo.setPageNo(pageNo);
    repairPageReqVo.setPageSize(pageSize);

    return success(repairService.getRepairPage(repairPageReqVo));
  }

  @GetMapping("/list")
  @Operation(summary = "获取备件列表 不携带关联信息")
  @PreAuthorize("@ss.hasPermission('system:repair:query')")
  public CommonResult<List<RepairDO>> getListRepair() {
    return success(repairService.getListRepair());
  }

  @GetMapping("/{repairNumber}/detail")
  @Operation(summary = "获取备件列表")
  public CommonResult<RepairInfoVo> getPageRepair(@PathVariable String repairNumber) {

    RepairReqVo repairReqVo = new RepairReqVo();
    repairReqVo.setRepairNumber(repairNumber);

    return success(repairService.getRepairInfoVo(repairReqVo));

  }

  @GetMapping("/export")
  @Operation(summary = "导出备件")
  @PreAuthorize("@ss.hasPermission('system:repair:export')")
  @OperateLog(type = EXPORT)
  public void exportEqpList(@Validated RepairReqVo reqVO,
                            HttpServletResponse response) throws IOException {
    List<RepairExcelVO> repairExcelList = repairService.getRepairExcelList(reqVO);
    // 输出
    ExcelUtils.write(response, "备件数据.xls", "备件列表", RepairExcelVO.class, repairExcelList);
  }

  @GetMapping("/exportTemplate")
  @Operation(summary = "导出备件模板")
  @PreAuthorize("@ss.hasPermission('system:repair:export')")
  @OperateLog(type = EXPORT)
  public void exportTemplate(HttpServletResponse response) throws IOException {
    RepairExcelVO template = new RepairExcelVO("备件名", "备件编号", "备件类型（金属备件/机械零件..）", "一/二/三级备件", "PN-v1.10", Boolean.TRUE, "备件生产厂家", "代替备件名1,代替备件名2", "设备1出厂编号,设备2出厂编号", "1", "年", 50, "个");
    List<RepairExcelVO> repairExcelList = Collections.singletonList(template);
    // 输出
    ExcelUtils.write(response, "备件数据模板(导入用).xls", "备件列表", RepairExcelVO.class, repairExcelList);
  }

  @PostMapping("/import")
  @Operation(summary = "导入备件")
  @Parameters(
          {
                  @Parameter(
                          name = "file",
                          description = "Excel 文件",
                          required = true
                  ),
                  @Parameter(
                          name = "updateSupport",
                          description = "是否支持更新，默认为 false",
                          example = "true"
                  )
          }
  )
  @PreAuthorize("@ss.hasPermission('system:eqp:import')")
  public CommonResult<RepairExcelRespVO> importExcel(@RequestParam("file") MultipartFile file,
                                           @RequestParam(
                                                   value = "updateSupport",
                                                   required = false,
                                                   defaultValue = "false"
                                           ) Boolean updateSupport) throws Exception {


    List<RepairExcelVO> importRepairs = ExcelUtils.read(file, RepairExcelVO.class);
    return success(repairService.importRepairList(importRepairs, updateSupport));
  }
}
