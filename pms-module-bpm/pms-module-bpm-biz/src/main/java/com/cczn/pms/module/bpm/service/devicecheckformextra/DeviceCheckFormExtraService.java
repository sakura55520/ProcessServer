package com.cczn.pms.module.bpm.service.devicecheckformextra;

import com.cczn.pms.module.bpm.dal.dataobject.devicecheckformextra.DeviceCheckFormExtraDO;
import com.cczn.pms.module.bpm.dal.dataobject.devicerepairformextra.DeviceRepairFormExtraDO;

import java.util.List;

/**
 * 维修单扩展关联字段 Service 接口
 *
 * @author 管理员
 */
public interface DeviceCheckFormExtraService {

    void scanRepairForm(Long id);


    Object toValue(DeviceCheckFormExtraDO extraDO);
}
