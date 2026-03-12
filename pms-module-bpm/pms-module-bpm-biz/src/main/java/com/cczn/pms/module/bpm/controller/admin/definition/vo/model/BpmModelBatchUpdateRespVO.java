package com.cczn.pms.module.bpm.controller.admin.definition.vo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class BpmModelBatchUpdateRespVO {


    /**
     * 批量更新数量
     */
    private Integer total;
    /**
     * 失败数量
     */
    private Integer fail;
    /**
     * 成功更新发布数量
     */
    private Integer success;

    /**
     * 批量更新失败列表
     */
    private List<Item> failList;

    @Data
    public static class Item{
        private String failReason;
        private String processInstanceId;
        private String name;
    }
}
