package com.cczn.pms.module.notification.controller.admin.notificationinstance.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 消息实例更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationInstanceUpdateReqVO extends NotificationInstanceBaseVO {

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3614")
    @NotNull(message = "用户ID不能为空")
    private Long id;

}
