package com.cczn.pms.module.repair.service.orderallocatedetail;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderallocatedetail.OrderAllocateDetailDO;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;

/**
 * 备件调拨详情 Service 接口
 *
 * @author 管理员
 */
public interface OrderAllocateDetailService {

    /**
     * 创建备件调拨详情
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrderAllocateDetail(@Valid OrderAllocateDetailCreateReqVO createReqVO);

    /**
     * 更新备件调拨详情
     *
     * @param updateReqVO 更新信息
     */
    void updateOrderAllocateDetail(@Valid OrderAllocateDetailUpdateReqVO updateReqVO);

    /**
     * 删除备件调拨详情
     *
     * @param id 编号
     */
    void deleteOrderAllocateDetail(Long id);

    /**
     * 获得备件调拨详情
     *
     * @param id 编号
     * @return 备件调拨详情
     */
    OrderAllocateDetailDO getOrderAllocateDetail(Long id);

    /**
     * 获得备件调拨详情列表
     *
     * @param ids 编号
     * @return 备件调拨详情列表
     */
    List<OrderAllocateDetailDO> getOrderAllocateDetailList(Collection<Long> ids);

    /**
     * 获得备件调拨详情分页
     *
     * @param pageReqVO 分页查询
     * @return 备件调拨详情分页
     */
    PageResult<OrderAllocateDetailRespVO> getOrderAllocateDetailPage(OrderAllocateDetailPageReqVO pageReqVO);

    /**
     * 获得备件调拨详情列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 备件调拨详情列表
     */
    List<OrderAllocateDetailDO> getOrderAllocateDetailList(OrderAllocateDetailExportReqVO exportReqVO);

    List<OrderAllocateDetailDO> getDetailListByOrderAllocateId(Long allocateId);

    void validateOrderAllocateDetailExists(Long id);
}
