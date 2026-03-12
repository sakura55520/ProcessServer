package com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 通知模版 Excel 导出 Request VO，参数和 NotificationTemplatePageReqVO 是一致的")
@Data
public class NotificationTemplateExportReqVO {

    @Schema(description = "通知模版")
    private String template;

    @Schema(description = "事件名称", example = "PMS")
    private String eventName;

    @Schema(description = "事件key")
    private String eventKey;

    @Schema(description = "是否开启")
    private Boolean enable;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
