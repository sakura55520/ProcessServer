package com.cczn.pms.module.repair.service.orderoutbound;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundExportReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundUpdateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OrderOutboundDetailCreateReqVO;
import com.cczn.pms.module.repair.convert.orderoutbound.OrderOutboundConvert;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbound.OrderOutboundDO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbounddetail.OrderOutboundDetailDO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import com.cczn.pms.module.repair.dal.mysql.orderoutbound.OrderOutboundMapper;
import com.cczn.pms.module.repair.service.orderitem.OrderItemService;
import com.cczn.pms.module.repair.service.orderoutbounddetail.OrderOutboundDetailService;
import com.cczn.pms.module.repair.service.warehousestock.WarehouseStockService;
import com.cczn.pms.module.repair.util.uuid.UniqueIdGeneratorUtils;
import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.api.warehouse.WarehouseApi;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ORDER_OUTBOUND_NOT_EXISTS;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.WAREHOUSE_STOCK_NOT_EXISTS;

/**
 * 备件入库记录 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class OrderOutboundServiceImpl implements OrderOutboundService {

    @Resource
    private OrderOutboundMapper orderOutboundMapper;

    @Resource
    private OrderOutboundDetailService orderOutboundDetailService;

    @Resource
    private WarehouseStockService warehouseStockService;

    @Resource
    private OrderItemService orderItemService;

    @Resource
    private WarehouseApi warehouseApi;

    @Override
    @Transactional
    public String createOrderOutbound(OrderOutboundCreateReqVO createReqVO) {

        // 插入
        OrderOutboundDO orderOutbound = OrderOutboundConvert.INSTANCE.convert(createReqVO);
        if(orderOutbound.getOutboundNumber() == null){
            orderOutbound.setOutboundNumber(UniqueIdGeneratorUtils.generate32BitUniqueId());
        }
        orderOutboundMapper.insert(orderOutbound);

        //去更新库存;如果失败则回退
        List<OrderOutboundDetailCreateReqVO> reqVOS = createReqVO.getOrderOutboundDetailList();
        for (OrderOutboundDetailCreateReqVO orderOutboundDetailCreateReqVO : reqVOS) {

            //增加出库单明细
            orderOutboundDetailCreateReqVO.setRepairOrderOutboundId(orderOutbound.getId());
            orderOutboundDetailService.createOrderOutboundDetail(orderOutboundDetailCreateReqVO);

            //更新库存；如果失败会全部回退
            WarehouseStockDO warehouseStockDO = warehouseStockService.getByWarehouseIdAndRepairId(orderOutbound.getWarehouseId(), orderOutboundDetailCreateReqVO.getRepairId());
            if (warehouseStockDO == null) {
                throw exception(WAREHOUSE_STOCK_NOT_EXISTS);
            }

            //因为是扣库存，所以这里是 减
            warehouseStockService.updateWarehouseStock(warehouseStockDO.getId(), orderOutbound.getWarehouseId(), orderOutboundDetailCreateReqVO.getRepairId(), -orderOutboundDetailCreateReqVO.getQuantity());

            orderItemService.createOrderItem(buildOrderItemCreateReqVo(orderOutbound, orderOutboundDetailCreateReqVO.getRepairId(), orderOutboundDetailCreateReqVO.getRepairName(), -orderOutboundDetailCreateReqVO.getQuantity(),orderOutboundDetailCreateReqVO.getTaskOrderNumber()));

        }

        // 返回
        return orderOutbound.getOutboundNumber();
    }

    private OrderItemCreateReqVO buildOrderItemCreateReqVo(OrderOutboundDO orderOutboundDO, Long repairId, String repairName,
                                                           int quantity,String taskOrderNumber) {

        WarehouseDTO warehouseDTO = warehouseApi.queryDTOById(orderOutboundDO.getWarehouseId());
        OrderItemCreateReqVO orderItemCreateReqVO = new OrderItemCreateReqVO();
        orderItemCreateReqVO.setDate(LocalDateTime.now());
        orderItemCreateReqVO.setRepairId(repairId);
        orderItemCreateReqVO.setRepairName(repairName);
        orderItemCreateReqVO.setType(orderOutboundDO.getOutboundType());
        orderItemCreateReqVO.setRepairOrderType(orderOutboundDO.getRepairOrderType());
        orderItemCreateReqVO.setWarehouseId(orderOutboundDO.getWarehouseId());
        orderItemCreateReqVO.setWarehouse(warehouseDTO.getNodeName());
        orderItemCreateReqVO.setNumber(orderOutboundDO.getOutboundNumber());
        orderItemCreateReqVO.setTaskOrderNumber(taskOrderNumber);
        orderItemCreateReqVO.setQuantity(quantity);
        return orderItemCreateReqVO;
    }

    //记录一条备件增加明细
    private void addOrderItem(OrderItemCreateReqVO orderItemCreateReqVO) {
        orderItemService.createOrderItem(orderItemCreateReqVO);
    }

    @Override
    public void updateOrderOutbound(OrderOutboundUpdateReqVO updateReqVO) {
        // 校验存在
        validateOrderOutboundExists(updateReqVO.getId());
        // 更新
        OrderOutboundDO updateObj = OrderOutboundConvert.INSTANCE.convert(updateReqVO);
        orderOutboundMapper.updateById(updateObj);
    }

    @Override
    public void closeOrderOutbound(Long outBoundDetailId) {
        // 校验存在
        orderOutboundDetailService.validateOrderOutboundDetailExists(outBoundDetailId);
        OrderOutboundDetailDO orderOutboundDetail = orderOutboundDetailService.getOrderOutboundDetail(outBoundDetailId);

        OrderOutboundDO orderOutbountDO = orderOutboundMapper.selectById(orderOutboundDetail.getRepairOrderOutboundId());

        // 库存全部加回去
        List<OrderOutboundDetailDO> orderOutboundDetailDOS = orderOutboundDetailService.getDetailListByOrderOutboundId(orderOutbountDO.getId());

        for (OrderOutboundDetailDO orderOutboundDetailDO : orderOutboundDetailDOS) {
            //更新库存
            WarehouseStockDO warehouseStockDO = warehouseStockService.getByWarehouseIdAndRepairId(orderOutbountDO.getWarehouseId(), orderOutboundDetailDO.getRepairId());

            //这里是关闭出库单,所以库存需要加回去
            warehouseStockService.updateWarehouseStock(warehouseStockDO.getId(), warehouseStockDO.getWarehouseId(), orderOutboundDetailDO.getRepairId(), orderOutboundDetailDO.getQuantity());

            //增加一条明细；  因为是加回库存，所以这里是 加
            OrderItemCreateReqVO orderItemCreateReqVO = buildOrderItemCreateReqVo(orderOutbountDO, orderOutboundDetailDO.getRepairId(), orderOutboundDetailDO.getRepairName(), orderOutboundDetailDO.getQuantity(),orderOutboundDetailDO.getTaskOrderNumber());
            orderItemCreateReqVO.setType("关闭");
            orderItemService.createOrderItem(orderItemCreateReqVO);

            //删除详情
            orderOutboundDetailService.deleteOrderOutboundDetail(orderOutboundDetailDO.getId());
        }

        orderOutboundMapper.deleteById(orderOutbountDO);

    }


    @Override
    public void deleteOrderOutbound(Long id) {
        // 校验存在
        validateOrderOutboundExists(id);
        // 删除
        orderOutboundMapper.deleteById(id);
    }

    private void validateOrderOutboundExists(Long id) {
        if (orderOutboundMapper.selectById(id) == null) {
            throw exception(ORDER_OUTBOUND_NOT_EXISTS);
        }
    }

    @Override
    public OrderOutboundDO getOrderOutbound(Long id) {
        return orderOutboundMapper.selectById(id);
    }

    @Override
    public List<OrderOutboundDO> getOrderOutboundList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return orderOutboundMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<OrderOutboundDO> getOrderOutboundPage(OrderOutboundPageReqVO pageReqVO) {
        return orderOutboundMapper.selectPage(pageReqVO);
    }

    @Override
    public List<OrderOutboundDO> getOrderOutboundList(OrderOutboundExportReqVO exportReqVO) {
        return orderOutboundMapper.selectList(exportReqVO);
    }

}
