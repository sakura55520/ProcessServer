package com.cczn.pms.module.system.controller.admin.status.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 设备状态模型更新 Request VO")
@Data
public class EqpStatusModelUpdateReqVO extends EqpStatusModelBaseVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18738")
    @NotNull(message = "主键id不能为空")
    private Long id;

    @Schema(description = "关联设备数组")
    private List<EqpStatusRelationCreateReqVO> eqpList;

    @Schema(description = "状态定义数组")
    private List<EqpStatusDefinitionCreateReqVO> definitionList;

    @Schema(description = "状态互斥配置数组")
    private List<EqpStatusMutexCreateReqVO> mutexList;
}
