package com.cczn.pms.module.repair.dal.mysql.orderitem;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemPageReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderitem.OrderItemDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 出入库明细记录 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface OrderItemMapper extends BaseMapperX<OrderItemDO> {

    default PageResult<OrderItemDO> selectPage(OrderItemPageReqVO reqVO) {

        return selectPage(reqVO, new LambdaQueryWrapperX<OrderItemDO>()
                .eqIfPresent(OrderItemDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(OrderItemDO::getRepairId, reqVO.getRepairId())
                .orderByDesc(OrderItemDO::getId));
    }

//    default List<OrderItemDO> selectList(OrderItemExportReqVO reqVO) {
//        return selectList(new LambdaQueryWrapperX<OrderItemDO>()
//                .eqIfPresent(OrderItemDO::getNumber, reqVO.getNumber())
//                .likeIfPresent(OrderItemDO::getRepairName, reqVO.getRepairName())
//                .eqIfPresent(OrderItemDO::getQuantity, reqVO.getQuantity())
//                .eqIfPresent(OrderItemDO::getRepairOrderType, reqVO.getRepairOrderType())
//                .eqIfPresent(OrderItemDO::getType, reqVO.getType())
//                .eqIfPresent(OrderItemDO::getWarehouse, reqVO.getWarehouse())
//                .betweenIfPresent(OrderItemDO::getDate, reqVO.getDate())
//                .eqIfPresent(OrderItemDO::getTaskOrderNumber, reqVO.getTaskOrderNumber())
//                .betweenIfPresent(OrderItemDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(OrderItemDO::getId));
//    }

}
