package com.cczn.pms.module.bpm.dal.mysql.treenodebind;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.TreeNodeBindExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.TreeNodeBindPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * Bpm 流程定义的拓展 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface TreeNodeBindMapper extends BaseMapperX<TreeNodeBindDO> {

    default PageResult<TreeNodeBindDO> selectPage(TreeNodeBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TreeNodeBindDO>()
                .likeIfPresent(TreeNodeBindDO::getName, reqVO.getName())
                .eqIfPresent(TreeNodeBindDO::getModelId, reqVO.getModelId())
                .eqIfPresent(TreeNodeBindDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(TreeNodeBindDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TreeNodeBindDO::getProcessTreeId, reqVO.getProcessTreeId())
                .orderByDesc(TreeNodeBindDO::getId));
    }

    default List<TreeNodeBindDO> selectList(TreeNodeBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TreeNodeBindDO>()
                .likeIfPresent(TreeNodeBindDO::getName, reqVO.getName())
                .eqIfPresent(TreeNodeBindDO::getModelId, reqVO.getModelId())
                .eqIfPresent(TreeNodeBindDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(TreeNodeBindDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TreeNodeBindDO::getProcessTreeId, reqVO.getProcessTreeId())
                .orderByDesc(TreeNodeBindDO::getId));
    }

    default List<TreeNodeBindDO> selectByTree(Long treeId) {
        return selectList(new LambdaQueryWrapperX<TreeNodeBindDO>()
                .eqIfPresent(TreeNodeBindDO::getProcessTreeId, treeId)
                .orderByDesc(TreeNodeBindDO::getId));
    }

    default List<TreeNodeBindDO> selectEqp(Long treeId, Long eqpId) {
        MPJLambdaWrapper<TreeNodeBindDO> wrapper = JoinWrappers.lambda(TreeNodeBindDO.class)
                .selectAll(TreeNodeBindDO.class)
                .innerJoin(TreeNodeBindModuleRelationDO.class,
                        TreeNodeBindModuleRelationDO::getTreeNodeBindId,
                        TreeNodeBindDO::getId)
                .eq(TreeNodeBindModuleRelationDO::getEqpId, eqpId)
                .eq(TreeNodeBindDO::getProcessTreeId, treeId)
                .orderByDesc(TreeNodeBindDO::getCreateTime);
        return selectJoinList(TreeNodeBindDO.class, wrapper);
    }

    default int updateDefinitionId(String modelId, String definitionId) {
        LambdaUpdateWrapper<TreeNodeBindDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(TreeNodeBindDO::getModelId, modelId);
        updateWrapper.set(TreeNodeBindDO::getProcessDefinitionId, definitionId);
        return update(updateWrapper);
    }

}
