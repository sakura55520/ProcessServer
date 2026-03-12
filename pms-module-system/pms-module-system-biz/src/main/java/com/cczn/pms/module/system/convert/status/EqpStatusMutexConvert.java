package com.cczn.pms.module.system.convert.status;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.system.controller.admin.status.vo.EqpStatusMutexCreateReqVO;
import com.cczn.pms.module.system.controller.admin.status.vo.EqpStatusMutexRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusMutexDO;

/**
 * 状态模型-互斥配置 Convert
 *
 * @author 管理员
 */
@Mapper
public interface EqpStatusMutexConvert {

    EqpStatusMutexConvert INSTANCE = Mappers.getMapper(EqpStatusMutexConvert.class);

    EqpStatusMutexDO convert(EqpStatusMutexCreateReqVO bean);

    List<EqpStatusMutexDO> convertList01(List<EqpStatusMutexCreateReqVO> list);


    EqpStatusMutexRespVO convert(EqpStatusMutexDO bean);

    List<EqpStatusMutexRespVO> convertList(List<EqpStatusMutexDO> list);

    PageResult<EqpStatusMutexRespVO> convertPage(PageResult<EqpStatusMutexDO> page);


}
