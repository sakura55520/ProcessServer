package com.cczn.pms.module.bpm.controller.admin.otherprocess.vo;

import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceUtilBaseRespVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * @author qiukeren
 */
@Schema(description = "管理后台 - 其他流程 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OtherRespVO extends BpmDeviceUtilBaseRespVo {

    @Schema(
            description = "创建时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDateTime createTime;

    @Schema(
            description = "主键",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "6833"
    )
    private Long id;


    @Schema(
            description = "流程类型",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String type;

    @Schema(
            description = "设备名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String eqpName;

    @Schema(
            description = "设备id",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long eqpId;

}
