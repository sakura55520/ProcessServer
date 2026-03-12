package com.cczn.pms.module.repair.service.orderallocate;

import com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo.OrderAllocateDetailCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockCreateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderallocatedetail.OrderAllocateDetailDO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbound.OrderInboundDO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import com.cczn.pms.module.repair.service.orderallocatedetail.OrderAllocateDetailService;
import com.cczn.pms.module.repair.service.orderitem.OrderItemService;
import com.cczn.pms.module.repair.service.warehousestock.WarehouseStockService;
import com.cczn.pms.module.repair.util.uuid.UniqueIdGeneratorUtils;
import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.api.warehouse.WarehouseApi;
import com.cczn.pms.module.system.enums.ErrorCodeConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import com.cczn.pms.module.repair.controller.admin.orderallocate.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderallocate.OrderAllocateDO;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.repair.convert.orderallocate.OrderAllocateConvert;
import com.cczn.pms.module.repair.dal.mysql.orderallocate.OrderAllocateMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.repair.enums.ErrorCodeConstants.*;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.WAREHOUSE_STOCK_NOT_EXISTS;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 备件调拨 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class OrderAllocateServiceImpl implements OrderAllocateService {

    @Resource
    private OrderAllocateMapper orderAllocateMapper;
    @Resource
    private OrderAllocateDetailService orderAllocateDetailService;
    @Resource
    private WarehouseStockService warehouseStockService;
    @Resource
    private OrderItemService orderItemService;
    @Autowired
    private WarehouseApi warehouseApi;

    @Override
    @Transactional
    public Long createOrderAllocate(OrderAllocateCreateReqVO createReqVO) {
        // 插入
        OrderAllocateDO orderAllocate = OrderAllocateConvert.INSTANCE.convert(createReqVO);
        if (orderAllocate.getAllocateNumber() == null){
            //生成调拨单号
            orderAllocate.setAllocateNumber(UniqueIdGeneratorUtils.generate32BitUniqueId());
        }
        orderAllocateMapper.insert(orderAllocate);

        for (OrderAllocateDetailCreateReqVO orderAllocateDetailCreateReqVO : createReqVO.getOrderAllocateDetailList()) {
            // 创建配件库
            orderAllocateDetailCreateReqVO.setRepairOrderAllocateId(orderAllocate.getId());
            // 创建调拨物料详情
            orderAllocateDetailService.createOrderAllocateDetail(orderAllocateDetailCreateReqVO);

            // 调拨出库仓
            WarehouseStockDO fromWarehouseStockDO = warehouseStockService.getByWarehouseIdAndRepairId(createReqVO.getFromWarehouseId(), orderAllocateDetailCreateReqVO.getRepairId());
            // 如果库存单不存在
            if (fromWarehouseStockDO == null) {
                throw exception(WAREHOUSE_STOCK_NOT_EXISTS);
            }
            // 扣库存
            warehouseStockService.updateWarehouseStock(fromWarehouseStockDO, -orderAllocateDetailCreateReqVO.getQuantity());

            // 调拨入库仓
            WarehouseStockDO toWarehouseStockDO = warehouseStockService.getByWarehouseIdAndRepairId(createReqVO.getToWarehouseId(), orderAllocateDetailCreateReqVO.getRepairId());
            // 该仓不存在备件 新建
            if (toWarehouseStockDO == null) {
                WarehouseStockCreateReqVO warehouseStockCreateReqVO = new WarehouseStockCreateReqVO();
                warehouseStockCreateReqVO.setStock(orderAllocateDetailCreateReqVO.getQuantity());
                warehouseStockCreateReqVO.setWarehouseId(createReqVO.getToWarehouseId());
                warehouseStockCreateReqVO.setRepairId(orderAllocateDetailCreateReqVO.getRepairId());
                warehouseStockCreateReqVO.setRepairName(orderAllocateDetailCreateReqVO.getRepairName());
                warehouseStockCreateReqVO.setRepairNumber(orderAllocateDetailCreateReqVO.getRepairNumber());
                warehouseStockService.createWarehouseStock(warehouseStockCreateReqVO);
            } else {
                // 存在备件 更新
                warehouseStockService.updateWarehouseStock(toWarehouseStockDO, orderAllocateDetailCreateReqVO.getQuantity());
            }

            //入库单明细
            addOrderItem(buildOrderItemCreateReqVo(orderAllocate, orderAllocateDetailCreateReqVO.getRepairId(), orderAllocateDetailCreateReqVO.getRepairName(), orderAllocateDetailCreateReqVO.getQuantity()));
        }
        // 返回
        return orderAllocate.getId();
    }

    @Override
    public void updateOrderAllocate(OrderAllocateUpdateReqVO updateReqVO) {
        // 校验存在
        validateOrderAllocateExists(updateReqVO.getId());
        // 更新
        OrderAllocateDO updateObj = OrderAllocateConvert.INSTANCE.convert(updateReqVO);
        orderAllocateMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrderAllocate(Long id) {
        // 校验存在
        validateOrderAllocateExists(id);
        // 删除
        orderAllocateMapper.deleteById(id);
    }

    private void validateOrderAllocateExists(Long id) {
        if (orderAllocateMapper.selectById(id) == null) {
            throw exception(ORDER_ALLOCATE_NOT_EXISTS);
        }
    }

    @Override
    public OrderAllocateDO getOrderAllocate(Long id) {
        return orderAllocateMapper.selectById(id);
    }

    @Override
    public List<OrderAllocateDO> getOrderAllocateList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return orderAllocateMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<OrderAllocateDO> getOrderAllocatePage(OrderAllocatePageReqVO pageReqVO) {
        return orderAllocateMapper.selectPage(pageReqVO);
    }

    @Override
    public List<OrderAllocateDO> getOrderAllocateList(OrderAllocateExportReqVO exportReqVO) {
        return orderAllocateMapper.selectList(exportReqVO);
    }

    //记录一条备件调拨明细
    private void addOrderItem(OrderItemCreateReqVO orderItemCreateReqVO) {
        orderItemService.createOrderItem(orderItemCreateReqVO);
    }

    private OrderItemCreateReqVO buildOrderItemCreateReqVo(OrderAllocateDO orderAllocateDO, Long repairId, String repairName, int quantity) {
        WarehouseDTO fromWarehouseDTO = warehouseApi.queryDTOById(orderAllocateDO.getFromWarehouseId());
        WarehouseDTO toWarehouseDTO = warehouseApi.queryDTOById(orderAllocateDO.getToWarehouseId());
        OrderItemCreateReqVO orderItemCreateReqVO = new OrderItemCreateReqVO();
        orderItemCreateReqVO.setDate(LocalDateTime.now());
        orderItemCreateReqVO.setRepairId(repairId);
        orderItemCreateReqVO.setRepairName(repairName);
        orderItemCreateReqVO.setType(orderAllocateDO.getAllocateType());
        orderItemCreateReqVO.setRepairOrderType(orderAllocateDO.getRepairOrderType());
        orderItemCreateReqVO.setWarehouseId(orderAllocateDO.getFromWarehouseId());
        orderItemCreateReqVO.setWarehouse(fromWarehouseDTO.getNodeName() + "/" + toWarehouseDTO.getNodeName());
        orderItemCreateReqVO.setNumber(orderAllocateDO.getAllocateNumber());
        orderItemCreateReqVO.setQuantity(quantity);
        return orderItemCreateReqVO;
    }


    @Override
    public void closeOrderAllocate(Long allocateDetailId) {
        // 校验存在
        orderAllocateDetailService.validateOrderAllocateDetailExists(allocateDetailId);
        OrderAllocateDetailDO orderAllocateDetail = orderAllocateDetailService.getOrderAllocateDetail(allocateDetailId);
        OrderAllocateDO orderAllocateDO = orderAllocateMapper.selectById(orderAllocateDetail.getRepairOrderAllocateId());
        List<OrderAllocateDetailDO> orderAllocateDetailDOS = orderAllocateDetailService.getDetailListByOrderAllocateId(orderAllocateDO.getId());
        for (OrderAllocateDetailDO orderAllocateDetailDO : orderAllocateDetailDOS) {
            //更新出库库存
            WarehouseStockDO fromWarehouseStockDO = warehouseStockService.getByWarehouseIdAndRepairId(orderAllocateDO.getFromWarehouseId(), orderAllocateDetailDO.getRepairId());
            //这里是出库关闭,需要加回来
            warehouseStockService.updateWarehouseStock(fromWarehouseStockDO, orderAllocateDetailDO.getQuantity());
            //更新入库库存
            WarehouseStockDO toWarehouseStockDO = warehouseStockService.getByWarehouseIdAndRepairId(orderAllocateDO.getToWarehouseId(), orderAllocateDetailDO.getRepairId());
            //这里是入库关闭,需要扣回去
            warehouseStockService.updateWarehouseStock(toWarehouseStockDO, -orderAllocateDetailDO.getQuantity());

            //记录调拨关闭明细
            OrderItemCreateReqVO reqVO = buildOrderItemCreateReqVo(orderAllocateDO, orderAllocateDetailDO.getRepairId(), orderAllocateDetailDO.getRepairName(), -orderAllocateDetailDO.getQuantity());
            reqVO.setType("关闭");
            addOrderItem(reqVO);
            //删除对应调拨记录
            orderAllocateDetailService.deleteOrderAllocateDetail(orderAllocateDetailDO.getId());
        }

        orderAllocateMapper.deleteById(orderAllocateDO);
    }

    private void validateOrderInboundExists(Long id) {
        if (orderAllocateMapper.selectById(id) == null) {
            throw exception(ErrorCodeConstants.REPAIR_STOCK_EXISTS);
        }
    }
}
