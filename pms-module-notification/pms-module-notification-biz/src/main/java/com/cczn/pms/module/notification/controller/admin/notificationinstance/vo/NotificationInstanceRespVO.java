package com.cczn.pms.module.notification.controller.admin.notificationinstance.vo;

import com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo.NotificationInstanceUserRelationRespVO;
import com.cczn.pms.module.system.api.user.dto.AdminUserRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 消息实例 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationInstanceRespVO extends NotificationInstanceBaseVO {

    @Schema(
            description = "用户ID",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "3614"
    )
    private Long id;

    @Schema(
            description = "创建时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDateTime createTime;

    @Schema(
            description = "关联的用户列表",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private List<NotificationInstanceUserRelationRespVO> users;

    @Schema(
            description = "关联用户",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private AdminUserRespDTO ackUser;
}
