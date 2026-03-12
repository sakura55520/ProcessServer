package com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo;

import com.cczn.pms.module.notification.controller.admin.notificationutil.vo.NotificationAssignRuleVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 通知模版更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationTemplateUpdateReqVO extends NotificationTemplateBaseVO {

    @Schema(
            description = "编号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "25218"
    )
    @NotNull(message = "编号不能为空")
    private Long id;

    @Schema(
            description = "通知方式",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "通知方式不能为空")
    private List<NotificationAssignRuleVO> notifications;

}
