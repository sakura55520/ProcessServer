package com.cczn.pms.module.system.convert.status;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.system.controller.admin.status.vo.EqpStatusRelationCreateReqVO;
import com.cczn.pms.module.system.controller.admin.status.vo.EqpStatusRelationRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusRelationDO;

/**
 * 设备状态模型与设备的关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface EqpStatusRelationConvert {

    EqpStatusRelationConvert INSTANCE = Mappers.getMapper(EqpStatusRelationConvert.class);

    EqpStatusRelationDO convert(EqpStatusRelationCreateReqVO bean);

    List<EqpStatusRelationDO> convertList03(List<EqpStatusRelationCreateReqVO> list);


    EqpStatusRelationRespVO convert(EqpStatusRelationDO bean);

    List<EqpStatusRelationRespVO> convertList(List<EqpStatusRelationDO> list);

    PageResult<EqpStatusRelationRespVO> convertPage(PageResult<EqpStatusRelationDO> page);


}
