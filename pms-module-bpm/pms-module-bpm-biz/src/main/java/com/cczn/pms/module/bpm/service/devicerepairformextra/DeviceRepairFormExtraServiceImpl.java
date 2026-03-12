package com.cczn.pms.module.bpm.service.devicerepairformextra;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.cczn.pms.module.bpm.dal.dataobject.devicerepairformextra.DeviceRepairFormExtraDO;
import com.cczn.pms.module.bpm.dal.mysql.devicerepairformextra.DeviceRepairFormExtraMapper;
import com.cczn.pms.module.bpm.enums.DataTypeEnum;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import javax.annotation.Resource;

/**
 * 维修单扩展关联字段 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class DeviceRepairFormExtraServiceImpl implements DeviceRepairFormExtraService {

    @Resource
    private DeviceRepairFormExtraMapper deviceRepairFormExtraMapper;

    @Override
    public void scanRepairForm(Long id) {

    }

    @Override
    public List<DeviceRepairFormExtraDO> getDeviceRepairFormExtraList(Long bpmRepairId,
                                                                      String mapKey) {
        return deviceRepairFormExtraMapper.selectList(bpmRepairId, mapKey);
    }

    @Override
    public Object toValue(DeviceRepairFormExtraDO extraDO) {
        if (DataTypeEnum.String.getType().equals(extraDO.getValType())) {
            return extraDO.getCharVal();
        } else if (DataTypeEnum.Long.getType().equals(extraDO.getValType())) {
            return extraDO.getIntVal();
        } else if (DataTypeEnum.Double.getType().equals(extraDO.getValType())) {
            return extraDO.getFloatVal();
        } else if (DataTypeEnum.Json.getType().equals(extraDO.getValType())) {
            return JSONUtil.parse(extraDO.getJsonVal());
        } else if (DataTypeEnum.Date.getType().equals(extraDO.getValType())) {
            return extraDO.getDateVal();
        } else {
            return null;
        }
    }

}
