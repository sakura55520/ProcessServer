package com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 消息实例 和 接收人 关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class NotificationInstanceUserRelationBaseVO {

    @Schema(description = "消息实例 关联的 user id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26136")
    @NotNull(message = "消息实例 关联的 user id不能为空")
    private Long userId;

    @Schema(description = "是否已读", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "是否已读不能为空")
    private Integer ackStatus;

    @Schema(description = "阅读时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime ackTime;

    @Schema(description = "消息实例的编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "19489")
    @NotNull(message = "消息实例的编号不能为空")
    private Long notificationInstanceId;

    @Schema(description = "该消息对应的原始推送规则", requiredMode = Schema.RequiredMode.REQUIRED, example = "28400")
    @NotNull(message = "该消息对应的原始推送规则不能为空")
    private Long notificationAssignRuleId;

    @Schema(description = "发送状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "发送状态不能为空")
    private Integer sendStatus;

    @Schema(description = "阅读时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "阅读时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime sendPlanTime;

}
