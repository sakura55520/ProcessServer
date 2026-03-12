package com.cczn.pms.module.notification.controller.admin.notificationutil.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Set;
import javax.validation.constraints.NotNull;

@Data
public class NotificationAssignRuleVO {

    @Schema(
            description = "规则类型",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "notification_assign_rule_type"
    )
    @NotNull(message = "规则类型不能为空")
    private Integer type;

    @Schema(
            description = "规则值数组",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1,2,3,\"userId\""
    )
    @NotNull(message = "规则值数组不能为空")
    private Set<Object> options;


    @Schema(
            description = "通知渠道key",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "smtp通知渠道"
    )
    @NotNull(message = "规则值数组不能为空")
    private String channelKey;

    @Schema(
            description = "事件key",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "smtp"
    )
    @NotNull(message = "规则值数组不能为空")
    private String timeEventKey;


}
