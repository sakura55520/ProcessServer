package com.cczn.pms.module.bpm.api.formdata;


import lombok.Data;

import java.util.List;

@Data
public class FormColumnConfig {

    /**
     * 对应字段展示名
     */
    private String newName;
    /**
     * 对应字段unique名
     */
    private String uniqueName;
    /**
     * 表单ids（多个表单有相同的unique名但不同展示名的字段 。
     * 相同的展示名 formId有多个
     * unique相同展示名不同 formId就一个）
     */
    private List<Long> formIds;
    private Boolean canExport;
    private Boolean ledgerPage;
    /**
     * 保养字段需要用这个值
     */
    private String rowNum;
}
