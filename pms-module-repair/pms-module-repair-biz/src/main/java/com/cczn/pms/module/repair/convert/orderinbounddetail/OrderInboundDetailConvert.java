package com.cczn.pms.module.repair.convert.orderinbounddetail;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailExcelVO;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailRespVO;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 入库配件明细 Convert
 *
 * @author 管理员
 */
@Mapper
public interface OrderInboundDetailConvert {

    OrderInboundDetailConvert INSTANCE = Mappers.getMapper(OrderInboundDetailConvert.class);

    OrderInboundDetailDO convert(OrderInboundDetailCreateReqVO bean);

    OrderInboundDetailDO convert(OrderInboundDetailUpdateReqVO bean);

    OrderInboundDetailRespVO convert(OrderInboundDetailDO bean);

    List<OrderInboundDetailRespVO> convertList(List<OrderInboundDetailDO> list);

    PageResult<OrderInboundDetailRespVO> convertPage(PageResult<OrderInboundDetailDO> page);

    List<OrderInboundDetailExcelVO> convertList02(List<OrderInboundDetailDO> list);

}
