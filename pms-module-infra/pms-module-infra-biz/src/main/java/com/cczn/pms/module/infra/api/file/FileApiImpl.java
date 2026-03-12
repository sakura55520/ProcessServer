package com.cczn.pms.module.infra.api.file;

import com.cczn.pms.module.infra.api.file.dto.FileDTO;
import com.cczn.pms.module.infra.convert.file.FileConvert;
import com.cczn.pms.module.infra.dal.dataobject.file.FileDO;
import com.cczn.pms.module.infra.service.file.FileService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

/**
 * 文件 API 实现类
 *
 * PMS
 */
@Service
@Validated
public class FileApiImpl implements FileApi {

    @Resource
    private FileService fileService;

    @Override
    public FileDTO findById(Long id) {
        FileDO fileDO = fileService.findById(id);
        return FileConvert.INSTANCE.convertDTO(fileDO);
    }

    @Override
    public String createFile(String name, String path, byte[] content) {
        return fileService.createFile(name, path, content);
    }

}
