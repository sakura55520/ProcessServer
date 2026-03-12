package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MaintanencePlanBatchRespVO {
    /**
     * 失败数量
     */
    private Integer fail;
    /**
     * 成功数量
     */
    private Integer success;

    /**
     * 批量更新失败列表
     */
    private List<MaintanencePlanBatchRespVO.Item> failList;

    @Data
    public static class Item{
        private String failReason;
        private String month;
        private String type;
        private String eqpName;
    }
}
