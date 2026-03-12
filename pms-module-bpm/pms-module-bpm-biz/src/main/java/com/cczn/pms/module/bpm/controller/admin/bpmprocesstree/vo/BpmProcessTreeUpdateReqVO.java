package com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 过程分类树更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmProcessTreeUpdateReqVO extends BpmProcessTreeBaseVO {

    @Schema(description = "节点id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23142")
    @NotNull(message = "节点id不能为空")
    private Long id;

}
