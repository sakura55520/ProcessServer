package com.cczn.pms.module.system.convert.knowledgetree;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.*;
import com.cczn.pms.module.system.dal.dataobject.knowledgetree.KnowledgeTreeDO;

/**
 * 知识库所属树 Convert
 *
 * @author 管理员
 */
@Mapper
public interface KnowledgeTreeConvert {

    KnowledgeTreeConvert INSTANCE = Mappers.getMapper(KnowledgeTreeConvert.class);

    KnowledgeTreeDO convert(KnowledgeTreeCreateReqVO bean);

    KnowledgeTreeDO convert(KnowledgeTreeUpdateReqVO bean);

    KnowledgeTreeRespVO convert(KnowledgeTreeDO bean);

    List<KnowledgeTreeRespVO> convertList(List<KnowledgeTreeDO> list);

    PageResult<KnowledgeTreeRespVO> convertPage(PageResult<KnowledgeTreeDO> page);


}
