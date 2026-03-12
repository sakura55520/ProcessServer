package com.cczn.pms.module.repair.service.orderinbounddetail;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.collection.CollectionUtils;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.*;
import com.cczn.pms.module.repair.convert.orderinbounddetail.OrderInboundDetailConvert;
import com.cczn.pms.module.repair.dal.dataobject.orderinbound.OrderInboundDO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;
import com.cczn.pms.module.repair.dal.mysql.orderinbound.OrderInboundMapper;
import com.cczn.pms.module.repair.dal.mysql.orderinbounddetail.OrderInboundDetailMapper;
import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.api.warehouse.WarehouseApi;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ORDER_INBOUND_NOT_EXISTS;

/**
 * 入库配件明细 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class OrderInboundDetailServiceImpl implements OrderInboundDetailService {

    @Resource
    private OrderInboundDetailMapper orderInboundDetailMapper;

    @Resource
    private OrderInboundMapper orderInboundMapper;

    @Resource
    private WarehouseApi warehouseApi;

    @Override
    public Long createOrderInboundDetail(OrderInboundDetailCreateReqVO createReqVO) {
        // 插入
        OrderInboundDetailDO orderInboundDetail = OrderInboundDetailConvert.INSTANCE.convert(createReqVO);
        orderInboundDetailMapper.insert(orderInboundDetail);
        // 返回
        return orderInboundDetail.getId();
    }

    @Override
    public void updateOrderInboundDetail(OrderInboundDetailUpdateReqVO updateReqVO) {
        // 校验存在
        validateOrderInboundDetailExists(updateReqVO.getId());
        // 更新
        OrderInboundDetailDO updateObj = OrderInboundDetailConvert.INSTANCE.convert(updateReqVO);
        orderInboundDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrderInboundDetail(Long id) {
        // 校验存在
        validateOrderInboundDetailExists(id);
        // 删除
        orderInboundDetailMapper.deleteById(id);
    }

    @Override
    public void validateOrderInboundDetailExists(Long id) {
        if (orderInboundDetailMapper.selectById(id) == null) {
            throw exception(ORDER_INBOUND_NOT_EXISTS);
        }
    }

    @Override
    public OrderInboundDetailDO getOrderInboundDetail(Long id) {
        return orderInboundDetailMapper.selectById(id);
    }

    @Override
    public List<OrderInboundDetailDO> getOrderInboundDetailList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return orderInboundDetailMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<OrderInboundDetailRespVO> getOrderInboundDetailPage(OrderInboundDetailPageReqVO pageReqVO) {
        PageResult<OrderInboundDetailRespVO> res = new PageResult<>();

        PageResult<OrderInboundDetailDO> pageResult = orderInboundDetailMapper.selectPage(pageReqVO);
        if (CollectionUtils.isAnyEmpty(pageResult.getList())) {
            return res;
        }

        List<OrderInboundDetailRespVO> orderInboundDetailRespVOS = new ArrayList<>();

        List<OrderInboundDetailDO> orderInboundDetailDOS = pageResult.getList();
        for (OrderInboundDetailDO orderInboundDetailDO : orderInboundDetailDOS) {

            //转换数据
            OrderInboundDetailRespVO orderInboundDetailRespVO = OrderInboundDetailConvert.INSTANCE.convert(orderInboundDetailDO);

            //入库单详情
            OrderInboundDO orderInboundDO = orderInboundMapper.selectById(orderInboundDetailRespVO.getRepairOrderInboundId());
            orderInboundDetailRespVO.setInboundType(orderInboundDO.getInboundType());
            orderInboundDetailRespVO.setWarehouseId(orderInboundDO.getWarehouseId());

            //仓库信息
            WarehouseDTO warehouseDTO = warehouseApi.queryDTOById(orderInboundDO.getWarehouseId());
            orderInboundDetailRespVO.setWarehouse(warehouseDTO.getNodeName());
            orderInboundDetailRespVOS.add(orderInboundDetailRespVO);
        }
        res.setTotal(pageResult.getTotal());
        res.setList(orderInboundDetailRespVOS);

        return res;
    }

    @Override
    public List<OrderInboundDetailDO> getOrderInboundDetailList(OrderInboundDetailExportReqVO exportReqVO) {
        return orderInboundDetailMapper.selectList(exportReqVO);
    }

    @Override
    public List<OrderInboundDetailDO> getDetailListByOrderInboundId(Long orderInboundId) {
        return orderInboundDetailMapper.selectByRepairOrderInboundId(orderInboundId);
    }


}
