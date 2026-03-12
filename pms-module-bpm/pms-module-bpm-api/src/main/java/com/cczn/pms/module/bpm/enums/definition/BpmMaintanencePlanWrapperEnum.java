package com.cczn.pms.module.bpm.enums.definition;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * BPM 任务规则的脚本枚举
 * 目前暂时通过 TODO PMS：硬编码，未来可以考虑 Groovy 动态脚本的方式
 * <p>
 * PMS
 * @author qiukeren
 */
@Getter
@AllArgsConstructor
public enum BpmMaintanencePlanWrapperEnum {

    未开始(0, "未开始"),
    进行中(1, "进行中"),
    待审批(2,"待审批"),

    完成(100, "按时完成"),
    超期完成(101, "超期完成");
//    提前完成(102, "提前完成");


    /**
     * 类型编号
     */
    private final Integer id;
    /**
     * 类型描述
     */
    private final String desc;

}
