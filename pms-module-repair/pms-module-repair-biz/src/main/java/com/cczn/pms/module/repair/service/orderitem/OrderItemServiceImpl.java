package com.cczn.pms.module.repair.service.orderitem;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.collection.CollectionUtils;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemRespVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemUpdateReqVO;
import com.cczn.pms.module.repair.convert.orderitem.OrderItemConvert;
import com.cczn.pms.module.repair.dal.dataobject.orderitem.OrderItemDO;
import com.cczn.pms.module.repair.dal.mysql.orderitem.OrderItemMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ORDER_ITEM_NOT_EXISTS;


/**
 * 出入库明细记录 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class OrderItemServiceImpl implements OrderItemService {

    @Resource
    private OrderItemMapper orderItemMapper;

    @Override
    public Long createOrderItem(OrderItemCreateReqVO createReqVO) {
        // 插入
        OrderItemDO orderItem = OrderItemConvert.INSTANCE.convert(createReqVO);
        orderItemMapper.insert(orderItem);
        // 返回
        return orderItem.getId();
    }

    @Override
    public void updateOrderItem(OrderItemUpdateReqVO updateReqVO) {
        // 校验存在
        validateOrderItemExists(updateReqVO.getId());
        // 更新
        OrderItemDO updateObj = OrderItemConvert.INSTANCE.convert(updateReqVO);
        orderItemMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrderItem(Long id) {
        // 校验存在
        validateOrderItemExists(id);
        // 删除
        orderItemMapper.deleteById(id);
    }

    private void validateOrderItemExists(Long id) {
        if (orderItemMapper.selectById(id) == null) {
            throw exception(ORDER_ITEM_NOT_EXISTS);
        }
    }
//
//    @Override
//    public OrderItemDO getOrderItem(Long id) {
//        return orderItemMapper.selectById(id);
//    }
//
//    @Override
//    public List<OrderItemDO> getOrderItemList(Collection<Long> ids) {
//        if (CollUtil.isEmpty(ids)) {
//            return ListUtil.empty();
//        }
//        return orderItemMapper.selectBatchIds(ids);
//    }

    @Override
    public PageResult<OrderItemRespVO> getOrderItemPage(OrderItemPageReqVO pageReqVO) {

        PageResult<OrderItemRespVO> orderItemRespVOPageResult = new PageResult<>();

        PageResult<OrderItemDO> orderItemDOPageResult = orderItemMapper.selectPage(pageReqVO);
        if (CollectionUtils.isAnyEmpty(orderItemDOPageResult.getList())) {
            return orderItemRespVOPageResult;
        }

        return OrderItemConvert.INSTANCE.convertPage(orderItemDOPageResult);

    }


}
