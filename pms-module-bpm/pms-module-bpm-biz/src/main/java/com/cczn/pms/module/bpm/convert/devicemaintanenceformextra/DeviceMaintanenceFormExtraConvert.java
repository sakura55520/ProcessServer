package com.cczn.pms.module.bpm.convert.devicemaintanenceformextra;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.dal.dataobject.devicemaintanenceformextra.DeviceMaintanenceFormExtraDO;

/**
 * 保养明细导出 Convert
 *
 * @author 管理员
 */
@Mapper
public interface DeviceMaintanenceFormExtraConvert {

    DeviceMaintanenceFormExtraConvert INSTANCE = Mappers.getMapper(DeviceMaintanenceFormExtraConvert.class);

}
