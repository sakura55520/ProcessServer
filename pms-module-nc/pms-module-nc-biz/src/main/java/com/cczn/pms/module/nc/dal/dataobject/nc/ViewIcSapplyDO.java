package com.cczn.pms.module.nc.dal.dataobject.nc;

import lombok.*;

import java.io.Serializable;
import java.util.Date;

@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ViewIcSapplyDO implements Serializable {

    /**
     * 数据行唯一标识
     */
    private String cgeneralbid;

    /**
     * 出库单号
     */
    private String vbillcode;

    /**
     * 物料编码
     */
    private String materialcode;

    /**
     * 物料名称
     */
    private String materialname;

    /**
     * 批次号
     */
    private String vbatchcode;

    /**
     * 出库时间
     */
    private Date dbizdate;

    /**
     * 审批人编码
     */
    private String usercode;

    /**
     * 审批人名称
     */
    private String username;

    /**
     * 主单位编码
     */
    private String zunitcode;

    /**
     * 主单位名称
     */
    private String zunitname;

    /**
     * 辅单位编码
     */
    private String funitcode;

    /**
     * 辅单位名称
     */
    private String funitname;

    /**
     * 主数量
     */
    private Double znum;

    /**
     * 辅数量
     */
    private Double fnum;

    /**
     * 图号
     */
    private String graphid;
}
