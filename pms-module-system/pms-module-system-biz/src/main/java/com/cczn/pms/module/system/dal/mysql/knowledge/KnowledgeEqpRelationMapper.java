package com.cczn.pms.module.system.dal.mysql.knowledge;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.controller.admin.knowledge.vo.KnowledgeEqpRelationMapperFindVO;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeEqpRelationDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 知识与设备关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface KnowledgeEqpRelationMapper extends BaseMapperX<KnowledgeEqpRelationDO> {

    @Delete("delete from system_knowledge_eqp_relation where knowledge_id = #{knowledgeId}")
    void deleteByKnowledgeId(@Param("knowledgeId") Long knowledgeId);

    default List<KnowledgeEqpRelationDO> selectList(KnowledgeEqpRelationMapperFindVO reqVO) {
        return selectList(new LambdaQueryWrapperX<KnowledgeEqpRelationDO>()
                .inIfPresent(KnowledgeEqpRelationDO::getKnowledgeId, reqVO.getKnowledgeIds())
                .inIfPresent(KnowledgeEqpRelationDO::getEqpId, reqVO.getEqpIds())
                .select(KnowledgeEqpRelationDO::getId, KnowledgeEqpRelationDO::getKnowledgeId,
                        KnowledgeEqpRelationDO::getEqpId, KnowledgeEqpRelationDO::getEqpName));
    }
}
