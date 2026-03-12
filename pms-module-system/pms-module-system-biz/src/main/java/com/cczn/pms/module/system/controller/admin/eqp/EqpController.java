package com.cczn.pms.module.system.controller.admin.eqp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpCard.EqpCardVO;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.*;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleRepairIdVO;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleRepairSimpleVO;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.ModuleRepairVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.toMes.EqpStatusVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.toMes.LogicStatusVo;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.service.eqp.EqpService;
import com.jayway.jsonpath.JsonPath;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.framework.common.pojo.CommonResult.error;
import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.JSON_READ_ERROR;

@Tag(name = "管理后台 - 设备管理")
@RestController
@RequestMapping("/system/eqp")
@Validated
public class EqpController {

    @Autowired
    private EqpService eqpService;

    @PostMapping("")
    @Operation(summary = "创建设备")
    @PreAuthorize("@ss.hasPermission('system:eqp:create')")
    public CommonResult<Long> createEqp(@Valid @RequestBody EqpReqVo eqpReqVo) {
        Long eqpId = eqpService.createEqp(eqpReqVo);
        return success(eqpId);
    }

    @PutMapping("")
    @Operation(summary = "更新设备")
    @PreAuthorize("@ss.hasPermission('system:eqp:update')")
    public CommonResult<Long> updateEqp(@Valid @RequestBody EqpReqVo eqpReqVo) {
        Long eqpId = eqpService.updateEqp(eqpReqVo);
        ;
        return success(eqpId);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除设备")
    @PreAuthorize("@ss.hasPermission('system:eqp:delete')")
    public CommonResult<Boolean> deleteEqp(@PathVariable Long id) {
        eqpService.deleteEqp(id);
        return success(true);
    }

    @GetMapping("/devices")
    @Operation(summary = "通过tree节点获取设备列表")
    @PreAuthorize("@ss.hasPermission('system:eqp:query')")
    public CommonResult<PageResult<EqpPageItemRespVo>> getDevices(@RequestParam(
            value = "treeIds",
            required = false
    ) Long[] treeIds,
                                                                  @RequestParam(
                                                                          value = "pageNo",
                                                                          defaultValue = "1"
                                                                  ) int pageNo,
                                                                  @RequestParam(
                                                                          value = "pageSize",
                                                                          defaultValue = "20"
                                                                  ) int pageSize,
                                                                  @RequestParam(
                                                                          value = "eqpName",
                                                                          required = false
                                                                  ) String eqpName,
                                                                  @RequestParam(
                                                                          value = "eqpNumber",
                                                                          required = false
                                                                  ) String eqpNumber,
                                                                  @RequestParam(
                                                                          value = "status",
                                                                          required = false
                                                                  ) List<String> status) {

        EqpPageReqVo eqpPageReqVo = new EqpPageReqVo();
        eqpPageReqVo.setEqpName(eqpName);
        eqpPageReqVo.setEqpNumber(eqpNumber);
        if (treeIds != null && treeIds.length > 0) {
            eqpPageReqVo.setTreeId(Arrays.asList(treeIds));
        }
        eqpPageReqVo.setPageNo(pageNo);
        eqpPageReqVo.setPageSize(pageSize);
        if (CollUtil.isNotEmpty(status)){
            eqpPageReqVo.setStatus(status);
        }
        return success(eqpService.getDevices(eqpPageReqVo));
    }


    @GetMapping("/{id}/detail")
    @Operation(summary = "通过tree节点获取设备列表")
    @PreAuthorize("@ss.hasPermission('system:eqp:query')")
    public CommonResult<EqpPageItemRespVo> getDevicesByRestful(@PathVariable Long id) {

        EqpReqVo eqpReqVo = new EqpReqVo();
        eqpReqVo.setId(id);

        return success(eqpService.getDeviceItem(eqpReqVo));
    }

    @GetMapping("/detail")
    @Operation(summary = "通过tree节点获取设备列表")
    public CommonResult<EqpPageItemRespVo> getDevices(@RequestParam Long id) {

        EqpReqVo eqpReqVo = new EqpReqVo();
        eqpReqVo.setId(id);

        return success(eqpService.getDeviceItem(eqpReqVo));
    }

    @GetMapping("/export")
    @Operation(summary = "导出设备")
    @PreAuthorize("@ss.hasPermission('system:eqp:export')")
    @OperateLog(type = EXPORT)
    public void exportEqpList(@Validated EqpExportReqVo reqVO,
                              HttpServletResponse response) throws IOException {
        List<EqpExcelVO> eqpExcelList = eqpService.getEqpExcelList(reqVO);
        // 输出
        ExcelUtils.write(response, "设备数据.xls", "设备列表", EqpExcelVO.class, eqpExcelList);
    }

    @GetMapping("/exportTemplate")
    @Operation(summary = "导出设备模板")
    @PreAuthorize("@ss.hasPermission('system:eqp:export')")
    @OperateLog(type = EXPORT)
    public void exportTemplate(HttpServletResponse response) throws IOException {
        EqpExcelVO template = new EqpExcelVO("B01", "设备名","单线切割机", "LK450S2-V1.11-HQ", "2-244", "晶片加工部", "四车间", "上海颐洲机械设备", LocalDateTime.now(), 8, "年", "备注1", "出厂编号", "长晶", "A", "是", "开启",LocalDateTime.now(),LocalDateTime.now());
        List<EqpExcelVO> eqpExcelList = Collections.singletonList(template);
        // 输出
        ExcelUtils.write(response, "设备数据模板(导入用).xls", "设备列表", EqpExcelVO.class, eqpExcelList);
    }

    @PostMapping("/import")
    @Operation(summary = "导入设备")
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
    public CommonResult<EqpExcelRespVO> importExcel(@RequestParam("file") MultipartFile file,
                                                    @RequestParam(
                                                            value = "updateSupport",
                                                            required = false,
                                                            defaultValue = "false"
                                                    ) Boolean updateSupport, @RequestParam Long treeId) throws Exception {


        List<EqpExcelVO> importEqps = ExcelUtils.read(file, EqpExcelVO.class);
        return success(eqpService.importEqpList(importEqps, updateSupport, treeId));
    }

    @PostMapping("/batchsavesop")
    @Operation(summary = "批量保存sop文档")
    public CommonResult<Boolean> uploadSop(@RequestBody EqpSopVO eqpReqVo) {
        return success(eqpService.uploadSop(eqpReqVo));
    }

    @GetMapping("/getsop")
    @Operation(summary = "通过设备id与文档类型获取文档")
    public CommonResult<List<EqpFileInfoVo>> getSop(@RequestParam Long eqpId, @RequestParam String sopType) {
        return success(eqpService.getSop(eqpId, sopType));
    }

    @PostMapping("/detail-byname")
    @Operation(summary = "通过设备编号，使用部门获取设备")
    public CommonResult<EqpInfoVo> getDevices(@RequestBody EqpJsonVo vo) {
        String eqpJson = vo.getEqpJson();
        EqpReqVo eqpReqVo = new EqpReqVo();
        // 直接从json中解析出name字段
        try {
            String eqpNumber = JsonPath.read(eqpJson, "$.eqpNumber");
            String department = JsonPath.read(eqpJson, "$.department");
            eqpReqVo.setEqpNumber(eqpNumber);
            eqpReqVo.setDepartment(department);
        } catch (Exception e) {
            // 直接抛异常
            throw exception(JSON_READ_ERROR);
        }
        return success(eqpService.getDeviceItemByName(eqpReqVo));
    }

    @GetMapping("/getEqpsByDepartment")
    @Operation(summary = "获得设备部门")
    @PreAuthorize("@ss.hasPermission('system:eqp:query')")
    public CommonResult<Map<String, List<EqpDO>>> getEqpsByDepartment() {
        Map<String, List<EqpDO>> eqps =
                eqpService.getEqpsByDepartment();
        return success(eqps);
    }

    @GetMapping("/getKeySpare")
    @Operation(summary = "根据所有组件获取所有关键备件")
    @PreAuthorize("@ss.hasPermission('system:eqp:query')")
    public CommonResult<List<EqpModuleRepairSimpleVO>> getKeySpare(@RequestParam(required = false) Long eqpId) {
        List<EqpModuleRepairSimpleVO> eqps = eqpService.getKeySpare(eqpId);
        return success(eqps);
    }

    @GetMapping("/getKeySpareAndRepairId")
    @Operation(summary = "根据所有组件获取所有关键备件")
    @PreAuthorize("@ss.hasPermission('system:eqp:query')")
    public CommonResult<List<EqpModuleRepairIdVO>> getKeySpareAndRepairId(@RequestParam(required = false) Long eqpId) {
        List<EqpModuleRepairIdVO> eqps = eqpService.getKeySpareAndRepairId(eqpId);
        return success(eqps);
    }

    @GetMapping("/changeStatus")
    @PermitAll
    @Operation(summary = "根据设备名，逻辑更新状态")
    public CommonResult<Boolean> changeStatus(@RequestParam String eqpNumber, @RequestParam String logic) {
        try {
            return success(eqpService.changeStatus(eqpNumber, logic));
        }catch (Exception e){
            return error(500,e.getMessage());
        }
    }

    @GetMapping("/getAllStatus")
    @Operation(summary = "获取所有模板的状态")
    public CommonResult<Set<String>> getAllStatus() {
        return success(eqpService.getAllStatus());
    }

    @GetMapping("/getStatusLogicList")
    @PermitAll
    @Operation(summary = "获取所有逻辑与name")
    public CommonResult<List<LogicStatusVo>> getStatusLogicList() {
        try {
            return success(eqpService.getStatusLogicList());
        }catch (Exception e){
            return error(500,e.getMessage());
        }
    }

    @GetMapping("/getEqpStatus")
    @PermitAll
    @Operation(summary = "获取单台设备状态")
    public CommonResult<List<EqpStatusVo>> getEqpStatus(@RequestParam(required = false) String eqpNumber) {
        try {
            return success(eqpService.getEqpStatus(eqpNumber));
        }catch (Exception e){
            return error(500,e.getMessage());
        }
    }


    @GetMapping("/getCardConfig")
    @Operation(summary = "获取所有设备卡配置")
    public CommonResult<List<EqpCardVO>> getCardConfig() {
        return success(eqpService.getEqpCardConfig());
    }

    @PostMapping("/updateCardConfig")
    @Operation(summary = "更新设备卡片配置")
    public CommonResult<Boolean> updateCardConfig(@RequestBody List<EqpCardVO> list) {
        return success(eqpService.updateCardConfig(list));
    }

    @GetMapping("/getEqpSimpleList")
    @Operation(summary = "对外 获取设备列表基本信息")
    public CommonResult<List<EqpOuterVO>> getEqpSimpleList() {
        return success(eqpService.getEqpSimpleList());
    }
}
