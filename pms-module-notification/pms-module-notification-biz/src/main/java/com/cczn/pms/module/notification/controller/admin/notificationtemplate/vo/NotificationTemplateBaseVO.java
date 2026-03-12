package com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 通知模版 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class NotificationTemplateBaseVO {

    @Schema(description = "通知模版", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "通知模版不能为空")
    private String template;

    @Schema(description = "事件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "PMS")
    @NotNull(message = "事件名称不能为空")
    private String eventName;

    @Schema(description = "事件key", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "事件key不能为空")
    private String eventKey;

    @Schema(description = "是否开启", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否开启不能为空")
    private Boolean enable;

}
