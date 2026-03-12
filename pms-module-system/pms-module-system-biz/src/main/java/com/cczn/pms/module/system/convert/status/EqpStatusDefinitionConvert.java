package com.cczn.pms.module.system.convert.status;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.system.controller.admin.status.vo.EqpStatusDefinitionCreateReqVO;
import com.cczn.pms.module.system.controller.admin.status.vo.EqpStatusDefinitionRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusDefinitionDO;

/**
 * 设备状态模型状态定义 Convert
 *
 * @author 管理员
 */
@Mapper
public interface EqpStatusDefinitionConvert {

    EqpStatusDefinitionConvert INSTANCE = Mappers.getMapper(EqpStatusDefinitionConvert.class);

    EqpStatusDefinitionDO convert(EqpStatusDefinitionCreateReqVO bean);

    List<EqpStatusDefinitionDO> convertList01(List<EqpStatusDefinitionCreateReqVO> list);


    EqpStatusDefinitionRespVO convert(EqpStatusDefinitionDO bean);

    List<EqpStatusDefinitionRespVO> convertList(List<EqpStatusDefinitionDO> list);

    PageResult<EqpStatusDefinitionRespVO> convertPage(PageResult<EqpStatusDefinitionDO> page);


}
