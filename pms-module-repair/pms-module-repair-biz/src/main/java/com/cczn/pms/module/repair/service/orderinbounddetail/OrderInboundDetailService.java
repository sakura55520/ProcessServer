package com.cczn.pms.module.repair.service.orderinbounddetail;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;

import java.util.Collection;
import java.util.List;
import javax.validation.Valid;

/**
 * 入库配件明细 Service 接口
 *
 * @author 管理员
 */
public interface OrderInboundDetailService {

    /**
     * 创建入库配件明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrderInboundDetail(@Valid OrderInboundDetailCreateReqVO createReqVO);

    /**
     * 更新入库配件明细
     *
     * @param updateReqVO 更新信息
     */
    void updateOrderInboundDetail(@Valid OrderInboundDetailUpdateReqVO updateReqVO);

    /**
     * 删除入库配件明细
     *
     * @param id 编号
     */
    void deleteOrderInboundDetail(Long id);

    /**
     * 获得入库配件明细
     *
     * @param id 编号
     * @return 入库配件明细
     */
    OrderInboundDetailDO getOrderInboundDetail(Long id);

    /**
     * 获得入库配件明细列表
     *
     * @param ids 编号
     * @return 入库配件明细列表
     */
    List<OrderInboundDetailDO> getOrderInboundDetailList(Collection<Long> ids);

    /**
     * 获得入库配件明细分页
     *
     * @param pageReqVO 分页查询
     * @return 入库配件明细分页
     */
    PageResult<OrderInboundDetailRespVO> getOrderInboundDetailPage(OrderInboundDetailPageReqVO pageReqVO);

    /**
     * 获得入库配件明细列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 入库配件明细列表
     */
    List<OrderInboundDetailDO> getOrderInboundDetailList(OrderInboundDetailExportReqVO exportReqVO);


    /**
     * 通过入库单,获得入库配件明细列表;
     *
     * @param orderInboundId 编号
     * @return 入库配件明细列表
     */
    List<OrderInboundDetailDO> getDetailListByOrderInboundId(Long orderInboundId);

    void validateOrderInboundDetailExists(Long id);
}
