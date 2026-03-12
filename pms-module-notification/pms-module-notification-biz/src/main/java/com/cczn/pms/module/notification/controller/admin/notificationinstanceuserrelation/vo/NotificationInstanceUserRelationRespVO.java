package com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo;

import com.cczn.pms.module.system.api.user.dto.AdminUserRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 消息实例 和 接收人 关联 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationInstanceUserRelationRespVO extends NotificationInstanceUserRelationBaseVO {

    @Schema(
            description = "id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "7585"
    )
    private Long id;

    @Schema(
            description = "创建时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDateTime createTime;

    @Schema(
            description = "关联用户",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private AdminUserRespDTO user;


    @Schema(
            description = "通知渠道",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String channel;
}
