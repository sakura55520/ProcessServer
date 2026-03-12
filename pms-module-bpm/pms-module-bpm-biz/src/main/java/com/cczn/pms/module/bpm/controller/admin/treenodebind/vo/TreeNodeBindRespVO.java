package com.cczn.pms.module.bpm.controller.admin.treenodebind.vo;

import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageItemRespVO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Schema(description = "管理后台 - Bpm 流程定义的拓展 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TreeNodeBindRespVO extends TreeNodeBindBaseVO {

    @Schema(
            description = "编号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "31404"
    )
    private Long id;

    @Schema(
            description = "创建时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDateTime createTime;

    private BpmModelPageItemRespVO model;

    /**
     * 流程模型的编号
     */
    private String modelId;

    //当时吃饱了撑得设计了两个参数，现在要两个都填充
    private List<TreeNodeBindModuleRelationDO> eqps;
}
