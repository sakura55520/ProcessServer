package com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 消息实例 和 接收人 关联更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationInstanceUserRelationUpdateReqVO extends NotificationInstanceUserRelationBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7585")
    @NotNull(message = "id不能为空")
    private Long id;

}
