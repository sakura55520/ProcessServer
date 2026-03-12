package com.cczn.pms.module.bpm.enums.definition;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BpmApprovalEnum {
    待办(1,"待办"),
    已办(10,"已办"),
    ;

    /**
     * 类型编号
     */
    private final Integer id;
    /**
     * 类型描述
     */
    private final String desc;
}
