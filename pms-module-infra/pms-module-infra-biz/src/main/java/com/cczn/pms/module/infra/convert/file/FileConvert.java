package com.cczn.pms.module.infra.convert.file;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.infra.api.file.dto.FileDTO;
import com.cczn.pms.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.cczn.pms.module.infra.dal.dataobject.file.FileDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FileConvert {

    FileConvert INSTANCE = Mappers.getMapper(FileConvert.class);

    FileRespVO convert(FileDO bean);

    FileDTO convertDTO(FileDO bean);

    PageResult<FileRespVO> convertPage(PageResult<FileDO> page);

}
