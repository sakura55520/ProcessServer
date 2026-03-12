package com.cczn.pms.module.system.convert.repair;

import com.cczn.pms.module.system.api.repair.dto.RepairRelationModuleDTO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairRelationModuleVo;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationCategoryDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationModuleDO;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RepairRelationModuleConvert {

  RepairRelationModuleConvert INSTANCE = Mappers.getMapper(RepairRelationModuleConvert.class);

  RepairRelationModuleDO convert(RepairRelationModuleVo repairRelationModuleVo);

  RepairRelationModuleVo convert(RepairRelationModuleDO repairRelationModuleDO);

  List<RepairRelationModuleDO> convertList(List<RepairRelationModuleVo> list);

  List<RepairRelationModuleVo> convertVoList(List<RepairRelationModuleDO> list);

  List<RepairRelationModuleDTO> convertDTOList(List<RepairRelationModuleDO> list);

}
