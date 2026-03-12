package com.cczn.pms.module.repair.dal.mysql.orderinbound;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundExportReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundPageReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbound.OrderInboundDO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbound.OrderOutboundDO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 备件入库记录 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface OrderInboundMapper extends BaseMapperX<OrderInboundDO> {

    default PageResult<OrderInboundDO> selectPage(OrderInboundPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderInboundDO>()
                .eqIfPresent(OrderInboundDO::getInboundNumber, reqVO.getInboundNumber())
                .eqIfPresent(OrderInboundDO::getRepairOrderType, reqVO.getRepairOrderType())
                .eqIfPresent(OrderInboundDO::getInboundType, reqVO.getInboundType())
                .eqIfPresent(OrderInboundDO::getWarehouseId, reqVO.getWarehouseId())
                .betweenIfPresent(OrderInboundDO::getInBoundDate, reqVO.getInBoundDate())
                .betweenIfPresent(OrderInboundDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderInboundDO::getId));
    }

    default List<OrderInboundDO> selectList(OrderInboundExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OrderInboundDO>()
                .eqIfPresent(OrderInboundDO::getInboundNumber, reqVO.getInboundNumber())
                .eqIfPresent(OrderInboundDO::getRepairOrderType, reqVO.getRepairOrderType())
                .eqIfPresent(OrderInboundDO::getInboundType, reqVO.getInboundType())
                .eqIfPresent(OrderInboundDO::getWarehouseId, reqVO.getWarehouseId())
                .betweenIfPresent(OrderInboundDO::getInBoundDate, reqVO.getInBoundDate())
                .betweenIfPresent(OrderInboundDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderInboundDO::getId));
    }

    @Select("select * from repair_order_inbound where id = #{id}")
    OrderInboundDO selectAllById(@Param("id") Long id);


}
