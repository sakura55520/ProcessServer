package com.cczn.pms.module.repair.service.orderinbound;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderinbound.OrderInboundDO;

import java.util.Collection;
import java.util.List;
import javax.validation.Valid;

/**
 * 备件入库记录 Service 接口
 *
 * @author 管理员
 */
public interface OrderInboundService {

    /**
     * 创建备件入库记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrderInbound(@Valid OrderInboundCreateReqVO createReqVO);

    /**
     * 关闭入库单
     *
     * @param inboundDetailId
     */
    void closeOrderInbound(Long inboundDetailId);


    /**
     * 获得备件入库记录
     *
     * @param id 编号
     * @return 备件入库记录
     */
    OrderInboundDO getOrderInbound(Long id);

    /**
     * 获得备件入库记录列表
     *
     * @param ids 编号
     * @return 备件入库记录列表
     */
    List<OrderInboundDO> getOrderInboundList(Collection<Long> ids);

    /**
     * 获得备件入库记录分页
     *
     * @param pageReqVO 分页查询
     * @return 备件入库记录分页
     */
    PageResult<OrderInboundDO> getOrderInboundPage(OrderInboundPageReqVO pageReqVO);

    /**
     * 获得备件入库记录列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 备件入库记录列表
     */
    List<OrderInboundDO> getOrderInboundList(OrderInboundExportReqVO exportReqVO);


    /**
     * 备件批量入库
     * @param inboundList
     * @return
     */
    OrderInboundExcelRespVO batchInbound(List<OrderInboundExcelVO> inboundList);
}
