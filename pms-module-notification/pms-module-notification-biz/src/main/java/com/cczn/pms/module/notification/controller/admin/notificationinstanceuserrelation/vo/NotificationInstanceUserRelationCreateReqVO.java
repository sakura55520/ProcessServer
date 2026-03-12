package com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 消息实例 和 接收人 关联创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NotificationInstanceUserRelationCreateReqVO extends NotificationInstanceUserRelationBaseVO {

}
