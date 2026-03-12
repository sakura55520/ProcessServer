package com.cczn.pms.module.repair.convert.orderallocate;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.repair.controller.admin.orderallocate.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderallocate.OrderAllocateDO;

/**
 * 备件调拨 Convert
 *
 * @author 管理员
 */
@Mapper
public interface OrderAllocateConvert {

    OrderAllocateConvert INSTANCE = Mappers.getMapper(OrderAllocateConvert.class);

    OrderAllocateDO convert(OrderAllocateCreateReqVO bean);

    OrderAllocateDO convert(OrderAllocateUpdateReqVO bean);

    OrderAllocateRespVO convert(OrderAllocateDO bean);

    List<OrderAllocateRespVO> convertList(List<OrderAllocateDO> list);

    PageResult<OrderAllocateRespVO> convertPage(PageResult<OrderAllocateDO> page);

    List<OrderAllocateExcelVO> convertList02(List<OrderAllocateDO> list);

}
