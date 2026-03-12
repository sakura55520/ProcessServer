package com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 保养计划历史操作更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaintanencePlanOperateUpdateReqVO extends MaintanencePlanOperateBaseVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6048")
    @NotNull(message = "主键id不能为空")
    private Long id;

}
