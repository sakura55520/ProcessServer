package com.cczn.pms.module.system.controller.admin.knowledge.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "管理后台 - 知识内容创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KnowledgeCreateReqVO extends KnowledgeBaseVO {

    // 知识与设备的关联
    private List<KnowledgeEqpRelationBaseVO> eqpRelationList;
}
