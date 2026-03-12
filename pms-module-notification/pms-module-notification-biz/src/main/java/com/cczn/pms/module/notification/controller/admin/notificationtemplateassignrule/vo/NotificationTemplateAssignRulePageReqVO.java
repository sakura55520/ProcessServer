package com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 通知策略分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationTemplateAssignRulePageReqVO extends PageParam {

    @Schema(description = "通知模版的编号", example = "27132")
    private Long templateId;

    @Schema(description = "规则类型", example = "1")
    private Byte type;

    @Schema(description = "规则值，JSON 数组，或者字符串")
    private String options;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "当前消息通知的内部消息TOPIC，也是当前消息通知的唯一ID")
    private String eventKey;

    @Schema(description = "通知方式的key")
    private String channelKey;

    @Schema(description = "通知事件（时间限制）的key")
    private String timeEventKey;

    @Schema(description = "通知事件（时间限制）的 value")
    private Long timeEventValue;

}
