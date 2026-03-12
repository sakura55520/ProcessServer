package com.cczn.pms.module.bpm.service.devicerepairformextra;

import com.cczn.pms.module.bpm.dal.dataobject.devicerepairformextra.DeviceRepairFormExtraDO;

import java.util.List;

/**
 * 维修单扩展关联字段 Service 接口
 *
 * @author 管理员
 */
public interface DeviceRepairFormExtraService {

    void scanRepairForm(Long id);


    /**
     * 获得维修单扩展关联字段列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 维修单扩展关联字段列表
     */
    List<DeviceRepairFormExtraDO> getDeviceRepairFormExtraList(Long repairId,
                                                               String mapKey);

    Object toValue(DeviceRepairFormExtraDO extraDO);
}
