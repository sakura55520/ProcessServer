package com.cczn.pms.module.notification.controller.admin.notificationinstance.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 消息实例 Excel 导出 Request VO，参数和 NotificationInstancePageReqVO 是一致的")
@Data
public class NotificationInstanceExportReqVO {

    @Schema(description = "事件名称", example = "PMS")
    private String eventName;

    @Schema(description = "事件key")
    private String eventKey;

    @Schema(description = "模版编号", example = "19301")
    private Long templateId;

    @Schema(description = "模版参数")
    private String templateParams;

    @Schema(description = "是否已读（只记录第一个已读人）", example = "1")
    private Integer ackStatus;

    @Schema(description = "阅读时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] ackTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "渲染后的模版内容")
    private String templateRendered;

    @Schema(description = "模版原始内容")
    private String templateContent;

    @Schema(description = "处理人", example = "8658")
    private Long ackUserId;

}
