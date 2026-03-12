package com.cczn.pms.module.bpm.convert.bpmdevicemaintanencemodulerelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo.*;

/**
 * 保养单和设备（腔室）关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceMaintanenceModuleRelationConvert {

    BpmDeviceMaintanenceModuleRelationConvert INSTANCE = Mappers.getMapper(BpmDeviceMaintanenceModuleRelationConvert.class);

    BpmDeviceMaintanenceModuleRelationDO convert(BpmDeviceMaintanenceModuleRelationCreateReqVO bean);

    BpmDeviceMaintanenceModuleRelationDO convert(BpmDeviceMaintanenceModuleRelationUpdateReqVO bean);

    BpmDeviceMaintanenceModuleRelationRespVO convert(BpmDeviceMaintanenceModuleRelationDO bean);

    List<BpmDeviceMaintanenceModuleRelationRespVO> convertList(List<BpmDeviceMaintanenceModuleRelationDO> list);

    PageResult<BpmDeviceMaintanenceModuleRelationRespVO> convertPage(PageResult<BpmDeviceMaintanenceModuleRelationDO> page);

    List<BpmDeviceMaintanenceModuleRelationExcelVO> convertList02(List<BpmDeviceMaintanenceModuleRelationDO> list);

    List<BpmDeviceRepairModuleRelationDO> convertList03(List<BpmDeviceMaintanenceModuleRelationDO> list);

}
