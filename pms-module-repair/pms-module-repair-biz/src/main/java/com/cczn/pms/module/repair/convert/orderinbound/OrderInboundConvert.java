package com.cczn.pms.module.repair.convert.orderinbound;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundExcelVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundRespVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbound.OrderInboundDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 备件入库记录 Convert
 *
 * @author 管理员
 */
@Mapper
public interface OrderInboundConvert {

    OrderInboundConvert INSTANCE = Mappers.getMapper(OrderInboundConvert.class);

    OrderInboundDO convert(OrderInboundCreateReqVO bean);

    OrderInboundDO convert(OrderInboundUpdateReqVO bean);

    OrderInboundRespVO convert(OrderInboundDO bean);

    List<OrderInboundRespVO> convertList(List<OrderInboundDO> list);

    PageResult<OrderInboundRespVO> convertPage(PageResult<OrderInboundDO> page);

    List<OrderInboundExcelVO> convertList02(List<OrderInboundDO> list);

}
