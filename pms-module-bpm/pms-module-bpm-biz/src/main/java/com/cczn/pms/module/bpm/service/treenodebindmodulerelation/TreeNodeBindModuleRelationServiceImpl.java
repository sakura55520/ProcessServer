package com.cczn.pms.module.bpm.service.treenodebindmodulerelation;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.convert.treenodebindmodulerelation.TreeNodeBindModuleRelationConvert;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindmodulerelation.TreeNodeBindModuleRelationMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 流程定义 和设备（腔室）关联 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class TreeNodeBindModuleRelationServiceImpl implements TreeNodeBindModuleRelationService {

    @Resource
    private TreeNodeBindModuleRelationMapper treeNodeBindModuleRelationMapper;

    @Override
    public Long createTreeNodeBindModuleRelation(TreeNodeBindModuleRelationCreateReqVO createReqVO) {
        // 插入
        TreeNodeBindModuleRelationDO treeNodeBindModuleRelation = TreeNodeBindModuleRelationConvert.INSTANCE.convert(createReqVO);
        treeNodeBindModuleRelationMapper.insert(treeNodeBindModuleRelation);
        // 返回
        return treeNodeBindModuleRelation.getId();
    }

    @Override
    public void updateTreeNodeBindModuleRelation(TreeNodeBindModuleRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateTreeNodeBindModuleRelationExists(updateReqVO.getId());
        // 更新
        TreeNodeBindModuleRelationDO updateObj = TreeNodeBindModuleRelationConvert.INSTANCE.convert(updateReqVO);
        treeNodeBindModuleRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteTreeNodeBindModuleRelation(Long id) {
        // 校验存在
        validateTreeNodeBindModuleRelationExists(id);
        // 删除
        treeNodeBindModuleRelationMapper.deleteById(id);
    }

    private void validateTreeNodeBindModuleRelationExists(Long id) {
        if (treeNodeBindModuleRelationMapper.selectById(id) == null) {
            throw exception(TREE_NODE_BIND_MODULE_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public TreeNodeBindModuleRelationDO getTreeNodeBindModuleRelation(Long id) {
        return treeNodeBindModuleRelationMapper.selectById(id);
    }

    @Override
    public List<TreeNodeBindModuleRelationDO> getTreeNodeBindModuleRelationList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return treeNodeBindModuleRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TreeNodeBindModuleRelationDO> getTreeNodeBindModuleRelationPage(TreeNodeBindModuleRelationPageReqVO pageReqVO) {
        return treeNodeBindModuleRelationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TreeNodeBindModuleRelationDO> getTreeNodeBindModuleRelationList(TreeNodeBindModuleRelationExportReqVO exportReqVO) {
        return treeNodeBindModuleRelationMapper.selectList(exportReqVO);
    }

}
