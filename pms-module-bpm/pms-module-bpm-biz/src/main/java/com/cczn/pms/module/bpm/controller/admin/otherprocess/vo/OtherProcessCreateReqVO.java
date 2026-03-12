package com.cczn.pms.module.bpm.controller.admin.otherprocess.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 其他流程创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OtherProcessCreateReqVO extends OtherProcessBaseVO {

    private List<Long> eqpIds;

    private Long treeNodeBindId;

    private Long processTreeId;
}
