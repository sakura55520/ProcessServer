package com.cczn.pms.module.system.controller.admin.knowledgetree.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 知识库所属树创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KnowledgeTreeCreateReqVO extends KnowledgeTreeBaseVO {

}
