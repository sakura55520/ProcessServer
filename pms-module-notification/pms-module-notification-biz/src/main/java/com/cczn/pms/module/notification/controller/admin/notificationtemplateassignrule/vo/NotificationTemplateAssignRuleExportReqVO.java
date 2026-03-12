package com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 通知策略 Excel 导出 Request VO，参数和 NotificationTemplateAssignRulePageReqVO 是一致的")
@Data
public class NotificationTemplateAssignRuleExportReqVO {

    @Schema(description = "通知模版的编号", example = "27132")
    private Long templateId;

    @Schema(description = "规则类型", example = "1")
    private Byte type;

    @Schema(description = "规则值，JSON 数组，或者字符串")
    private String options;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "通知方式的key")
    private String eventKey;

    @Schema(description = "通知方式的key")
    private String channelKey;

    @Schema(description = "通知事件（时间限制）的key")
    private String timeEventKey;

    @Schema(description = "通知事件（时间限制）的 value")
    private Long timeEventValue;

}
