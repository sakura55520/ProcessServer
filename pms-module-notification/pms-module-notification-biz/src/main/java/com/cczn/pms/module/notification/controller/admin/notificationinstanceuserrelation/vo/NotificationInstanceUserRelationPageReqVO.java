package com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 消息实例 和 接收人 关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationInstanceUserRelationPageReqVO extends PageParam {

    @Schema(description = "消息实例 关联的 user id", example = "26136")
    private Long userId;

    @Schema(description = "是否已读", example = "2")
    private Integer ackStatus;

    @Schema(description = "阅读时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] ackTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "消息实例的编号", example = "19489")
    private Long notificationInstanceId;

    @Schema(description = "该消息对应的原始推送规则", example = "28400")
    private Long notificationAssignRuleId;

    @Schema(description = "发送状态", example = "2")
    private Integer sendStatus;

    @Schema(description = "阅读时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] sendPlanTime;

}
