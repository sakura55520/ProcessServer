package com.cczn.pms.module.system.convert.repair;

import com.cczn.pms.module.system.api.repair.dto.RepairRelationCategoryDTO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairRelationCategoryVo;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationCategoryDO;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RepairRelationCategoryConvert {

  RepairRelationCategoryConvert INSTANCE = Mappers.getMapper(RepairRelationCategoryConvert.class);

  RepairRelationCategoryDO convert(RepairRelationCategoryVo repairRelationCategoryVo);

  RepairRelationCategoryVo convert(RepairRelationCategoryDO repairRelationCategoryDO);

  List<RepairRelationCategoryDO> convertList(List<RepairRelationCategoryVo> list);

  List<RepairRelationCategoryVo> convertVoList(List<RepairRelationCategoryDO> list);

  List<RepairRelationCategoryDTO> convertDTOList(List<RepairRelationCategoryDO> list);


}
