package com.cczn.pms.module.bpm.enums.definition;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BpmMaintanencePlanApprovalEnum {
    草稿(0,"草稿"),
    审批中(1,"审批中"),
    生效中(2,"生效中"),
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
