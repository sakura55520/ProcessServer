package com.cczn.pms.module.repair.service.orderallocate;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.repair.controller.admin.orderallocate.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderallocate.OrderAllocateDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 备件调拨 Service 接口
 *
 * @author 管理员
 */
public interface OrderAllocateService {

    /**
     * 创建备件调拨
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrderAllocate(@Valid OrderAllocateCreateReqVO createReqVO);

    /**
     * 更新备件调拨
     *
     * @param updateReqVO 更新信息
     */
    void updateOrderAllocate(@Valid OrderAllocateUpdateReqVO updateReqVO);

    /**
     * 删除备件调拨
     *
     * @param id 编号
     */
    void deleteOrderAllocate(Long id);

    /**
     * 获得备件调拨
     *
     * @param id 编号
     * @return 备件调拨
     */
    OrderAllocateDO getOrderAllocate(Long id);

    /**
     * 获得备件调拨列表
     *
     * @param ids 编号
     * @return 备件调拨列表
     */
    List<OrderAllocateDO> getOrderAllocateList(Collection<Long> ids);

    /**
     * 获得备件调拨分页
     *
     * @param pageReqVO 分页查询
     * @return 备件调拨分页
     */
    PageResult<OrderAllocateDO> getOrderAllocatePage(OrderAllocatePageReqVO pageReqVO);

    /**
     * 获得备件调拨列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 备件调拨列表
     */
    List<OrderAllocateDO> getOrderAllocateList(OrderAllocateExportReqVO exportReqVO);


    void closeOrderAllocate(Long allocateDetailId);
}
