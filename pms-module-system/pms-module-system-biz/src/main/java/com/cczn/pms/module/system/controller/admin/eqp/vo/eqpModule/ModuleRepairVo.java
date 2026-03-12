package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule;

import lombok.Data;

import java.util.List;

@Data
public class ModuleRepairVo {

    private Long id;

    private Long eqpModuleId;

    //备件展示名
    private String displayName;

    //备件id
    private List<Long> repairIds;
}
