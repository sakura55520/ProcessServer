package com.cczn.pms.module.system.dal.mysql.knowledgewarehouse;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeDO;
import com.cczn.pms.module.system.dal.dataobject.knowledgewarehouse.KnowledgeWarehouseDO;
import com.cczn.pms.module.system.enums.knowledge.KnowledgeStatusEnum;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo.*;

/**
 * 知识库 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface KnowledgeWarehouseMapper extends BaseMapperX<KnowledgeWarehouseDO> {

    default PageResult<KnowledgeWarehouseDO> selectPage(KnowledgeWarehousePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<KnowledgeWarehouseDO>()
                .likeIfPresent(KnowledgeWarehouseDO::getName, reqVO.getName())
                .inIfPresent(KnowledgeWarehouseDO::getTreeId, reqVO.getTreeIds())
                .eqIfPresent(KnowledgeWarehouseDO::getRemark, reqVO.getRemark())
                .eqIfPresent(KnowledgeWarehouseDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(KnowledgeWarehouseDO::getModifyTime, reqVO.getModifyTime())
                .betweenIfPresent(KnowledgeWarehouseDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(KnowledgeWarehouseDO::getId));
    }


    default List<KnowledgeWarehouseDO> selectByKnowledgeIds(List<Long> knowledgeIds){
        MPJLambdaWrapper<KnowledgeWarehouseDO> wrapper = JoinWrappers.lambda(KnowledgeWarehouseDO.class)
                .selectAll(KnowledgeWarehouseDO.class)
                .distinct()
                .eq(KnowledgeWarehouseDO::getStatus, KnowledgeStatusEnum.ON.getStatus())
                .in(KnowledgeDO::getId, knowledgeIds)
                .innerJoin(KnowledgeDO.class,
                        KnowledgeDO::getWarehouseId,
                        KnowledgeWarehouseDO::getId);
        return selectList(wrapper);
    }
}
