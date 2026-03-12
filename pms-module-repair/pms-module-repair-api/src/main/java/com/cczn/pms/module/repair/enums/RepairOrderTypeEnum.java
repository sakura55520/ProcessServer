package com.cczn.pms.module.repair.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RepairOrderTypeEnum {

    IN("in"),
    OUT("out");

    /**
     * 状态
     */
    private final String status;

}
