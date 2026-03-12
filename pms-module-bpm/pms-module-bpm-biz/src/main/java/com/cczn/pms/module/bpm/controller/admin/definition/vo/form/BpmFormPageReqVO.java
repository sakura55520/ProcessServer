package com.cczn.pms.module.bpm.controller.admin.definition.vo.form;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 动态表单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmFormPageReqVO extends PageParam {

    @Schema(
            description = "表单名称",
            example = "PMS"
    )
    private String name;

    /**
     * 关联的processTreeId
     */
    private Long bpmProcessTreeId;
}
