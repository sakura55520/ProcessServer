package com.cczn.pms.module.repair.service.inventoryalrt;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.inventoryalrt.InventoryAlrtDO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

/**
 * 备件库存预警 Service 接口
 *
 * @author 管理员
 */
public interface InventoryAlrtService {

    /**
     * 创建备件库存预警
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInventoryAlrt(@Valid InventoryAlrtCreateReqVO createReqVO);

    /**
     * 更新备件库存预警
     *
     * @param updateReqVO 更新信息
     */
    void updateInventoryAlrt(@Valid InventoryAlrtUpdateReqVO updateReqVO);

    /**
     * 删除备件库存预警
     *
     * @param id 编号
     */
    void deleteInventoryAlrt(Long id);

    /**
     * 获得备件库存预警
     *
     * @param id 编号
     * @return 备件库存预警
     */
    InventoryAlrtDO getInventoryAlrt(Long id);

    /**
     * 获得备件库存预警列表
     *
     * @param ids 编号
     * @return 备件库存预警列表
     */
    List<InventoryAlrtDO> getInventoryAlrtList(Collection<Long> ids);

    /**
     * 获得备件库存预警分页
     *
     * @param pageReqVO 分页查询
     * @return 备件库存预警分页
     */
    PageResult<InventoryAlrtRespVO> getInventoryAlrtPage(InventoryAlrtPageReqVO pageReqVO);

    /**
     * 获得备件库存预警列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 备件库存预警列表
     */
    List<InventoryAlrtDO> getInventoryAlrtList(InventoryAlrtExportReqVO exportReqVO);

}
