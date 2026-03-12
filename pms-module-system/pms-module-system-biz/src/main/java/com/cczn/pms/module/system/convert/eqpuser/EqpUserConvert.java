package com.cczn.pms.module.system.convert.eqpuser;

import java.util.*;


import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.controller.admin.eqpuser.vo.*;
import com.cczn.pms.module.system.dal.dataobject.eqpuser.EqpUserDO;

/**
 * 设备联系人 Convert
 *
 * @author 管理员
 */
@Mapper
public interface EqpUserConvert {

    EqpUserConvert INSTANCE = Mappers.getMapper(EqpUserConvert.class);

    EqpUserDO convert(EqpUserVO bean);


    EqpUserVO convert(EqpUserDO bean);

    List<EqpUserVO> convertList(List<EqpUserDO> list);


}
