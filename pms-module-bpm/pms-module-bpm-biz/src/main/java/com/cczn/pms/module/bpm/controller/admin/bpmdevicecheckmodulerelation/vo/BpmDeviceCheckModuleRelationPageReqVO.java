package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 点检单和设备（腔室）关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceCheckModuleRelationPageReqVO extends PageParam {

    @Schema(description = "点检单 id", example = "31216")
    private Long deviceCheckId;

    @Schema(description = "点检单 关联的 eqp id", example = "3843")
    private Long eqpId;

    @Schema(description = "点检单 关联的 eqp name", example = "张三")
    private String eqpName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
