package com.cczn.pms.module.system.convert.status;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.controller.admin.status.vo.*;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusModelDO;

/**
 * 设备状态模型 Convert
 *
 * @author 管理员
 */
@Mapper
public interface EqpStatusModelConvert {

    EqpStatusModelConvert INSTANCE = Mappers.getMapper(EqpStatusModelConvert.class);

    EqpStatusModelDO convert(EqpStatusModelCreateReqVO bean);

    EqpStatusModelDO convert(EqpStatusModelUpdateReqVO bean);

    EqpStatusModelRespVO convert(EqpStatusModelDO bean);

    List<EqpStatusModelRespVO> convertList(List<EqpStatusModelDO> list);

    PageResult<EqpStatusModelRespVO> convertPage(PageResult<EqpStatusModelDO> page);


}
