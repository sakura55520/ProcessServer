package com.cczn.pms.module.system.api.repair;

import com.cczn.pms.module.system.api.repair.dto.RepairInfoDTO;
import com.cczn.pms.module.system.service.permission.PermissionService;
import com.cczn.pms.module.system.service.repair.RepairService;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RepairApiImpl implements RepairApi{

  @Resource
  private RepairService repairService;

  @Override
  public RepairInfoDTO getRepairDtoById(Long id) {
    return repairService.getRepairDtoById(id);
  }

}
