package com.cczn.pms.module.system.api.warehouse;

import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.service.warehouse.WarehouseService;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class WarehouseApiImpl implements WarehouseApi{

  @Resource
  private WarehouseService warehouseService;

  @Override
  public WarehouseDTO queryDTOById(Long id) {
    return warehouseService.queryDTOById(id);
  }

  @Override
  public WarehouseDTO queryNcDTO() {
    return warehouseService.queryNcDTO();
  }


  @Override
  public List<WarehouseDTO> selectList() {
    return warehouseService.selectList();
  }
}
