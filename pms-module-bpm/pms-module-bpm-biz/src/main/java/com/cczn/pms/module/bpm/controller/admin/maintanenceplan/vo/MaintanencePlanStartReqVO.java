package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 开始保养 Request VO")
@Data
@ToString(callSuper = true)
public class MaintanencePlanStartReqVO {

    @Schema(
            description = "保养计划主键",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "27458"
    )
    private Long id;


}
