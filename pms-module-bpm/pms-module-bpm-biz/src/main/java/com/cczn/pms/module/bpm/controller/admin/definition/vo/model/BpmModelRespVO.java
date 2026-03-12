package com.cczn.pms.module.bpm.controller.admin.definition.vo.model;

import com.cczn.pms.module.bpm.dal.dataobject.bpmmodelmodulerelation.BpmModelModuleRelationDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import javax.validation.constraints.NotNull;

/**
 * @author qiukeren
 */
@Schema(description = "管理后台 - 流程模型的创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmModelRespVO extends BpmModelBaseVO {

    @Schema(
            description = "编号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1024"
    )
    private String id;

    @Schema(
            description = "BPMN XML",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String bpmnXml;

    @Schema(
            description = "创建时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDateTime createTime;

    @Schema(
            description = "表单关联的设备",
            requiredMode
                    = Schema.RequiredMode.REQUIRED
    )
    private Set<Long> eqpIds;
}
