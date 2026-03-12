package com.cczn.pms.module.system.controller.admin.knowledgetree;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.KnowledgeTreeCreateReqVO;
import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.KnowledgeTreeRespVO;
import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.KnowledgeTreeUpdateReqVO;
import com.cczn.pms.module.system.service.knowledgetree.KnowledgeTreeService;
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

@Tag(name = "管理后台 - 知识库所属树")
@RestController
@RequestMapping("/system/knowledge-tree")
@Validated
public class KnowledgeTreeController {

    @Resource
    private KnowledgeTreeService knowledgeTreeService;

    @PostMapping("/create")
    @Operation(summary = "创建知识库所属树")
    @PreAuthorize("@ss.hasPermission('system:knowledge:create')")
    public CommonResult<Long> createKnowledgeTree(@Valid @RequestBody KnowledgeTreeCreateReqVO createReqVO) {
        return success(knowledgeTreeService.createKnowledgeTree(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新知识库所属树")
    @PreAuthorize("@ss.hasPermission('system:knowledge:update')")
    public CommonResult<Boolean> updateKnowledgeTree(@Valid @RequestBody KnowledgeTreeUpdateReqVO updateReqVO) {
        knowledgeTreeService.updateKnowledgeTree(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除知识库所属树")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:knowledge:delete')")
    public CommonResult<Boolean> deleteKnowledgeTree(@RequestParam("id") Long id) {
        knowledgeTreeService.deleteKnowledgeTree(id);
        return success(true);
    }


    @GetMapping("")
    @Operation(summary = "获得知识库所属树")
    @PreAuthorize("@ss.hasPermission('system:knowledge:query')")
    public CommonResult<List<KnowledgeTreeRespVO>> getKnowledgeTree() {
        return success(knowledgeTreeService.getKnowledgeTree());
    }


}
