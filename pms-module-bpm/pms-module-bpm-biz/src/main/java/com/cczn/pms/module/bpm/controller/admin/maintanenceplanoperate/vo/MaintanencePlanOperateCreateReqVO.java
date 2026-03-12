package com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 保养计划历史操作创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaintanencePlanOperateCreateReqVO extends MaintanencePlanOperateBaseVO {

}
