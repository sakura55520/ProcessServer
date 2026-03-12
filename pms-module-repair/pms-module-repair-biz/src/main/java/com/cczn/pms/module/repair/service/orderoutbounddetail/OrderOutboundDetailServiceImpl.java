package com.cczn.pms.module.repair.service.orderoutbounddetail;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.collection.CollectionUtils;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.*;
import com.cczn.pms.module.repair.convert.orderoutbounddetail.OrderOutboundDetailConvert;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbound.OrderOutboundDO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbounddetail.OrderOutboundDetailDO;
import com.cczn.pms.module.repair.dal.mysql.orderoutbound.OrderOutboundMapper;
import com.cczn.pms.module.repair.dal.mysql.orderoutbounddetail.OrderOutboundDetailMapper;
import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.api.warehouse.WarehouseApi;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ORDER_OUTBOUND_NOT_EXISTS;

/**
 * 备件出库明细 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class OrderOutboundDetailServiceImpl implements OrderOutboundDetailService {

    @Resource
    private OrderOutboundDetailMapper orderOutboundDetailMapper;

    @Resource
    private WarehouseApi warehouseApi;

    @Resource
    private OrderOutboundMapper orderOutboundMapper;


    @Override
    public Long createOrderOutboundDetail(OrderOutboundDetailCreateReqVO createReqVO) {
        // 插入
        OrderOutboundDetailDO orderOutboundDetail = OrderOutboundDetailConvert.INSTANCE.convert(createReqVO);
        orderOutboundDetailMapper.insert(orderOutboundDetail);
        // 返回
        return orderOutboundDetail.getId();
    }

    @Override
    public void updateOrderOutboundDetail(OrderOutboundDetailUpdateReqVO updateReqVO) {
        // 校验存在
        validateOrderOutboundDetailExists(updateReqVO.getId());
        // 更新
        OrderOutboundDetailDO updateObj = OrderOutboundDetailConvert.INSTANCE.convert(updateReqVO);
        orderOutboundDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrderOutboundDetail(Long id) {
        // 校验存在
        validateOrderOutboundDetailExists(id);
        // 删除
        orderOutboundDetailMapper.deleteById(id);
    }

    @Override
    public void validateOrderOutboundDetailExists(Long id) {
        if (orderOutboundDetailMapper.selectById(id) == null) {
            throw exception(ORDER_OUTBOUND_NOT_EXISTS);
        }
    }

    @Override
    public OrderOutboundDetailDO getOrderOutboundDetail(Long id) {
        return orderOutboundDetailMapper.selectById(id);
    }

    @Override
    public List<OrderOutboundDetailDO> getOrderOutboundDetailList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return orderOutboundDetailMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<OrderOutboundDetailRespVO> getOrderOutboundDetailPage(OrderOutboundDetailPageReqVO pageReqVO) {
        PageResult<OrderOutboundDetailRespVO> res = new PageResult<>();

        PageResult<OrderOutboundDetailDO> pageResult = orderOutboundDetailMapper.selectPage(pageReqVO);
        if (CollectionUtils.isAnyEmpty(pageResult.getList())) {
            return res;
        }

        List<OrderOutboundDetailRespVO> orderOutboundDetailRespVOS = new ArrayList<>();

        List<OrderOutboundDetailDO> orderOutboundDetailDOS = pageResult.getList();

        for (OrderOutboundDetailDO orderOutboundDetailDO : orderOutboundDetailDOS) {

            //转换数据类型
            OrderOutboundDetailRespVO orderOutboundDetailRespVO = OrderOutboundDetailConvert.INSTANCE.convert(orderOutboundDetailDO);

            //这里查询未优化，理论效率还好.

            //获取出库单;
            OrderOutboundDO orderOutbound = orderOutboundMapper.selectById(orderOutboundDetailDO.getRepairOrderOutboundId());
            orderOutboundDetailRespVO.setOutboundType(orderOutbound.getOutboundType());
            orderOutboundDetailRespVO.setWarehouseId(orderOutbound.getWarehouseId());

            //仓库信息
            WarehouseDTO warehouseDTO = warehouseApi.queryDTOById(orderOutbound.getWarehouseId());
            orderOutboundDetailRespVO.setWarehouse(warehouseDTO.getNodeName());

            orderOutboundDetailRespVOS.add(orderOutboundDetailRespVO);
        }

        res.setTotal(pageResult.getTotal());
        res.setList(orderOutboundDetailRespVOS);
        return res;
    }

    @Override
    public List<OrderOutboundDetailDO> getOrderOutboundDetailList(OrderOutboundDetailExportReqVO exportReqVO) {
        return orderOutboundDetailMapper.selectList(exportReqVO);
    }

    @Override
    public List<OrderOutboundDetailDO> getDetailListByOrderOutboundId(Long outboundId) {
        return orderOutboundDetailMapper.selectListByOrderOutboundId(outboundId);
    }

    @Override
    public List<OutRepairVO> getInfoByOutId(String outIds) {
        // 传入数据为出库单号用换行拼接
        List<String> outRepairNumberList = StrUtil.split(outIds, "\n");
        List<OutRepairVO> outRepairVOS = new ArrayList<>();
        // 如果存在出库单号
        if (CollUtil.isNotEmpty(outRepairNumberList)){
            for (String outId : outRepairNumberList) {
                if(StrUtil.isNotBlank(outId)){
                    // 去除前后空格
                    outId = outId.trim();
                    // 32位是pms的工单
                    if (outId.length() == 32){
                        outRepairVOS.addAll(getOutRepair(outId));
                    }
                }
            }
        }
        Map<String, OutRepairVO> key_outRepair = new HashMap<>();

        // 循环将同仓库同备件数量归一
        for (OutRepairVO outRepairVO : outRepairVOS) {
            String key = outRepairVO.getWarehouseId() + "_" + outRepairVO.getRepairNumber();
            if (key_outRepair.containsKey(key)) {
                OutRepairVO repairVO = key_outRepair.get(key);
                repairVO.setNum(repairVO.getNum() + outRepairVO.getNum());
                key_outRepair.put(key, repairVO);
            } else {
                key_outRepair.put(key, outRepairVO);
            }
        }
        return new ArrayList<>(key_outRepair.values());
    }

    /**
     * 根据出库单号获取pms出库物料记录
     * @param outId
     * @return
     */
    private List<OutRepairVO> getOutRepair(String outId) {
        List<OutRepairVO> outRepairVOS = new ArrayList<>();
        // 根据出库单号查数据
        OrderOutboundDO orderOutboundDO = orderOutboundMapper.selectOne(new LambdaQueryWrapperX<OrderOutboundDO>().eq(OrderOutboundDO::getOutboundNumber, outId));
        if (Objects.nonNull(orderOutboundDO)){
            LambdaQueryWrapperX<OrderOutboundDetailDO> wrapperx = new LambdaQueryWrapperX<OrderOutboundDetailDO>()
                    .eq(OrderOutboundDetailDO::getRepairOrderOutboundId, orderOutboundDO.getId());
            // 根据出库单id查出库物料数据
            List<OrderOutboundDetailDO> detailDOS = orderOutboundDetailMapper.selectList(wrapperx);
            for (OrderOutboundDetailDO detailDO : detailDOS) {
                // 属性赋值
                OutRepairVO outRepairVO = new OutRepairVO();
                outRepairVO.setRepairName(detailDO.getRepairName());
                outRepairVO.setRepairNumber(detailDO.getRepairNumber());
                outRepairVO.setNum(Convert.toDouble(detailDO.getQuantity()));
                outRepairVO.setGraphId(detailDO.getRepairModel());
                outRepairVO.setWarehouseId(orderOutboundDO.getWarehouseId());
                outRepairVOS.add(outRepairVO);
            }
        }
        return outRepairVOS;
    }

    @Override
    public List<String> getOutIdByProcessInstanceId(String processInstanceId) {
        LambdaQueryWrapperX<OrderOutboundDetailDO> wrapperx = new LambdaQueryWrapperX<OrderOutboundDetailDO>()
                .eq(OrderOutboundDetailDO::getTaskOrderNumber, processInstanceId);
        // 根据工单号获取所有出库物料数据记录 过滤重复出库单记录id  获取出库单记录idSet
        Set<Long> list = orderOutboundDetailMapper.selectList(wrapperx).stream().map(OrderOutboundDetailDO::getRepairOrderOutboundId).collect(Collectors.toSet());
        if (!list.isEmpty()){
            return orderOutboundMapper.selectBatchIds(list).stream().map(OrderOutboundDO::getOutboundNumber).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

}
