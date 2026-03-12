package com.cczn.pms.module.system.api.repair;

import com.cczn.pms.module.system.api.repair.dto.RepairInfoDTO;

public interface RepairApi {

  RepairInfoDTO getRepairDtoById(Long id);

}
