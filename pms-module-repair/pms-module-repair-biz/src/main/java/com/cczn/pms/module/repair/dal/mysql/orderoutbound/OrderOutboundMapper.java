package com.cczn.pms.module.repair.dal.mysql.orderoutbound;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundExportReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundPageReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbound.OrderOutboundDO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbounddetail.OrderOutboundDetailDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 备件入库记录 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface OrderOutboundMapper extends BaseMapperX<OrderOutboundDO> {

    default PageResult<OrderOutboundDO> selectPage(OrderOutboundPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderOutboundDO>()
                .eqIfPresent(OrderOutboundDO::getOutboundNumber, reqVO.getOutboundNumber())
                .eqIfPresent(OrderOutboundDO::getRepairOrderType, reqVO.getRepairOrderType())
                .eqIfPresent(OrderOutboundDO::getOutboundType, reqVO.getOutboundType())
                .eqIfPresent(OrderOutboundDO::getWarehouseId, reqVO.getWarehouseId())
                .betweenIfPresent(OrderOutboundDO::getOutboundDate, reqVO.getOutboundDate())
                .betweenIfPresent(OrderOutboundDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderOutboundDO::getId));
    }

    default List<OrderOutboundDO> selectList(OrderOutboundExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OrderOutboundDO>()
                .eqIfPresent(OrderOutboundDO::getOutboundNumber, reqVO.getOutboundNumber())
                .eqIfPresent(OrderOutboundDO::getRepairOrderType, reqVO.getRepairOrderType())
                .eqIfPresent(OrderOutboundDO::getOutboundType, reqVO.getOutboundType())
                .eqIfPresent(OrderOutboundDO::getWarehouseId, reqVO.getWarehouseId())
                .betweenIfPresent(OrderOutboundDO::getOutboundDate, reqVO.getOutboundDate())
                .betweenIfPresent(OrderOutboundDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderOutboundDO::getId));
    }

    default OrderOutboundDO selectByProcessInstanceIdAndRepairIdAndWarehouseId(String processInstanceId,
                                                                               Long repairId,Long warehouseId){
        MPJLambdaWrapper<OrderOutboundDO> wrapper = JoinWrappers.lambda(OrderOutboundDO.class);
        wrapper.selectAll(OrderOutboundDO.class)
                .distinct()
                .innerJoin(OrderOutboundDetailDO.class,
                        OrderOutboundDetailDO::getRepairOrderOutboundId,
                        OrderOutboundDO::getId)
                .eq(OrderOutboundDO::getWarehouseId,warehouseId)
                .eq(OrderOutboundDetailDO::getRepairId,repairId)
                .eq(OrderOutboundDetailDO::getTaskOrderNumber,processInstanceId);

        return selectJoinOne(OrderOutboundDO.class, wrapper);
    }


//    @Select("select * from repair_order_outbound where id = #{id}")
//    OrderOutboundDO selectAllById(@Param("id") Long id);
//
//
//    default OrderOutboundDO selectAllById(Long id) {
//        return selectOne(new LambdaQueryWrapperX<OrderOutboundDO>()
//            .eq(OrderOutboundDO::getId, id));
//    }


}
