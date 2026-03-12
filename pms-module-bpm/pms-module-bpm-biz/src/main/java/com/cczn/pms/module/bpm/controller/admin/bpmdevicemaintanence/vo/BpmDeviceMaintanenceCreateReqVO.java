package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台  BPM 机器保养工作流创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceMaintanenceCreateReqVO extends BpmDeviceMaintanenceBaseVO {
    @Schema(
            description = "关联设备",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "[1,2,3]"
    )
//    @NotNull(message = "关联设备不能为空")
    private List<Long> eqpIds;

    @Schema(
            description = "排期时间"
    )
    private LocalDateTime scheduleTime;

    private Long treeNodeBindId;
    private Long processTreeId;
}
