package com.cczn.pms.module.system.controller.admin.knowledge;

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

import com.cczn.pms.module.system.controller.admin.knowledge.vo.*;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeDO;
import com.cczn.pms.module.system.convert.knowledge.KnowledgeConvert;
import com.cczn.pms.module.system.service.knowledge.KnowledgeService;

@Tag(name = "管理后台 - 知识内容")
@RestController
@RequestMapping("/system/knowledge")
@Validated
public class KnowledgeController {

    @Resource
    private KnowledgeService knowledgeService;

    @PostMapping("/create")
    @Operation(summary = "创建知识内容")
    @PreAuthorize("@ss.hasPermission('system:knowledge:create')")
    public CommonResult<Boolean> createKnowledge(@RequestBody List<KnowledgeCreateReqVO> vo) {
        return success(knowledgeService.createKnowledge(vo));
    }

    @PutMapping("/update")
    @Operation(summary = "更新知识内容")
    @PreAuthorize("@ss.hasPermission('system:knowledge:update')")
    public CommonResult<Boolean> updateKnowledge(@Valid @RequestBody KnowledgeUpdateReqVO updateReqVO) {
        knowledgeService.updateKnowledge(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除知识内容")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:knowledge:delete')")
    public CommonResult<Boolean> deleteKnowledge(@RequestParam("id") Long id) {
        knowledgeService.deleteKnowledge(id);
        return success(true);
    }

    @PostMapping("/getByKeyWords")
    @Operation(summary = "获得知识内容")
    @PreAuthorize("@ss.hasPermission('system:knowledge:query')")
    public CommonResult<List<KnowledgeRespVO>> getKnowledge(@RequestBody KnowledgeFindVo vo) {
        List<KnowledgeDO> knowledge = knowledgeService.getKnowledge(vo.getWarehouseIds(), vo.getEqpId(), vo.getKeyWords());
        return success(KnowledgeConvert.INSTANCE.convertList(knowledge));
    }

    @GetMapping("/get")
    @Operation(summary = "主键id获得知识内容")
    @PreAuthorize("@ss.hasPermission('system:knowledge:query')")
    public CommonResult<KnowledgeRespVO> getKnowledge(@RequestParam Long knowledgeId) {
        return success(knowledgeService.getKnowledge(knowledgeId));
    }


    @GetMapping("/page")
    @Operation(summary = "获得知识内容分页")
    @PreAuthorize("@ss.hasPermission('system:knowledge:query')")
    public CommonResult<PageResult<KnowledgeRespVO>> getKnowledgePage(@Valid KnowledgePageReqVO pageVO) {
        return success(knowledgeService.getKnowledgePage(pageVO));
    }

}
