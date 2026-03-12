package com.cczn.pms.module.bpm.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DataTypeEnum {

    String("String"),
    Long("Long"),
    Double("Double"),
    Json("Json"),
    Date("Date");

    /**
     * 类型描述
     */
    private String type;

}
