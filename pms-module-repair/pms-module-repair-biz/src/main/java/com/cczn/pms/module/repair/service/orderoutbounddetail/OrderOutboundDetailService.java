package com.cczn.pms.module.repair.service.orderoutbounddetail;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbounddetail.OrderOutboundDetailDO;

import java.util.Collection;
import java.util.List;
import javax.validation.Valid;

/**
 * 备件出库明细 Service 接口
 *
 * @author 管理员
 */
public interface OrderOutboundDetailService {

    /**
     * 创建备件出库明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrderOutboundDetail(@Valid OrderOutboundDetailCreateReqVO createReqVO);

    /**
     * 更新备件出库明细
     *
     * @param updateReqVO 更新信息
     */
    void updateOrderOutboundDetail(@Valid OrderOutboundDetailUpdateReqVO updateReqVO);

    /**
     * 删除备件出库明细
     *
     * @param id 编号
     */
    void deleteOrderOutboundDetail(Long id);

    /**
     * 获得备件出库明细
     *
     * @param id 编号
     * @return 备件出库明细
     */
    OrderOutboundDetailDO getOrderOutboundDetail(Long id);

    /**
     * 获得备件出库明细列表
     *
     * @param ids 编号
     * @return 备件出库明细列表
     */
    List<OrderOutboundDetailDO> getOrderOutboundDetailList(Collection<Long> ids);

    /**
     * 获得备件出库明细分页
     *
     * @param pageReqVO 分页查询
     * @return 备件出库明细分页
     */
    PageResult<OrderOutboundDetailRespVO> getOrderOutboundDetailPage(OrderOutboundDetailPageReqVO pageReqVO);

    /**
     * 获得备件出库明细列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 备件出库明细列表
     */
    List<OrderOutboundDetailDO> getOrderOutboundDetailList(OrderOutboundDetailExportReqVO exportReqVO);

    List<OrderOutboundDetailDO> getDetailListByOrderOutboundId(Long outboundId);

    void validateOrderOutboundDetailExists(Long id);

    /**
     * 根据出库单号查出库物料数据
     * @param outIds 出库单号 换行分割
     * @return
     */
    List<OutRepairVO> getInfoByOutId(String outIds);

    /**
     * 根据工单号查出库单号id
     * @param processInstanceId
     * @return
     */
    List<String> getOutIdByProcessInstanceId(String processInstanceId);
}
