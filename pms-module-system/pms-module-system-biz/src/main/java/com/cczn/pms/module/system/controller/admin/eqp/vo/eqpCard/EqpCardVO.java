package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpCard;

import lombok.Data;

@Data
public class EqpCardVO {
    /**
     * 主键id
     */
    private Long id;
    /**
     * 属性字段
     */
    private String field;
    /**
     * 属性名
     */
    private String fieldName;
    /**
     * 0禁用 1启用
     */
    private Boolean enabled;
    /**
     * 排序
     */
    private Integer sort;
}
