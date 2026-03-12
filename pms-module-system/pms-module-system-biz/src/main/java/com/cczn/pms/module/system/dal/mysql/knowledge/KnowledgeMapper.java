package com.cczn.pms.module.system.dal.mysql.knowledge;

import java.util.*;

import cn.hutool.core.collection.CollUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeDO;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeEqpRelationDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.system.controller.admin.knowledge.vo.*;

/**
 * 知识内容 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface KnowledgeMapper extends BaseMapperX<KnowledgeDO> {

    default PageResult<KnowledgeDO> selectPage(KnowledgePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<KnowledgeDO>()
                .likeIfPresent(KnowledgeDO::getName, reqVO.getName())
                .eqIfPresent(KnowledgeDO::getWarehouseId, reqVO.getWarehouseId())
                .likeIfPresent(KnowledgeDO::getKeyWord, reqVO.getKeyWord())
                .orderByDesc(KnowledgeDO::getId)
                .select(KnowledgeDO::getId, KnowledgeDO::getWarehouseId, KnowledgeDO::getKeyWord,
                        KnowledgeDO::getName, BaseDO::getUpdateTime));
    }


    /**
     * 获取除富文本内容的字段
     *
     * @param reqVO
     * @return
     */
    default List<KnowledgeDO> selectWithoutContent(KnowledgeMapperFindVO reqVO) {
        MPJLambdaWrapper<KnowledgeDO> wrapper = JoinWrappers.lambda(KnowledgeDO.class)
                .select(KnowledgeDO::getId, KnowledgeDO::getKeyWord, KnowledgeDO::getWarehouseId)
                .distinct()
                .eqIfAbsent(KnowledgeEqpRelationDO::getEqpId, reqVO.getEqpId())
                .eqIfAbsent(KnowledgeDO::getWarehouseId, reqVO.getWarehouseId())
                .innerJoin(KnowledgeEqpRelationDO.class,
                        KnowledgeEqpRelationDO::getKnowledgeId,
                        KnowledgeDO::getId);
        if (CollUtil.isNotEmpty(reqVO.getWarehouseIds())){
            wrapper.in(KnowledgeDO::getWarehouseId,reqVO.getWarehouseIds());
        }
        return selectList(wrapper);
    }

    default Long selectCountByWarehouseId(Long warehouseId) {
        return selectCount(new LambdaQueryWrapperX<KnowledgeDO>().eq(KnowledgeDO::getWarehouseId, warehouseId));
    }

}
