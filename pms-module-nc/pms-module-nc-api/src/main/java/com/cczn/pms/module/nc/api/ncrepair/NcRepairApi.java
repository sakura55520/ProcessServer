package com.cczn.pms.module.nc.api.ncrepair;

import com.cczn.pms.module.nc.vo.IcSapplyVO;

import java.util.List;

public interface NcRepairApi {
    /**
     * 根据出库单号查出库物料数据
     * @param outId
     * @return
     */
    List<IcSapplyVO> getOutRepair(String outId);

    /**
     * 根据备件编码查询备件库存
     * @param repairNumber
     * @return
     */
    Double getRepairTotal(String repairNumber);
}
