package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 保养单和设备（腔室）关联 Excel 导出 Request VO，参数和 BpmDeviceMaintanenceModuleRelationPageReqVO 是一致的")
@Data
public class BpmDeviceMaintanenceModuleRelationExportReqVO {

    @Schema(description = "保养单 id", example = "1033")
    private Long deviceMaintanenceId;

    @Schema(description = "保养单 关联的 eqp id", example = "27211")
    private Long eqpId;

    @Schema(description = "保养单 关联的 eqp name", example = "赵六")
    private String eqpName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
