package com.cczn.pms.module.repair.convert.orderitem;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemRespVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderitem.OrderItemDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 出入库明细记录 Convert
 *
 * @author 管理员
 */
@Mapper
public interface OrderItemConvert {

    OrderItemConvert INSTANCE = Mappers.getMapper(OrderItemConvert.class);

    OrderItemDO convert(OrderItemCreateReqVO bean);

    OrderItemDO convert(OrderItemUpdateReqVO bean);

    OrderItemRespVO convert(OrderItemDO bean);

    List<OrderItemRespVO> convertList(List<OrderItemDO> list);

    PageResult<OrderItemRespVO> convertPage(PageResult<OrderItemDO> page);

//    List<OrderItemExcelVO> convertList02(List<OrderItemDO> list);

}
