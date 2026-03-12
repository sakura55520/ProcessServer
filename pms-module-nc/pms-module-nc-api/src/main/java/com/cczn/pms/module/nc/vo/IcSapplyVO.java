package com.cczn.pms.module.nc.vo;

import lombok.Data;

/**
 * app端根据出库工单展示数据
 */
@Data
public class IcSapplyVO {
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
}
