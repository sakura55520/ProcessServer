package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 保养计划 Excel VO
 *
 * @author 管理员
 */
@Data
public class MaintanencePlanImportRespVO {

    @Schema(
            description = "创建成功的保养计划列表",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private List<MaintanencePlanImportRowVO> createPlans;

    @Schema(
            description = "更新成功的保养计划列表",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private List<MaintanencePlanImportRowVO> updatePlans;

    @Schema(
            description = "导入失败的保养计划列表",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private List<MaintanencePlanImportRowVO> failReasons;
}
