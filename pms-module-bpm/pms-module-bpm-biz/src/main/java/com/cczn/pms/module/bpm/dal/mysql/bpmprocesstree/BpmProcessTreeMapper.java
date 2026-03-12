package com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreeExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreePageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 过程分类树 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface BpmProcessTreeMapper extends BaseMapperX<BpmProcessTreeDO> {

    default BpmProcessTreeDO selectByName(String dictType, String dictValue) {
        return selectOne(new LambdaQueryWrapperX<BpmProcessTreeDO>()
                .eq(BpmProcessTreeDO::getDictValue, dictValue)
                .eq(BpmProcessTreeDO::getDictType, dictType)
                .ne(BpmProcessTreeDO::getParentId, 0)
                .orderByDesc(BpmProcessTreeDO::getId));
    }

    default List<BpmProcessTreeDO> selectByType(String dictType) {
        return selectList(new LambdaQueryWrapperX<BpmProcessTreeDO>()
                .eq(BpmProcessTreeDO::getDictType, dictType)
                .ne(BpmProcessTreeDO::getParentId, 0)
                .orderByDesc(BpmProcessTreeDO::getId));
    }


    default List<BpmProcessTreeDO> selectParent(Long parentId) {
        return selectList(new LambdaQueryWrapperX<BpmProcessTreeDO>()
                .eqIfPresent(BpmProcessTreeDO::getParentId, parentId)
        );
    }


    default PageResult<BpmProcessTreeDO> selectPage(BpmProcessTreePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmProcessTreeDO>()
                .likeIfPresent(BpmProcessTreeDO::getName, reqVO.getName())
                .eqIfPresent(BpmProcessTreeDO::getParentId, reqVO.getParentId())
                .eqIfPresent(BpmProcessTreeDO::getSort, reqVO.getSort())
                .eqIfPresent(BpmProcessTreeDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(BpmProcessTreeDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(BpmProcessTreeDO::getDictValue, reqVO.getDictValue())
                .eqIfPresent(BpmProcessTreeDO::getDictType, reqVO.getDictType())
                .orderByDesc(BpmProcessTreeDO::getId));
    }

    default List<BpmProcessTreeDO> selectList(BpmProcessTreeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BpmProcessTreeDO>()
                .likeIfPresent(BpmProcessTreeDO::getName, reqVO.getName())
                .eqIfPresent(BpmProcessTreeDO::getParentId, reqVO.getParentId())
                .eqIfPresent(BpmProcessTreeDO::getSort, reqVO.getSort())
                .eqIfPresent(BpmProcessTreeDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(BpmProcessTreeDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(BpmProcessTreeDO::getDictValue, reqVO.getDictValue())
                .eqIfPresent(BpmProcessTreeDO::getDictType, reqVO.getDictType())
                .orderByAsc(BpmProcessTreeDO::getId));
    }

}