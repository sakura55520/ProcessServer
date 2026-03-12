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
public enum BpmPmsLedgerEnum {

    repair("repair"),

    check("check"),

    maintanence("maintanence");

    /**
     * 类型描述
     */
    private final String desc;
}
