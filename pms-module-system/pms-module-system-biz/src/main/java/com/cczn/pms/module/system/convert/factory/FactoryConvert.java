package com.cczn.pms.module.system.convert.factory;

import com.cczn.pms.module.system.controller.admin.factory.vo.FactoryReqVo;
import com.cczn.pms.module.system.dal.dataobject.factory.FactoryDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FactoryConvert {

  FactoryConvert INSTANCE = Mappers.getMapper(FactoryConvert.class);

  FactoryDO convert(FactoryReqVo bean);

  FactoryReqVo convert(FactoryDO bean);

}
