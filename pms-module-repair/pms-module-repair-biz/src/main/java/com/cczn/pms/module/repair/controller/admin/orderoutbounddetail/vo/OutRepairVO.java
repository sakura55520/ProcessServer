package com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo;

import lombok.Data;

@Data
public class OutRepairVO {
    /**
     * 物料编码
     */
    private String repairNumber;

    /**
     * 物料名称
     */
    private String repairName;

    /**
     * 数量
     */
    private Double num;
    /**
     * 图号
     */
    private String graphId;

    /**
     * 仓库id
     */
    private Long warehouseId;

    /**
     * 线边仓标识
     */
    private Boolean lineEdgeWarehouseFlag;
}
