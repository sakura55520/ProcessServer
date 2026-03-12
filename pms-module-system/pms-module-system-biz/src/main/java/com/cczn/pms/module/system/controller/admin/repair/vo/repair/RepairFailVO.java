package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RepairFailVO extends RepairExcelVO{
    private String failReason;
}
