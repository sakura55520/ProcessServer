package com.cczn.pms.module.repair.service.warehousestock;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseChildrenTreesVO;

import javax.validation.Valid;
import java.util.List;

/**
 * 配件所在仓库的库存量 Service 接口
 *
 * @author 管理员
 */
public interface WarehouseStockService {

    /**
     * 创建配件所在仓库的库存量
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWarehouseStock(@Valid WarehouseStockCreateReqVO createReqVO);

    /**
     * 更新配件所在仓库的库存量
     *
     * @param updateReqVO 更新信息
     */
    void updateWarehouseStock(@Valid WarehouseStockUpdateReqVO updateReqVO);

    /**
     * 删除配件所在仓库的库存量
     *
     * @param id 编号
     */
    void deleteWarehouseStock(Long id);

    /**
     * 获得配件所在仓库的库存量分页
     *
     * @param pageReqVO 分页查询
     * @return 配件所在仓库的库存量分页
     */
    PageResult<WarehouseStockRespVO> getWarehouseStockPage(WarehouseStockPageReqVO pageReqVO);


    /**
     * 更新配件所在仓库的库存量
     *
     * @param warehouseId 仓库ID, repairId 配件ID, inboundQuantity 库存数量
     */
    void updateWarehouseStock(Long id, Long warehouseId, Long repairId, int inboundQuantity);

    WarehouseStockDO getByWarehouseIdAndRepairId(Long warehouseId, Long repairId);

    /**
     * 更新配件所在仓库的库存量
     *
     * @param warehouseStockDO 库存数据
     * @param allocateQuantity 调拨数量
     */
    void updateWarehouseStock(WarehouseStockDO warehouseStockDO, int allocateQuantity);

    /**
     * 查询实时库存
     * @param
     * @return
     */
    List<WarehouseRepairVO.Item> getTotal(List<WarehouseRepairVO.Item> itemList);

    /**
     * 查仓库树及下面备件
     * @return
     */
    List<WarehouseChildrenTreesVO> queryWarehouseTree();

    /**
     * 查备件更换记录
     * @return
     */
    PageResult<RepairReplaceRespVO> getReplace(RepairReplaceReqVO vo);


    /**
     * 获取全量备件库存
     * @param pageVO
     * @return
     */
    List<WarehouseStockRespVO> getWarehouseStockAll(WarehouseStockPageReqVO pageVO);
}
