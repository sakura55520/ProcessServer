package com.cczn.pms.module.repair.service.orderitem;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemRespVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemUpdateReqVO;

import javax.validation.Valid;

/**
 * 出入库明细记录 Service 接口
 *
 * @author 管理员
 */
public interface OrderItemService {

    /**
     * 创建出入库明细记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrderItem(@Valid OrderItemCreateReqVO createReqVO);

    /**
     * 更新出入库明细记录
     *
     * @param updateReqVO 更新信息
     */
    void updateOrderItem(@Valid OrderItemUpdateReqVO updateReqVO);

    /**
     * 删除出入库明细记录
     *
     * @param id 编号
     */
    void deleteOrderItem(Long id);

    /**
     * 获得出入库明细记录分页
     *
     * @param pageReqVO 分页查询
     * @return 出入库明细记录分页
     */
    PageResult<OrderItemRespVO> getOrderItemPage(OrderItemPageReqVO pageReqVO);


}
