package com.cczn.pms.module.system.enums.knowledge;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum KnowledgeStatusEnum {

    OFF(0), // 下线

    ON(1)// 发布
    ;
    private final Integer status;
}
