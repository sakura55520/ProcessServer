package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RepairReplaceRespVO {
    // 备件名
    private String repairName;

    // 更换设备名
    private String eqpName;

    // 数量
    private Integer actualCnt;

    // 更换时间
    private String replaceTime;

    // 仓库名
    private String warehouseName;

    // 出库单号
    private String outBoundNumber;

    // 关联工单id
    private String processInstanceId;

    // 关联工单名称
    private String reason;

    // 监控寿命
    private Integer life;
}
