package com.cczn.pms.module.repair.convert.orderallocatedetail;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderallocatedetail.OrderAllocateDetailDO;

/**
 * 备件调拨详情 Convert
 *
 * @author 管理员
 */
@Mapper
public interface OrderAllocateDetailConvert {

    OrderAllocateDetailConvert INSTANCE = Mappers.getMapper(OrderAllocateDetailConvert.class);

    OrderAllocateDetailDO convert(OrderAllocateDetailCreateReqVO bean);

    OrderAllocateDetailDO convert(OrderAllocateDetailUpdateReqVO bean);

    OrderAllocateDetailRespVO convert(OrderAllocateDetailDO bean);

    List<OrderAllocateDetailRespVO> convertList(List<OrderAllocateDetailDO> list);

    PageResult<OrderAllocateDetailRespVO> convertPage(PageResult<OrderAllocateDetailDO> page);

    List<OrderAllocateDetailExcelVO> convertList02(List<OrderAllocateDetailDO> list);

}
