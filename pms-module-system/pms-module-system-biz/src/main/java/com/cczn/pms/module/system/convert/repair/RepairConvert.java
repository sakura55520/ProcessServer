package com.cczn.pms.module.system.convert.repair;

import com.cczn.pms.module.system.api.repair.dto.RepairInfoDTO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairExcelVO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairInfoVo;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairPageRespVo;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairVo;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RepairConvert {

  RepairConvert INSTANCE = Mappers.getMapper(RepairConvert.class);

  RepairDO convert(RepairVo repairVo);

  RepairVo convertVo(RepairDO repairVo);

  RepairInfoVo convertInfoVo(RepairDO repairVo);

  RepairPageRespVo convertPageVO(RepairDO bean);

  RepairInfoDTO convertDTO(RepairDO bean);

  RepairExcelVO convert(RepairDO bean);

//  List<RepairPageRespVo> convertPageRespVOList(List<RepairDO> list);
//
//  List<RepairDO> convertDOList(List<RepairVo> list);

}
