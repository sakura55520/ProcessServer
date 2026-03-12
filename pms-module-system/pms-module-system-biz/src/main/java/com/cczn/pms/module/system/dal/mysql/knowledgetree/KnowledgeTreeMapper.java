package com.cczn.pms.module.system.dal.mysql.knowledgetree;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.dal.dataobject.knowledgetree.KnowledgeTreeDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 知识库所属树 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface KnowledgeTreeMapper extends BaseMapperX<KnowledgeTreeDO> {

}
