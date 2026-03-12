package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;
import java.util.Map;
import javax.validation.constraints.NotNull;

/**
 * @author qiukeren
 */
@Schema(description = "管理后台  BPM 机器维修工作流创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceRepairCreateReqVO extends BpmDeviceRepairBaseVO {
    @Schema(
            description = "关联设备",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "[1,2,3]"
    )
//    @NotNull(message = "关联设备不能为空")
    private List<Long> eqpIds;

    @Schema(
            description = "关联工单id"
    )
    private String relationProcessInstanceId;

    private Long treeNodeBindId;
    private Long processTreeId;
}
