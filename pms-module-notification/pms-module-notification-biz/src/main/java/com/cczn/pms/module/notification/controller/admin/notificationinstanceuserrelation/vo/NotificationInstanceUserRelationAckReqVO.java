package com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 消息实例 和 接收人 关联更新 Request VO")
@Data
@ToString(callSuper = true)
public class NotificationInstanceUserRelationAckReqVO {

    @Schema(
            description = "id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "7585"
    )
    @NotNull(message = "id不能为空")
    private Long id;

}
