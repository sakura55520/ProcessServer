package com.cczn.pms.module.bpm.convert.bpmdevicerepairmodulerelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo.*;

/**
 * 维修单和设备（腔室）关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceRepairModuleRelationConvert {

    BpmDeviceRepairModuleRelationConvert INSTANCE = Mappers.getMapper(BpmDeviceRepairModuleRelationConvert.class);

    BpmDeviceRepairModuleRelationDO convert(BpmDeviceRepairModuleRelationCreateReqVO bean);

    BpmDeviceRepairModuleRelationDO convert(BpmDeviceRepairModuleRelationUpdateReqVO bean);

    BpmDeviceRepairModuleRelationRespVO convert(BpmDeviceRepairModuleRelationDO bean);

    List<BpmDeviceRepairModuleRelationRespVO> convertList(List<BpmDeviceRepairModuleRelationDO> list);

    PageResult<BpmDeviceRepairModuleRelationRespVO> convertPage(PageResult<BpmDeviceRepairModuleRelationDO> page);

    List<BpmDeviceRepairModuleRelationExcelVO> convertList02(List<BpmDeviceRepairModuleRelationDO> list);

    List<BpmDeviceRepairModuleRelationDO> convertList03(List<BpmDeviceRepairModuleRelationDO> list);
}
