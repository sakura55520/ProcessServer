package com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo;

import com.cczn.pms.module.notification.controller.admin.notificationutil.vo.NotificationAssignRuleVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 通知模版创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationTemplateCreateReqVO extends NotificationTemplateBaseVO {
    @Schema(
            description = "通知方式",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "通知方式不能为空")
    private List<NotificationAssignRuleVO> notifications;
}
