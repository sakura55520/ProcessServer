package com.cczn.pms.module.bpm.controller.admin.treenodebind.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - Bpm 流程定义的拓展创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TreeNodeBindCreateReqVO extends TreeNodeBindBaseVO {

}
