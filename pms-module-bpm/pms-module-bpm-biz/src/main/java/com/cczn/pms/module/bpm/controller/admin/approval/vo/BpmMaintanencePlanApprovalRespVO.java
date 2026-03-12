package com.cczn.pms.module.bpm.controller.admin.approval.vo;

import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceUtilBaseRespVo;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo.MaintanencePlanOperateRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * @author qiukeren
 */
@Schema(description = "管理后台 - BPM 保养审批工作流 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmMaintanencePlanApprovalRespVO extends BpmDeviceUtilBaseRespVo {

    @Schema(
            description = "创建时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDateTime createTime;

    @Schema(
            description = "审批表单主键",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "6833"
    )
    private Long id;


    @Schema(
            description = "审批类型",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String type;

    @Schema(
            description = "其他数据",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Map<String, String> flowData;

    @Schema(
            description = "保养计划列表",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private List<MaintanencePlanOperateRespVO> planList;

}
