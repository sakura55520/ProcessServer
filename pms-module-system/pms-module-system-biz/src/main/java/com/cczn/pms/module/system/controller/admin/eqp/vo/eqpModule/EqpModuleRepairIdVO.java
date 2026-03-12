package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EqpModuleRepairIdVO {
    private String moduleName;

    private String keyRepair;

    private List<Long> repairIds;
}
