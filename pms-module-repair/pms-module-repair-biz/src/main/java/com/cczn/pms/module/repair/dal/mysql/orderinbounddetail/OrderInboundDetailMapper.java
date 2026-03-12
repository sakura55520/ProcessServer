package com.cczn.pms.module.repair.dal.mysql.orderinbounddetail;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailExportReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailPageReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 入库配件明细 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface OrderInboundDetailMapper extends BaseMapperX<OrderInboundDetailDO> {

    default PageResult<OrderInboundDetailDO> selectPage(OrderInboundDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderInboundDetailDO>()
                .eqIfPresent(OrderInboundDetailDO::getRepairId, reqVO.getRepairId())
                .eqIfPresent(OrderInboundDetailDO::getRepairNumber, reqVO.getRepairNumber())
                .likeIfPresent(OrderInboundDetailDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(OrderInboundDetailDO::getRepairModel, reqVO.getRepairModel())
                .eqIfPresent(OrderInboundDetailDO::getQuantity, reqVO.getQuantity())
                .orderByDesc(OrderInboundDetailDO::getId));
    }

    default List<OrderInboundDetailDO> selectList(OrderInboundDetailExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OrderInboundDetailDO>()
                .eqIfPresent(OrderInboundDetailDO::getRepairId, reqVO.getRepairId())
                .eqIfPresent(OrderInboundDetailDO::getRepairNumber, reqVO.getRepairNumber())
                .likeIfPresent(OrderInboundDetailDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(OrderInboundDetailDO::getRepairModel, reqVO.getRepairModel())
                .eqIfPresent(OrderInboundDetailDO::getQuantity, reqVO.getQuantity())
                .orderByDesc(OrderInboundDetailDO::getId));
    }

    default List<OrderInboundDetailDO> selectByRepairOrderInboundId(Long repairOrderInboundId) {
        return selectList(new LambdaQueryWrapperX<OrderInboundDetailDO>()
                .eq(OrderInboundDetailDO::getRepairOrderInboundId, repairOrderInboundId));
    }


}
