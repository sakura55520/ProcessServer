package com.cczn.pms.module.repair.dal.mysql.orderallocate;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.repair.dal.dataobject.orderallocate.OrderAllocateDO;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.repair.controller.admin.orderallocate.vo.*;

/**
 * 备件调拨 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface OrderAllocateMapper extends BaseMapperX<OrderAllocateDO> {

    default PageResult<OrderAllocateDO> selectPage(OrderAllocatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderAllocateDO>()
                .eqIfPresent(OrderAllocateDO::getAllocateNumber, reqVO.getAllocateNumber())
                .eqIfPresent(OrderAllocateDO::getRepairOrderType, reqVO.getRepairOrderType())
                .eqIfPresent(OrderAllocateDO::getAllocateType, reqVO.getAllocateType())
                .eqIfPresent(OrderAllocateDO::getFromWarehouseId, reqVO.getFromWarehouseId())
                .eqIfPresent(OrderAllocateDO::getToWarehouseId, reqVO.getToWarehouseId())
                .betweenIfPresent(OrderAllocateDO::getAllocateDate, reqVO.getAllocateDate())
                .betweenIfPresent(OrderAllocateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderAllocateDO::getId));
    }

    default List<OrderAllocateDO> selectList(OrderAllocateExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OrderAllocateDO>()
                .eqIfPresent(OrderAllocateDO::getAllocateNumber, reqVO.getAllocateNumber())
                .eqIfPresent(OrderAllocateDO::getRepairOrderType, reqVO.getRepairOrderType())
                .eqIfPresent(OrderAllocateDO::getAllocateType, reqVO.getAllocateType())
                .eqIfPresent(OrderAllocateDO::getFromWarehouseId, reqVO.getFromWarehouseId())
                .eqIfPresent(OrderAllocateDO::getToWarehouseId, reqVO.getToWarehouseId())
                .betweenIfPresent(OrderAllocateDO::getAllocateDate, reqVO.getAllocateDate())
                .betweenIfPresent(OrderAllocateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderAllocateDO::getId));
    }

}
