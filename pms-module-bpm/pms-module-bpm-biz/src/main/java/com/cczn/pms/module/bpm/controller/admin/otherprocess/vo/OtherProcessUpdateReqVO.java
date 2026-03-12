package com.cczn.pms.module.bpm.controller.admin.otherprocess.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 其他流程更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OtherProcessUpdateReqVO extends OtherProcessBaseVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11725")
    @NotNull(message = "主键id不能为空")
    private Long id;

}
