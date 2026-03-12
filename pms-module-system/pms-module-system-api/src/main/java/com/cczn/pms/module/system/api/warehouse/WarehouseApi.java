package com.cczn.pms.module.system.api.warehouse;

import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;

import java.util.List;

public interface WarehouseApi {

  WarehouseDTO queryDTOById(Long id);

  WarehouseDTO queryNcDTO();

  List<WarehouseDTO> selectList();
}
