package com.cczn.pms.module.bpm.dal.mysql.treenodebindmodulerelation;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.TreeNodeBindModuleRelationExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.TreeNodeBindModuleRelationPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 流程定义 和设备（腔室）关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface TreeNodeBindModuleRelationMapper extends BaseMapperX<TreeNodeBindModuleRelationDO> {

    default PageResult<TreeNodeBindModuleRelationDO> selectPage(TreeNodeBindModuleRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TreeNodeBindModuleRelationDO>()
                .eqIfPresent(TreeNodeBindModuleRelationDO::getEqpId, reqVO.getEqpId())
                .eqIfPresent(TreeNodeBindModuleRelationDO::getFlowKey, reqVO.getFlowKey())
                .eqIfPresent(TreeNodeBindModuleRelationDO::getProcessTreeId, reqVO.getProcessTreeId())
                .likeIfPresent(TreeNodeBindModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(TreeNodeBindModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TreeNodeBindModuleRelationDO::getTreeNodeBindId, reqVO.getTreeNodeBindId())
                .orderByDesc(TreeNodeBindModuleRelationDO::getId));
    }

    default List<TreeNodeBindModuleRelationDO> selectList(TreeNodeBindModuleRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TreeNodeBindModuleRelationDO>()
                .eqIfPresent(TreeNodeBindModuleRelationDO::getEqpId, reqVO.getEqpId())
                .eqIfPresent(TreeNodeBindModuleRelationDO::getFlowKey, reqVO.getFlowKey())
                .eqIfPresent(TreeNodeBindModuleRelationDO::getProcessTreeId, reqVO.getProcessTreeId())
                .likeIfPresent(TreeNodeBindModuleRelationDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(TreeNodeBindModuleRelationDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TreeNodeBindModuleRelationDO::getTreeNodeBindId, reqVO.getTreeNodeBindId())
                .orderByDesc(TreeNodeBindModuleRelationDO::getId));
    }

    default List<TreeNodeBindModuleRelationDO> selectList(Long bindId) {
        return selectList(new LambdaQueryWrapperX<TreeNodeBindModuleRelationDO>()
                .eqIfPresent(TreeNodeBindModuleRelationDO::getTreeNodeBindId, bindId)
                .orderByDesc(TreeNodeBindModuleRelationDO::getId));
    }

    default int deleteByTreeNodeId(Long bindId) {
        return delete(new LambdaQueryWrapperX<TreeNodeBindModuleRelationDO>()
                .eq(TreeNodeBindModuleRelationDO::getTreeNodeBindId, bindId)
        );
    }

    default TreeNodeBindModuleRelationDO selectOne(Long eqpId,
                                                   Long processTreeId) {
        return selectOne(TreeNodeBindModuleRelationDO::getProcessTreeId, processTreeId,
                TreeNodeBindModuleRelationDO::getEqpId, eqpId
        );
    }

    default List<TreeNodeBindModuleRelationDO> selectEqpTreeList(Long eqpId,
                                                                 Long processTreeId) {
        return selectList(
                new LambdaQueryWrapperX<TreeNodeBindModuleRelationDO>()
                        .eqIfPresent(TreeNodeBindModuleRelationDO::getProcessTreeId, processTreeId)
                        .eq(TreeNodeBindModuleRelationDO::getEqpId, eqpId)
        );
    }


}
