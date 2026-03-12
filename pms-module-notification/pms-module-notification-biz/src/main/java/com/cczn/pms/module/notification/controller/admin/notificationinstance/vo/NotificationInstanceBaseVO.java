package com.cczn.pms.module.notification.controller.admin.notificationinstance.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 消息实例 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class NotificationInstanceBaseVO {

    @Schema(description = "事件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "PMS")
    @NotNull(message = "事件名称不能为空")
    private String eventName;

    @Schema(description = "事件key", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "事件key不能为空")
    private String eventKey;

    @Schema(description = "模版编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "19301")
    @NotNull(message = "模版编号不能为空")
    private Long templateId;

    @Schema(description = "模版参数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "模版参数不能为空")
    private String templateParams;

    @Schema(description = "是否已读（只记录第一个已读人）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "是否已读（只记录第一个已读人）不能为空")
    private Integer ackStatus;

    @Schema(description = "阅读时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime ackTime;

    @Schema(description = "渲染后的模版内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "渲染后的模版内容不能为空")
    private String templateRendered;

    @Schema(description = "模版原始内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "模版原始内容不能为空")
    private String templateContent;

    @Schema(description = "处理人", example = "8658")
    private Long ackUserId;

}
