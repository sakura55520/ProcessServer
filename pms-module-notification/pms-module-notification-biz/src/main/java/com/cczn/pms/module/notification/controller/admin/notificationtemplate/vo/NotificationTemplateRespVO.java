package com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo;

import com.cczn.pms.module.notification.controller.admin.notificationutil.vo.NotificationAssignRuleVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 通知模版 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationTemplateRespVO extends NotificationTemplateBaseVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25218")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "通知方式列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<NotificationAssignRuleVO> notifications;
}
