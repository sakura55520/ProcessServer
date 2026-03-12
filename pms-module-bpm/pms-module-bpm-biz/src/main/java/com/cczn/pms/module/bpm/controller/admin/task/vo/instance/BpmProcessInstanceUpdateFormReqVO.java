package com.cczn.pms.module.bpm.controller.admin.task.vo.instance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @author qiukeren
 */
@Schema(description = "管理后台 - 流程实例的创建 Request VO")
@Data
public class BpmProcessInstanceUpdateFormReqVO {

    @Schema(
            description = "流程实例的编号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1024"
    )
    @NotEmpty(message = "流程实例编号不能为空")
    private String id;

    @Schema(description = "动态表单的数据")
    private String formData;

}
