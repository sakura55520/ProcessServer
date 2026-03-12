package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo;

import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.BpmDeviceCheckModuleRelationRespVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.ProcessInstanceIdVO;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceUtilBaseRespVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author qiukeren
 */
@Schema(description = "管理后台 - BPM 机器维修工作流 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceCheckRespVO extends BpmDeviceUtilBaseRespVo {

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
    private List<BpmDeviceCheckModuleRelationRespVO> eqps;

    @Schema(
            description = "流程类型",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String type;

    @Schema(
            description = "其他数据",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Map<String, String> flowData = new HashMap<>();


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
}
