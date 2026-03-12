package com.cczn.pms.module.system.convert.eqp;

import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpReqVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleInfoVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleVo;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpModuleDO;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface EqpModuleConvert {

  EqpModuleConvert INSTANCE = Mappers.getMapper(EqpModuleConvert.class);

  EqpModuleDO convert(EqpModuleVo bean);

  EqpModuleVo convert(EqpModuleDO bean);

  List<EqpModuleInfoVo> convertEqpModuleInfoVoList(List<EqpModuleDO> bean);

}
