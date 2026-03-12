package com.cczn.pms.module.system.convert.knowledgewarehouse;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo.*;
import com.cczn.pms.module.system.dal.dataobject.knowledgewarehouse.KnowledgeWarehouseDO;

/**
 * 知识库 Convert
 *
 * @author 管理员
 */
@Mapper
public interface KnowledgeWarehouseConvert {

    KnowledgeWarehouseConvert INSTANCE = Mappers.getMapper(KnowledgeWarehouseConvert.class);

    KnowledgeWarehouseDO convert(KnowledgeWarehouseCreateReqVO bean);

    KnowledgeWarehouseDO convert(KnowledgeWarehouseUpdateReqVO bean);

    KnowledgeWarehouseRespVO convert(KnowledgeWarehouseDO bean);

    List<KnowledgeWarehouseRespVO> convertList(List<KnowledgeWarehouseDO> list);

    PageResult<KnowledgeWarehouseRespVO> convertPage(PageResult<KnowledgeWarehouseDO> page);

}
