package com.cczn.pms.module.repair.convert.orderoutbounddetail;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailExcelVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailRespVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbounddetail.OrderOutboundDetailDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 备件出库明细 Convert
 *
 * @author 管理员
 */
@Mapper
public interface OrderOutboundDetailConvert {

    OrderOutboundDetailConvert INSTANCE = Mappers.getMapper(OrderOutboundDetailConvert.class);

    OrderOutboundDetailDO convert(OrderOutboundDetailCreateReqVO bean);

    OrderOutboundDetailDO convert(OrderOutboundDetailUpdateReqVO bean);

    OrderOutboundDetailRespVO convert(OrderOutboundDetailDO bean);

    List<OrderOutboundDetailRespVO> convertList(List<OrderOutboundDetailDO> list);

    PageResult<OrderOutboundDetailRespVO> convertPage(PageResult<OrderOutboundDetailDO> page);

    List<OrderOutboundDetailExcelVO> convertList02(List<OrderOutboundDetailDO> list);

}
