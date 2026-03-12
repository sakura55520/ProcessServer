package com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 通知策略更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationTemplateAssignRuleUpdateReqVO extends NotificationTemplateAssignRuleBaseVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13350")
    @NotNull(message = "编号不能为空")
    private Long id;

}
