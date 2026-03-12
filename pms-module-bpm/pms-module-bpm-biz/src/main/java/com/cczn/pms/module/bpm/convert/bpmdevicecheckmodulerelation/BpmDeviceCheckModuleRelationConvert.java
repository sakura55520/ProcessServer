package com.cczn.pms.module.bpm.convert.bpmdevicecheckmodulerelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.*;

/**
 * 点检单和设备（腔室）关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceCheckModuleRelationConvert {

    BpmDeviceCheckModuleRelationConvert INSTANCE = Mappers.getMapper(BpmDeviceCheckModuleRelationConvert.class);

    BpmDeviceCheckModuleRelationDO convert(BpmDeviceCheckModuleRelationCreateReqVO bean);

    BpmDeviceCheckModuleRelationDO convert(BpmDeviceCheckModuleRelationUpdateReqVO bean);

    BpmDeviceCheckModuleRelationRespVO convert(BpmDeviceCheckModuleRelationDO bean);

    List<BpmDeviceCheckModuleRelationRespVO> convertList(List<BpmDeviceCheckModuleRelationDO> list);

    PageResult<BpmDeviceCheckModuleRelationRespVO> convertPage(PageResult<BpmDeviceCheckModuleRelationDO> page);

    List<BpmDeviceCheckModuleRelationExcelVO> convertList02(List<BpmDeviceCheckModuleRelationDO> list);

    List<BpmDeviceRepairModuleRelationDO> convertList03(List<BpmDeviceCheckModuleRelationDO> list);

}
