package com.cczn.pms.module.system.convert.warehouse;

import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseReqVo;
import com.cczn.pms.module.system.dal.dataobject.warehouse.WarehouseDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface WarehouseConvert {

  WarehouseConvert INSTANCE = Mappers.getMapper(WarehouseConvert.class);

  WarehouseDO convert(WarehouseReqVo bean);

  WarehouseDTO convertDTO(WarehouseDO bean);
}
