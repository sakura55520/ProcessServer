package com.cczn.pms.module.system.convert.eqp;

import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.ModuleRepairVo;
import com.cczn.pms.module.system.dal.dataobject.eqp.ModuleRepairDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface EqpModuleRepairConvert {

  EqpModuleRepairConvert INSTANCE = Mappers.getMapper(EqpModuleRepairConvert.class);

  ModuleRepairDO convert(ModuleRepairVo bean);

  List<ModuleRepairVo> convertList(List<ModuleRepairDO> list);

}
