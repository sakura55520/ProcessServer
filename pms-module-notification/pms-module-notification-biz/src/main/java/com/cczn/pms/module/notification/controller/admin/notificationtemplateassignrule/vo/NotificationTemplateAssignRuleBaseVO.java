package com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 通知策略 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class NotificationTemplateAssignRuleBaseVO {

    @Schema(description = "通知模版的编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "27132")
    @NotNull(message = "通知模版的编号不能为空")
    private Long templateId;

    @Schema(description = "规则类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "规则类型不能为空")
    private Byte type;

    @Schema(description = "规则值，JSON 数组，或者字符串", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "规则值，JSON 数组，或者字符串不能为空")
    private String options;

    @Schema(description = "通知方式的key", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "通知方式的key不能为空")
    private String eventKey;

    @Schema(description = "通知方式的key", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "通知方式的key不能为空")
    private String channelKey;

    @Schema(description = "通知事件（时间限制）的key", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "通知事件（时间限制）的key不能为空")
    private String timeEventKey;

    @Schema(description = "通知事件（时间限制）的 value", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "通知事件（时间限制）的 value不能为空")
    private Long timeEventValue;

}
