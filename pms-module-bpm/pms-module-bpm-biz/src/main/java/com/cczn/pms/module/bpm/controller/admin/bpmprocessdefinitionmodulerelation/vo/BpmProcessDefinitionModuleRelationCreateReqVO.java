package com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 流程定义 和设备（腔室）关联创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmProcessDefinitionModuleRelationCreateReqVO extends BpmProcessDefinitionModuleRelationBaseVO {

}
