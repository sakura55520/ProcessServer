package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台  BPM 机器维修工作流创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceCheckCreateReqVO extends BpmDeviceCheckBaseVO {
    @Schema(
            description = "关联设备",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "[1,2,3]"
    )
//    @NotNull(message = "关联设备不能为空")
    private List<Long> eqpIds;

    // 点检类型 日常点检0 开炉点检1
    private Integer checkType = 1;

    private Long treeNodeBindId;
    private Long processTreeId;
}
