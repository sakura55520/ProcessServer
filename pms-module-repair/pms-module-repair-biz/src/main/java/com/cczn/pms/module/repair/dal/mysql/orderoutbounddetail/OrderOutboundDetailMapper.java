package com.cczn.pms.module.repair.dal.mysql.orderoutbounddetail;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailExportReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailPageReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbounddetail.OrderOutboundDetailDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 备件出库明细 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface OrderOutboundDetailMapper extends BaseMapperX<OrderOutboundDetailDO> {

    default PageResult<OrderOutboundDetailDO> selectPage(OrderOutboundDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderOutboundDetailDO>()
                .eqIfPresent(OrderOutboundDetailDO::getRepairOrderOutboundId, reqVO.getRepairOrderOutboundId())
                .eqIfPresent(OrderOutboundDetailDO::getRepairId, reqVO.getRepairId())
                .likeIfPresent(OrderOutboundDetailDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(OrderOutboundDetailDO::getRepairNumber, reqVO.getRepairNumber())
                .eqIfPresent(OrderOutboundDetailDO::getRepairModel, reqVO.getRepairModel())
                .eqIfPresent(OrderOutboundDetailDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(OrderOutboundDetailDO::getEqpId, reqVO.getEqpId())
                .eqIfPresent(OrderOutboundDetailDO::getTaskOrderNumber, reqVO.getTaskOrderNumber())
                .eqIfPresent(OrderOutboundDetailDO::getReason, reqVO.getReason())
                .eqIfPresent(OrderOutboundDetailDO::getOwner, reqVO.getOwner())
                .orderByDesc(OrderOutboundDetailDO::getId));
    }

    default List<OrderOutboundDetailDO> selectList(OrderOutboundDetailExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OrderOutboundDetailDO>()
                .eqIfPresent(OrderOutboundDetailDO::getRepairOrderOutboundId, reqVO.getRepairOrderOutboundId())
                .eqIfPresent(OrderOutboundDetailDO::getRepairId, reqVO.getRepairId())
                .likeIfPresent(OrderOutboundDetailDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(OrderOutboundDetailDO::getRepairNumber, reqVO.getRepairNumber())
                .eqIfPresent(OrderOutboundDetailDO::getRepairModel, reqVO.getRepairModel())
                .eqIfPresent(OrderOutboundDetailDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(OrderOutboundDetailDO::getEqpId, reqVO.getEqpId())
                .eqIfPresent(OrderOutboundDetailDO::getTaskOrderNumber, reqVO.getTaskOrderNumber())
                .eqIfPresent(OrderOutboundDetailDO::getReason, reqVO.getReason())
                .eqIfPresent(OrderOutboundDetailDO::getOwner, reqVO.getOwner())
                .orderByDesc(OrderOutboundDetailDO::getId));
    }

    default List<OrderOutboundDetailDO> selectListByOrderOutboundId(Long orderOutboundId) {
        return selectList(new LambdaQueryWrapperX<OrderOutboundDetailDO>()
                .eq(OrderOutboundDetailDO::getRepairOrderOutboundId, orderOutboundId));

    }
}
