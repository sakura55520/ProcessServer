package com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 保养计划-流程实例关联创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaintanencePlanBpmInstanceCreateReqVO extends MaintanencePlanBpmInstanceBaseVO {

}
