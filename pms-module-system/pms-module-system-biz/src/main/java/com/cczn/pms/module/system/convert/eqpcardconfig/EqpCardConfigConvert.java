package com.cczn.pms.module.system.convert.eqpcardconfig;

import java.util.*;


import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpCard.EqpCardVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.dal.dataobject.eqpcardconfig.EqpCardConfigDO;

/**
 * 设备台账卡片配置 Convert
 *
 * @author 管理员
 */
@Mapper
public interface EqpCardConfigConvert {

    EqpCardConfigConvert INSTANCE = Mappers.getMapper(EqpCardConfigConvert.class);


    List<EqpCardVO> convertList(List<EqpCardConfigDO> list);

    List<EqpCardConfigDO> convertList01(List<EqpCardVO> list);
}
