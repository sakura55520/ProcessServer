package com.cczn.pms.module.bpm.controller.admin.definition.vo.model;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;


@Schema(description = "管理后台 - 流程模型分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmModelPageReqVO extends PageParam {

    @Schema(
            description = "标识-精准匹配",
            example = "process1641042089407"
    )
    private String key;

    @Schema(
            description = "名字-模糊匹配",
            example = "PMS"
    )
    private String name;

    @Schema(
            description = "流程树的id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1"
    )
    @NotEmpty(message = "流程树的id不能为空")
    private Long processTreeId;
}
