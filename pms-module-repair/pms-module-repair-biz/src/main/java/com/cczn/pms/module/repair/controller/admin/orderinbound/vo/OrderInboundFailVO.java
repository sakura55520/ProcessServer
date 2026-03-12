package com.cczn.pms.module.repair.controller.admin.orderinbound.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderInboundFailVO extends OrderInboundExcelVO{
    private String failReason;
}
