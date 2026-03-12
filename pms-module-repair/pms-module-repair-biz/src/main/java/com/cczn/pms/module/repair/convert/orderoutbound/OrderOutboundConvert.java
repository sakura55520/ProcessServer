package com.cczn.pms.module.repair.convert.orderoutbound;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundExcelVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundRespVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbound.OrderOutboundDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 备件入库记录 Convert
 *
 * @author 管理员
 */
@Mapper
public interface OrderOutboundConvert {

    OrderOutboundConvert INSTANCE = Mappers.getMapper(OrderOutboundConvert.class);

    OrderOutboundDO convert(OrderOutboundCreateReqVO bean);

    OrderOutboundDO convert(OrderOutboundUpdateReqVO bean);

    OrderOutboundRespVO convert(OrderOutboundDO bean);

    List<OrderOutboundRespVO> convertList(List<OrderOutboundDO> list);

    PageResult<OrderOutboundRespVO> convertPage(PageResult<OrderOutboundDO> page);

    List<OrderOutboundExcelVO> convertList02(List<OrderOutboundDO> list);

}
