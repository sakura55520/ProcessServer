package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 保养计划 Excel VO
 *
 * @author 管理员
 */
@Data
public class MaintanencePlanImportRowVO {
    @Schema(
            description = "保养计划主键",
            example = "1"
    )
    private Long id;

    @Schema(
            description = "保养类型",
            example = "2"
    )
    private String type;

    @Schema(description = "保养归属")
    private String belong;

    @Schema(
            description = "保养计划 关联的设备名",
            example = "赵六"
    )
    private String eqpName;

    @Schema(
            description = "失败原因",
            example = "1"
    )
    private String failReason;

    public MaintanencePlanImportRowVO(MaintanencePlanExcelVO row,
                                      String failReason) {
        this.id = row.getId();
        this.type = row.getType();
        this.belong = row.getBelong();
        this.eqpName = row.getEqpName();
        this.failReason = failReason;
    }
}
