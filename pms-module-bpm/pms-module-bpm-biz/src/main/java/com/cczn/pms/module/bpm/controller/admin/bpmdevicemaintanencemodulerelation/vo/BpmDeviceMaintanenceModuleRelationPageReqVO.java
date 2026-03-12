package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 保养单和设备（腔室）关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceMaintanenceModuleRelationPageReqVO extends PageParam {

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
