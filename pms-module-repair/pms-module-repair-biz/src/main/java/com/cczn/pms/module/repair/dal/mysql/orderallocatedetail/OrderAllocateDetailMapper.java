package com.cczn.pms.module.repair.dal.mysql.orderallocatedetail;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.repair.dal.dataobject.orderallocatedetail.OrderAllocateDetailDO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo.*;

/**
 * 备件调拨详情 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface OrderAllocateDetailMapper extends BaseMapperX<OrderAllocateDetailDO> {

    default PageResult<OrderAllocateDetailDO> selectPage(OrderAllocateDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderAllocateDetailDO>()
                .eqIfPresent(OrderAllocateDetailDO::getRepairId, reqVO.getRepairId())
                .eqIfPresent(OrderAllocateDetailDO::getRepairNumber, reqVO.getRepairNumber())
                .likeIfPresent(OrderAllocateDetailDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(OrderAllocateDetailDO::getRepairModel, reqVO.getRepairModel())
                .eqIfPresent(OrderAllocateDetailDO::getQuantity, reqVO.getQuantity())
                .orderByDesc(OrderAllocateDetailDO::getId));
    }

    default List<OrderAllocateDetailDO> selectList(OrderAllocateDetailExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OrderAllocateDetailDO>()
                .eqIfPresent(OrderAllocateDetailDO::getRepairOrderAllocateId, reqVO.getRepairOrderAllocateId())
                .eqIfPresent(OrderAllocateDetailDO::getRepairId, reqVO.getRepairId())
                .eqIfPresent(OrderAllocateDetailDO::getRepairNumber, reqVO.getRepairNumber())
                .likeIfPresent(OrderAllocateDetailDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(OrderAllocateDetailDO::getRepairModel, reqVO.getRepairModel())
                .eqIfPresent(OrderAllocateDetailDO::getQuantity, reqVO.getQuantity())
                .betweenIfPresent(OrderAllocateDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderAllocateDetailDO::getId));
    }

    default List<OrderAllocateDetailDO> selectByRepairOrderAllocateId(Long allocateId){
        return selectList(new LambdaQueryWrapperX<OrderAllocateDetailDO>()
                .eq(OrderAllocateDetailDO::getRepairOrderAllocateId, allocateId));
    }
}
