package com.cczn.pms.module.system.controller.admin.status.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 设备状态模型创建 Request VO")
@Data
@ToString(callSuper = true)
public class EqpStatusModelCreateReqVO  extends EqpStatusModelBaseVO{

    @Schema(description = "关联设备数组")
    @NotEmpty(message = "设备不许为空")
    private List<EqpStatusRelationCreateReqVO> eqpList;

    @Schema(description = "状态定义数组")
    @NotEmpty(message = "状态定义不许为空")
    private List<EqpStatusDefinitionCreateReqVO> definitionList;

    @Schema(description = "状态互斥配置数组")
    @NotEmpty(message = "状态互斥配置不许为空")
    private List<EqpStatusMutexCreateReqVO> mutexList;
}
