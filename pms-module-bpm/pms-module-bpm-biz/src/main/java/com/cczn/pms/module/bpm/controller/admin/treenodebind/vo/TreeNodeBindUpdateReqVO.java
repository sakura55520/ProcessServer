package com.cczn.pms.module.bpm.controller.admin.treenodebind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - Bpm 流程定义的拓展更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TreeNodeBindUpdateReqVO extends TreeNodeBindBaseVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "31404")
    @NotNull(message = "编号不能为空")
    private Long id;

}
