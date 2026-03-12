package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo.BpmDeviceRepairModuleRelationRespVO;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceUtilBaseRespVo;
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
@Schema(description = "管理后台 - BPM 机器维修工作流 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceRepairRespVO extends BpmDeviceUtilBaseRespVo {
    @Schema(
            description = "报修人",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String pmsRepairUser;

    @Schema(
            description = "故障描述",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String desc;

    @Schema(
            description = "故障类型",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String errorType;

    @Schema(
            description = "故障原因",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String errorReason;

    @Schema(
            description = "当天数据",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Boolean todayData;

    @Schema(
            description = "创建时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDateTime createTime;

    @Schema(
            description = "维修表单主键",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "6833"
    )
    private Long id;

    @Schema(
            description = "关联设备",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private List<BpmDeviceRepairModuleRelationRespVO> eqps;

    @Schema(
            description = "流程类型",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String type;

    @Schema(
            description = "其他数据",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Map<String, String> flowData;

    @Schema(
            description = "关联工单id",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String relationProcessInstanceId;

    @Schema(
            description = "关联工单",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private ProcessInstanceIdVO relation;


    @Schema(
            description = "（客户端）是否可撤回",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Boolean canWithdraw;


}
