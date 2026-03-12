package com.cczn.pms.module.repair.service.orderoutbound;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundExportReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbound.OrderOutboundDO;

import java.util.Collection;
import java.util.List;
import javax.validation.Valid;

/**
 * 备件入库记录 Service 接口
 *
 * @author 管理员
 */
public interface OrderOutboundService {

    /**
     * 创建备件入库记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createOrderOutbound(@Valid OrderOutboundCreateReqVO createReqVO);

    /**
     * 更新备件入库记录
     *
     * @param updateReqVO 更新信息
     */
    void updateOrderOutbound(@Valid OrderOutboundUpdateReqVO updateReqVO);

    /**
     * 删除备件入库记录
     *
     * @param id 编号
     */
    void deleteOrderOutbound(Long id);

    /**
     * 关闭
     *
     * @param outBoundDetailId
     */
    void closeOrderOutbound(Long outBoundDetailId);

    /**
     * 获得备件入库记录
     *
     * @param id 编号
     * @return 备件入库记录
     */
    OrderOutboundDO getOrderOutbound(Long id);

    /**
     * 获得备件入库记录列表
     *
     * @param ids 编号
     * @return 备件入库记录列表
     */
    List<OrderOutboundDO> getOrderOutboundList(Collection<Long> ids);

    /**
     * 获得备件入库记录分页
     *
     * @param pageReqVO 分页查询
     * @return 备件入库记录分页
     */
    PageResult<OrderOutboundDO> getOrderOutboundPage(OrderOutboundPageReqVO pageReqVO);

    /**
     * 获得备件入库记录列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 备件入库记录列表
     */
    List<OrderOutboundDO> getOrderOutboundList(OrderOutboundExportReqVO exportReqVO);

}
