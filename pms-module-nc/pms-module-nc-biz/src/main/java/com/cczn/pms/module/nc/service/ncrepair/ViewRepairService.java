package com.cczn.pms.module.nc.service.ncrepair;

import com.cczn.pms.module.nc.dal.dataobject.nc.ViewRepairDO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OutRepairVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseRepairVO;

import java.util.List;
import java.util.Set;

/**
 *
 * @author hukai
 */
public interface ViewRepairService {

    /**
     * 根据备件编码集合获取所有批次数据
     * @param repairNumberList
     * @return
     */
    List<ViewRepairDO> getRepair(Set<String> warehouseKeys, List<String> repairNumberList,Set<String> prodLineKeys);

    /**
     * 根据出库单号查出库物料数据
     * @param outIds 出库单号 换行分割
     * @return
     */
    List<OutRepairVO> getInfoByOutId(String outIds);

    /**
     * 查询实时库存
     * @param
     * @return
     */
    List<WarehouseRepairVO.Item> getTotal(List<WarehouseRepairVO.Item> itemList);
}
