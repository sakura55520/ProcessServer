package com.cczn.pms.module.system.convert.repair;

import com.cczn.pms.module.system.api.repair.dto.RepairFileInfoDTO;
import com.cczn.pms.module.system.api.repair.dto.RepairRelationReplaceDTO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairFileInfoVo;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairRelationModuleVo;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairRelationReplaceVo;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationModuleDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationReplaceDO;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RepairRelationReplaceConvert {

  RepairRelationReplaceConvert INSTANCE = Mappers.getMapper(RepairRelationReplaceConvert.class);

  RepairRelationReplaceDO convert(RepairRelationReplaceVo repairRelationReplaceVo);

  RepairRelationReplaceVo convert(RepairRelationReplaceDO repairRelationReplaceDO);

  List<RepairRelationReplaceDO> convertList(List<RepairRelationReplaceVo> list);

  List<RepairRelationReplaceVo> convertVoList(List<RepairRelationReplaceDO> list);

  List<RepairRelationReplaceDTO> convertDTOList(List<RepairRelationReplaceDO> list);
}
