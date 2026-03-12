package com.cczn.pms.module.repair.controller.admin.orderallocate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 备件调拨更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderAllocateUpdateReqVO extends OrderAllocateBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "10952")
    @NotNull(message = "主键不能为空")
    private Long id;

}
