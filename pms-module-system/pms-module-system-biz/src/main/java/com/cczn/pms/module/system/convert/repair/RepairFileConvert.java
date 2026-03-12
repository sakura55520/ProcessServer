package com.cczn.pms.module.system.convert.repair;

import com.cczn.pms.module.infra.api.file.dto.FileDTO;
import com.cczn.pms.module.system.api.repair.dto.RepairFileInfoDTO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairFileInfoVo;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RepairFileConvert {

  RepairFileConvert INSTANCE = Mappers.getMapper(RepairFileConvert.class);

  List<RepairFileInfoDTO> convertDTOList(List<RepairFileInfoVo> list);

  RepairFileInfoVo covert(FileDTO bean);

}
