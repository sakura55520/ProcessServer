package com.cczn.pms.module.system.controller.admin.status.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 设备状态模型 Response VO")
@Data
@ToString(callSuper = true)
public class EqpStatusModelRespVO extends EqpStatusModelBaseVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18738")
    private Long id;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime updateTime;

    @Schema(description = "关联设备", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<EqpStatusRelationRespVO> eqpList;

    @Schema(description = "状态定义", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<EqpStatusDefinitionRespVO> definitionList;


    @Schema(description = "互斥配置", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<EqpStatusMutexRespVO> mutexList;


}
