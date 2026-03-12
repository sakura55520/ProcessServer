package com.cczn.pms.module.system.convert.knowledge;

import java.util.*;

import com.cczn.pms.module.system.controller.admin.knowledge.vo.KnowledgeEqpRelationBaseVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeEqpRelationDO;

/**
 * 知识与设备关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface KnowledgeEqpRelationConvert {

    KnowledgeEqpRelationConvert INSTANCE = Mappers.getMapper(KnowledgeEqpRelationConvert.class);

    List<KnowledgeEqpRelationDO> convertList01(List<KnowledgeEqpRelationBaseVO> list);

    List<KnowledgeEqpRelationBaseVO> convertList02(List<KnowledgeEqpRelationDO> list);
}
