package com.cczn.pms.module.bpm.enums.definition;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * BPM 任务规则的脚本枚举
 * 目前暂时通过 TODO PMS：硬编码，未来可以考虑 Groovy 动态脚本的方式
 * <p>
 * PMS
 *
 * @author qiukeren
 */
@Getter
@AllArgsConstructor
public enum BpmPmsWrapperEnum {

    未接单(0, "未接单"),


    已接单(1, "已接单"),
    已完成(10, "已完成");

    /**
     * 类型编号
     */
    private final Integer id;
    /**
     * 类型描述
     */
    private final String desc;

    public static String getName(Integer result) {
        for (BpmPmsWrapperEnum e : values()) {
            if (e.getId().equals(result)) {
                return e.getDesc();
            }
        }
        return "未知状态";
    }

}
