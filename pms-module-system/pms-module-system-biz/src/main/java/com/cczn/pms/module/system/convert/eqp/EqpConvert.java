package com.cczn.pms.module.system.convert.eqp;

import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.*;
import com.cczn.pms.module.system.dal.dataobject.dept.DeptDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface EqpConvert {

  EqpConvert INSTANCE = Mappers.getMapper(EqpConvert.class);

  EqpDO convert(EqpReqVo bean);

  EqpPageRespVo convert(EqpDO bean);

  EqpPageItemRespVo.Dept convert(DeptDO bean);

  EqpExcelVO convert01(EqpDO bean);

  EqpReqVo convert(EqpExcelVO bean);

  EqpPageItemRespVo convertItem(EqpDO bean);

  EqpInfoVo convertToInfoVO(EqpDO bean);

//  EqpDO convert(EqpPageRespVo bean);

  List<EqpInfoVo> convertEqpInfoVOList(List<EqpDO> bean);

  EqpOuterVO convertSimple(EqpDO bean);

}
