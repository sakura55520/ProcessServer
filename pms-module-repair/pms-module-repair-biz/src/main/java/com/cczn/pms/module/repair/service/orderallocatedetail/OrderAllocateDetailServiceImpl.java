package com.cczn.pms.module.repair.service.orderallocatedetail;

import com.cczn.pms.framework.common.util.collection.CollectionUtils;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailRespVO;
import com.cczn.pms.module.repair.convert.orderinbounddetail.OrderInboundDetailConvert;
import com.cczn.pms.module.repair.dal.dataobject.orderallocate.OrderAllocateDO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbound.OrderInboundDO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;
import com.cczn.pms.module.repair.dal.mysql.orderallocate.OrderAllocateMapper;
import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.api.warehouse.WarehouseApi;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderallocatedetail.OrderAllocateDetailDO;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.repair.convert.orderallocatedetail.OrderAllocateDetailConvert;
import com.cczn.pms.module.repair.dal.mysql.orderallocatedetail.OrderAllocateDetailMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.repair.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 备件调拨详情 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class OrderAllocateDetailServiceImpl implements OrderAllocateDetailService {

    @Resource
    private OrderAllocateDetailMapper orderAllocateDetailMapper;
    @Resource
    private OrderAllocateMapper orderAllocateMapper;
    @Resource
    private WarehouseApi warehouseApi;

    @Override
    public Long createOrderAllocateDetail(OrderAllocateDetailCreateReqVO createReqVO) {
        // 插入
        OrderAllocateDetailDO orderAllocateDetail = OrderAllocateDetailConvert.INSTANCE.convert(createReqVO);
        orderAllocateDetailMapper.insert(orderAllocateDetail);
        // 返回
        return orderAllocateDetail.getId();
    }

    @Override
    public void updateOrderAllocateDetail(OrderAllocateDetailUpdateReqVO updateReqVO) {
        // 校验存在
        validateOrderAllocateDetailExists(updateReqVO.getId());
        // 更新
        OrderAllocateDetailDO updateObj = OrderAllocateDetailConvert.INSTANCE.convert(updateReqVO);
        orderAllocateDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrderAllocateDetail(Long id) {
        // 校验存在
        validateOrderAllocateDetailExists(id);
        // 删除
        orderAllocateDetailMapper.deleteById(id);
    }

    @Override
    public void validateOrderAllocateDetailExists(Long id) {
        if (orderAllocateDetailMapper.selectById(id) == null) {
            throw exception(ORDER_ALLOCATE_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public OrderAllocateDetailDO getOrderAllocateDetail(Long id) {
        return orderAllocateDetailMapper.selectById(id);
    }

    @Override
    public List<OrderAllocateDetailDO> getOrderAllocateDetailList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return orderAllocateDetailMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<OrderAllocateDetailRespVO> getOrderAllocateDetailPage(OrderAllocateDetailPageReqVO pageReqVO) {
        PageResult<OrderAllocateDetailRespVO> res = new PageResult<>();

        PageResult<OrderAllocateDetailDO> pageResult = orderAllocateDetailMapper.selectPage(pageReqVO);
        if (CollectionUtils.isAnyEmpty(pageResult.getList())) {
            return res;
        }

        List<OrderAllocateDetailRespVO> orderAllocateDetailRespVOS = new ArrayList<>();

        List<OrderAllocateDetailDO> orderAllocateDetailDOS = pageResult.getList();
        for (OrderAllocateDetailDO orderAllocateDetailDO : orderAllocateDetailDOS) {
            //转换数据
            OrderAllocateDetailRespVO orderAllocateDetailRespVO = OrderAllocateDetailConvert.INSTANCE.convert(orderAllocateDetailDO);
            //入库单详情
            OrderAllocateDO orderAllocateDO = orderAllocateMapper.selectById(orderAllocateDetailRespVO.getRepairOrderAllocateId());
            orderAllocateDetailRespVO.setAllocateType(orderAllocateDO.getAllocateType());
            orderAllocateDetailRespVO.setFromWarehouseId(orderAllocateDO.getFromWarehouseId());
            orderAllocateDetailRespVO.setToWarehouseId(orderAllocateDO.getToWarehouseId());

            //仓库信息
            WarehouseDTO fromWarehouseDTO = warehouseApi.queryDTOById(orderAllocateDO.getFromWarehouseId());
            WarehouseDTO toWarehouseDTO = warehouseApi.queryDTOById(orderAllocateDO.getToWarehouseId());
            orderAllocateDetailRespVO.setFromWarehouse(fromWarehouseDTO.getNodeName());
            orderAllocateDetailRespVO.setToWarehouse(toWarehouseDTO.getNodeName());
            orderAllocateDetailRespVOS.add(orderAllocateDetailRespVO);
        }
        res.setTotal(pageResult.getTotal());
        res.setList(orderAllocateDetailRespVOS);

        return res;
    }

    @Override
    public List<OrderAllocateDetailDO> getOrderAllocateDetailList(OrderAllocateDetailExportReqVO exportReqVO) {
        return orderAllocateDetailMapper.selectList(exportReqVO);
    }

    @Override
    public List<OrderAllocateDetailDO> getDetailListByOrderAllocateId(Long allocateId) {
        return orderAllocateDetailMapper.selectByRepairOrderAllocateId(allocateId);
    }

}
