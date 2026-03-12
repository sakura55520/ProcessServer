package com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 备件调拨详情更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderAllocateDetailUpdateReqVO extends OrderAllocateDetailBaseVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19862")
    @NotNull(message = "主键id不能为空")
    private Long id;

}
