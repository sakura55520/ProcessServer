package com.cczn.pms.module.repair.service.orderinbound;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.*;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.OrderInboundDetailCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockCreateReqVO;
import com.cczn.pms.module.repair.convert.orderinbound.OrderInboundConvert;
import com.cczn.pms.module.repair.dal.dataobject.orderinbound.OrderInboundDO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import com.cczn.pms.module.repair.dal.mysql.orderinbound.OrderInboundMapper;
import com.cczn.pms.module.repair.service.orderinbounddetail.OrderInboundDetailService;
import com.cczn.pms.module.repair.service.orderitem.OrderItemService;
import com.cczn.pms.module.repair.service.warehousestock.WarehouseStockService;
import com.cczn.pms.module.repair.util.uuid.UniqueIdGeneratorUtils;
import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.api.warehouse.WarehouseApi;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairExcelRespVO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairFailVO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairVo;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import com.cczn.pms.module.system.enums.ErrorCodeConstants;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 备件入库记录 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class OrderInboundServiceImpl implements OrderInboundService {

    @Resource
    private OrderInboundMapper orderInboundMapper;

    @Autowired
    private OrderInboundDetailService orderInboundDetailService;

    @Autowired
    private WarehouseStockService warehouseStockService;

    @Autowired
    private WarehouseApi warehouseApi;

    @Autowired
    private OrderItemService orderItemService;

    @Resource
    private RepairMapper repairMapper;

    @Override
    @Transactional
    public Long createOrderInbound(OrderInboundCreateReqVO createReqVO) {

        // 插入
        OrderInboundDO orderInbound = OrderInboundConvert.INSTANCE.convert(createReqVO);
        if (orderInbound.getInboundNumber() == null){
            //生成入库单号
            orderInbound.setInboundNumber(UniqueIdGeneratorUtils.generate32BitUniqueId());
        }
        orderInboundMapper.insert(orderInbound);

        for (OrderInboundDetailCreateReqVO orderInboundDetailCreateReqVO : createReqVO.getOrderInboundDetailList()) {

            //创建配件库
            orderInboundDetailCreateReqVO.setRepairOrderInboundId(orderInbound.getId());
            orderInboundDetailService.createOrderInboundDetail(orderInboundDetailCreateReqVO);

            //更新库存； 不存在库存新建；否则进行更新
            WarehouseStockDO warehouseStockDO = warehouseStockService.getByWarehouseIdAndRepairId(createReqVO.getWarehouseId(), orderInboundDetailCreateReqVO.getRepairId());

            if (warehouseStockDO == null) {
                WarehouseStockCreateReqVO warehouseStockCreateReqVO = new WarehouseStockCreateReqVO();
                warehouseStockCreateReqVO.setStock(orderInboundDetailCreateReqVO.getQuantity());
                warehouseStockCreateReqVO.setWarehouseId(createReqVO.getWarehouseId());
                warehouseStockCreateReqVO.setRepairId(orderInboundDetailCreateReqVO.getRepairId());
                warehouseStockCreateReqVO.setRepairName(orderInboundDetailCreateReqVO.getRepairName());
                warehouseStockCreateReqVO.setRepairNumber(orderInboundDetailCreateReqVO.getRepairNumber());
                warehouseStockService.createWarehouseStock(warehouseStockCreateReqVO);
            } else {
                warehouseStockService.updateWarehouseStock(warehouseStockDO.getId(), warehouseStockDO.getWarehouseId(), orderInboundDetailCreateReqVO.getRepairId(), orderInboundDetailCreateReqVO.getQuantity());
            }

            //入库单明细
            addOrderItem(buildOrderItemCreateReqVo(orderInbound, orderInboundDetailCreateReqVO.getRepairId(), orderInboundDetailCreateReqVO.getRepairName(), orderInboundDetailCreateReqVO.getQuantity()));
        }

        // 返回
        return orderInbound.getId();
    }

    private OrderItemCreateReqVO buildOrderItemCreateReqVo(OrderInboundDO orderInbound, Long repairId, String repairName, int quantity) {
        WarehouseDTO warehouseDTO = warehouseApi.queryDTOById(orderInbound.getWarehouseId());
        OrderItemCreateReqVO orderItemCreateReqVO = new OrderItemCreateReqVO();
        orderItemCreateReqVO.setDate(LocalDateTime.now());
        orderItemCreateReqVO.setRepairId(repairId);
        orderItemCreateReqVO.setRepairName(repairName);
        orderItemCreateReqVO.setType(orderInbound.getInboundType());
        orderItemCreateReqVO.setRepairOrderType(orderInbound.getRepairOrderType());
        orderItemCreateReqVO.setWarehouseId(orderInbound.getWarehouseId());
        orderItemCreateReqVO.setWarehouse(warehouseDTO.getNodeName());
        orderItemCreateReqVO.setNumber(orderInbound.getInboundNumber());
        orderItemCreateReqVO.setQuantity(quantity);
        return orderItemCreateReqVO;
    }

    //记录一条备件增加明细
    private void addOrderItem(OrderItemCreateReqVO orderItemCreateReqVO) {
        orderItemService.createOrderItem(orderItemCreateReqVO);
    }

    @Override
    @Transactional
    public void closeOrderInbound(Long inboundDetailId) {
        // 校验存在
        orderInboundDetailService.validateOrderInboundDetailExists(inboundDetailId);

        OrderInboundDetailDO orderInboundDetail = orderInboundDetailService.getOrderInboundDetail(inboundDetailId);

        OrderInboundDO orderInboundDO = orderInboundMapper.selectById(orderInboundDetail.getRepairOrderInboundId());

        // 减库存
        List<OrderInboundDetailDO> orderInboundDetailDOS = orderInboundDetailService.getDetailListByOrderInboundId(orderInboundDO.getId());

        for (OrderInboundDetailDO orderInboundDetailDO : orderInboundDetailDOS) {
            //更新库存
            WarehouseStockDO warehouseStockDO = warehouseStockService.getByWarehouseIdAndRepairId(orderInboundDO.getWarehouseId(), orderInboundDetailDO.getRepairId());
            //这里是关闭库存,需要扣回去
            warehouseStockService.updateWarehouseStock(warehouseStockDO.getId(), warehouseStockDO.getWarehouseId(), orderInboundDetailDO.getRepairId(), -orderInboundDetailDO.getQuantity());

            //记录明细
            OrderItemCreateReqVO reqVO = buildOrderItemCreateReqVo(orderInboundDO, orderInboundDetailDO.getRepairId(), orderInboundDetailDO.getRepairName(), -orderInboundDetailDO.getQuantity());
            reqVO.setType("关闭");
            addOrderItem(reqVO);

            //删除
            orderInboundDetailService.deleteOrderInboundDetail(orderInboundDetailDO.getId());
        }

        orderInboundMapper.deleteById(orderInboundDO);

    }

    private void validateOrderInboundExists(Long id) {
        if (orderInboundMapper.selectById(id) == null) {
            throw exception(ErrorCodeConstants.REPAIR_STOCK_EXISTS);
        }
    }

    @Override
    public OrderInboundDO getOrderInbound(Long id) {
        return orderInboundMapper.selectById(id);
    }

    @Override
    public List<OrderInboundDO> getOrderInboundList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return orderInboundMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<OrderInboundDO> getOrderInboundPage(OrderInboundPageReqVO pageReqVO) {
        return orderInboundMapper.selectPage(pageReqVO);
    }

    @Override
    public List<OrderInboundDO> getOrderInboundList(OrderInboundExportReqVO exportReqVO) {
        return orderInboundMapper.selectList(exportReqVO);
    }

    /**
     * 批量备件入库
     * @param inboundList
     * @return
     */
    @Override
    public OrderInboundExcelRespVO batchInbound(List<OrderInboundExcelVO> inboundList) {
        // 入库时间
        LocalDateTime now = LocalDateTime.now();
        // 入库单号
        String inboundNumber = UniqueIdGeneratorUtils.generate32BitUniqueId();

        AtomicReference<Integer> insert = new AtomicReference<>(0);
        List<OrderInboundFailVO> failList = new ArrayList<>();
        if (CollUtil.isEmpty(inboundList)) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.INBOUND_IMPORT_LIST_IS_EMPTY);
        }
        // <仓库名，仓库id>
        Map<String, Long> warehouseName_id = warehouseApi.selectList()
                .stream().collect(Collectors.toMap(WarehouseDTO::getNodeName, WarehouseDTO::getId, (o1, o2) -> o2));
        // <备件编号，备件id>
        Map<String, RepairDO> repairNumber_o = repairMapper.selectList()
                .stream().collect(Collectors.toMap(RepairDO::getRepairNumber, o->o, (o1, o2) -> o2));
        inboundList.forEach(inbound -> {
            // 校验，判断是否有不符合的原因
            String failReason = validateData(inbound,warehouseName_id,repairNumber_o);
            // 如果失败 添加到集合 继续下一条
            if (StrUtil.isNotBlank(failReason)){
                OrderInboundFailVO inboundFailVO = new OrderInboundFailVO();
                BeanUtils.copyProperties(inbound,inboundFailVO);
                inboundFailVO.setFailReason(failReason);
                failList.add(inboundFailVO);
                return;
            }
            // 仓库id
            Long warehouseId = warehouseName_id.get(inbound.getWarehouseName());
            // 备件
            RepairDO repairDO = repairNumber_o.get(inbound.getRepairNumber());

            // 构建入库请求参数
            OrderInboundCreateReqVO createReqVO = new OrderInboundCreateReqVO();
            createReqVO.setInboundNumber(inboundNumber);
            createReqVO.setInboundType(inbound.getInboundType());
            createReqVO.setInBoundDate(now);
            createReqVO.setRepairOrderType("入库");
            createReqVO.setWarehouseId(warehouseId);
            OrderInboundDetailCreateReqVO vo = new OrderInboundDetailCreateReqVO();
            vo.setQuantity(inbound.getQuantity());
            vo.setRepairId(repairDO.getId());
            vo.setRepairName(repairDO.getRepairName());
            vo.setRepairNumber(repairDO.getRepairNumber());
            vo.setRepairModel(repairDO.getRepairModel());
            createReqVO.setOrderInboundDetailList(Collections.singletonList(vo));

            try {
                createOrderInbound(createReqVO);
                // 插入数量++
                insert.getAndSet(insert.get() + 1);
            }catch (Exception ignored){
            }
        });
        return new OrderInboundExcelRespVO(insert.get(),failList);
    }

    /**
     * 校验数据
     * @param inbound
     * @param warehouseName_id
     * @param repairNumber_o
     * @return
     */
    private String validateData(OrderInboundExcelVO inbound,Map<String, Long> warehouseName_id, Map<String, RepairDO> repairNumber_o) {
        // 校验入库类型
        if (StrUtil.isBlank(inbound.getInboundType())) {
            return "入库类型为空";
        }

        // 校验入库类型
        if (StrUtil.isBlank(inbound.getWarehouseName())) {
            return "入库仓库为空";
        }else {
            Long warehouseId = warehouseName_id.get(inbound.getWarehouseName());
            if (Objects.isNull(warehouseId)){
                return "不存在该仓库";
            }
        }

        // 校验物料编码
        if (StrUtil.isBlank(inbound.getRepairNumber())) {
            return "物料编码为空";
        }else {
            RepairDO repairDO = repairNumber_o.get(inbound.getRepairNumber());
            if (Objects.isNull(repairDO)){
                return "不存在该物料";
            }
        }

        // 校验入库数量
        if (Objects.isNull(inbound.getQuantity())) {
            return "入库数量为空";
        }
        return null;
    }
}
