package com.cczn.pms.module.repair.controller.admin.orderinbound.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class OrderInboundExcelRespVO {
    /**
     * 成功导入数量
     */
    private Integer insert;
    /**
     * 导入失败的数组
     */
    private List<OrderInboundFailVO> failList;


}
