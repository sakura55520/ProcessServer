package com.cczn.pms.module.bpm.enums.definition;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BpmMaintanencePlanOperateEnum {
    新增(0,"新增"),
    修改(1,"修改"),
    删除(2,"删除"),
    无(3,"无"),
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
