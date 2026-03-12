package com.cczn.pms.module.system.convert.knowledge;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.controller.admin.knowledge.vo.*;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeDO;

/**
 * 知识内容 Convert
 *
 * @author 管理员
 */
@Mapper
public interface KnowledgeConvert {

    KnowledgeConvert INSTANCE = Mappers.getMapper(KnowledgeConvert.class);

    KnowledgeDO convert(KnowledgeCreateReqVO bean);

    KnowledgeDO convert(KnowledgeUpdateReqVO bean);

    KnowledgeRespVO convert(KnowledgeDO bean);

    List<KnowledgeRespVO> convertList(List<KnowledgeDO> list);

    PageResult<KnowledgeRespVO> convertPage(PageResult<KnowledgeDO> page);

}
