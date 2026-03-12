package com.cczn.pms.module.bpm.service.treenodebind;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageItemRespVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.rule.BpmBindTaskAssignRuleVO;
import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.*;
import com.cczn.pms.module.bpm.convert.treenodebind.TreeNodeBindConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmmodelmodulerelation.BpmModelModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmTaskAssignRuleDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindassignrule.TreeNodeBindAssignRuleDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmmodelmodulerelation.BpmModelModuleRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
import com.cczn.pms.module.bpm.dal.mysql.definition.BpmTaskAssignRuleMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebind.TreeNodeBindMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindassignrule.TreeNodeBindAssignRuleMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindmodulerelation.TreeNodeBindModuleRelationMapper;
import com.cczn.pms.module.bpm.service.definition.BpmBindTaskAssignRuleService;
import com.cczn.pms.module.bpm.service.definition.BpmFormService;
import com.cczn.pms.module.bpm.service.definition.BpmModelService;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.TREE_NODE_BIND_NOT_EXISTS;

/**
 * Bpm 流程定义的拓展 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class TreeNodeBindServiceImpl implements TreeNodeBindService {

    @Resource
    private TreeNodeBindMapper treeNodeBindMapper;

    @Resource
    private EqpMapper eqpMapper;

    @Override
    @Transactional
    public Long createTreeNodeBind(TreeNodeBindCreateReqVO createReqVO) {
        // 插入
        TreeNodeBindDO treeNodeBind = TreeNodeBindConvert.INSTANCE.convert(createReqVO);
        treeNodeBindMapper.insert(treeNodeBind);

        // 删除该流程与设备的所有绑定 再添加关联
//        cleanModelModuleRelationByFlowKey(createReqVO.getKey());

        List<TreeNodeBindModuleRelationDO> relationDOS = new ArrayList<>();
        createReqVO.getEqpIds().forEach(eqpId -> {
//            cleanModelModuleRelation(createReqVO.getProcessTreeId(), eqpId);
            EqpDO eqp = eqpMapper.selectOne("id", eqpId);
            if (Objects.isNull(eqp)) {
                return;
            }
            TreeNodeBindModuleRelationDO relation = new TreeNodeBindModuleRelationDO();
            relation.setProcessTreeId(createReqVO.getProcessTreeId());
            relation.setTreeNodeBindId(treeNodeBind.getId());
            relation.setEqpId(eqpId);
            relation.setEqpName(eqp.getEqpName());
            relation.setFlowKey(createReqVO.getModel().getKey());
            relationDOS.add(relation);
        });

        treeNodeBindModuleRelationMapper.insertBatch(relationDOS);

        saveAssigns(treeNodeBind.getId(), createReqVO.getModelId(), createReqVO.getAssigns());
        // 返回
        return treeNodeBind.getId();
    }

    @Override
    @Transactional
    public void updateTreeNodeBind(TreeNodeBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateTreeNodeBindExists(updateReqVO.getId());

        cleanModelModuleRelationByBindId(updateReqVO.getId());

        List<TreeNodeBindModuleRelationDO> relationDOS = new ArrayList<>();
        updateReqVO.getEqpIds().forEach(eqpId -> {
//            cleanModelModuleRelation(createReqVO.getProcessTreeId(), eqpId);
            EqpDO eqp = eqpMapper.selectOne("id", eqpId);
            if (Objects.isNull(eqp)) {
                return;
            }
            TreeNodeBindModuleRelationDO relation = new TreeNodeBindModuleRelationDO();
            relation.setProcessTreeId(updateReqVO.getProcessTreeId());
            relation.setTreeNodeBindId(updateReqVO.getId());
            relation.setEqpId(eqpId);
            relation.setEqpName(eqp.getEqpName());
            relation.setFlowKey(updateReqVO.getModel().getKey());
            relationDOS.add(relation);
        });

        saveAssigns(updateReqVO.getId(), updateReqVO.getModelId(), updateReqVO.getAssigns());

        treeNodeBindModuleRelationMapper.insertBatch(relationDOS);

        // 更新
        TreeNodeBindDO updateObj = TreeNodeBindConvert.INSTANCE.convert(updateReqVO);
        treeNodeBindMapper.updateById(updateObj);
    }

    public void saveAssigns(Long treeNodeBindId, String modelId,
                            List<BpmBindTaskAssignRuleVO> assigns) {
        assigns.forEach(assign -> {
            TreeNodeBindAssignRuleDO treeNodeBindAssignRuleDO = new TreeNodeBindAssignRuleDO();

            treeNodeBindAssignRuleDO.setId(assign.getId());
            treeNodeBindAssignRuleDO.setTreeNodeBindId(assign.getTreeNodeBindId());
            treeNodeBindAssignRuleDO.setModelId(modelId);
            treeNodeBindAssignRuleDO.setProcessDefinitionId("");
            treeNodeBindAssignRuleDO.setTaskDefinitionKey(assign.getTaskDefinitionKey());
            treeNodeBindAssignRuleDO.setType(assign.getType());
            treeNodeBindAssignRuleDO.setOptions(assign.getOptions());
            treeNodeBindAssignRuleDO.setNotificationKey(assign.getNotificationKey());
            treeNodeBindAssignRuleDO.setTreeNodeBindId(treeNodeBindId);
            if (treeNodeBindAssignRuleDO.getId() != null) {
                treeNodeBindAssignRuleMapper.updateById(treeNodeBindAssignRuleDO);
            } else {
                treeNodeBindAssignRuleMapper.insert(treeNodeBindAssignRuleDO);
            }
        });
    }

    @Override
    public void deleteTreeNodeBind(Long id) {
        // 校验存在
        validateTreeNodeBindExists(id);
        // 删除
        treeNodeBindMapper.deleteById(id);
        // 删除规则与设备的关联
        cleanModelModuleRelationByBindId(id);

        cleanAssignRuleRelationByBindId(id);
    }


    /**
     * 删除规则中指派规则关联
     *
     * @param id
     */
    private void cleanAssignRuleRelationByBindId(Long id) {
        bpmBindTaskAssignRuleService.deleteByBindId(id);
    }

    private void validateTreeNodeBindExists(Long id) {
        if (treeNodeBindMapper.selectById(id) == null) {
            throw exception(TREE_NODE_BIND_NOT_EXISTS);
        }
    }

    @Override
    public TreeNodeBindRespVO getTreeNodeBind(Long id) {
        TreeNodeBindDO treeNodeBind = treeNodeBindMapper.selectById(id);
        TreeNodeBindRespVO res = TreeNodeBindConvert.INSTANCE.convert(treeNodeBind);
        addModel(res);
        return res;
    }

    public void addModel(TreeNodeBindRespVO res) {

        BpmModelPageItemRespVO model = bpmModelService.getItemModel(res.getModelId(),res.getProcessTreeId());
        res.setModel(model);

        List<TreeNodeBindModuleRelationDO> eqps =
                treeNodeBindModuleRelationMapper.selectList(res.getId());
        res.setEqps(eqps);
        res.setEqpIds(eqps.stream().map(TreeNodeBindModuleRelationDO::getEqpId).collect(Collectors.toSet()));

        res.setAssigns(bpmBindTaskAssignRuleService.getTaskAssignRuleList(res.getId(), res.getModelId(), null));
    }


    @Override
    public List<TreeNodeBindRespVO> getTreeNodeBindList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        List<TreeNodeBindDO> DOs = treeNodeBindMapper.selectBatchIds(ids);
        return DOs.stream().map(treeNodeBind -> {
            TreeNodeBindRespVO resp = TreeNodeBindConvert.INSTANCE.convert(treeNodeBind);
            addModel(resp);
            return resp;
        }).collect(Collectors.toList());
    }

    @Override
    public PageResult<TreeNodeBindRespVO> getTreeNodeBindPage(TreeNodeBindPageReqVO pageReqVO) {
        PageResult<TreeNodeBindDO> pageRes = treeNodeBindMapper.selectPage(pageReqVO);
        PageResult<TreeNodeBindRespVO> res = TreeNodeBindConvert.INSTANCE.convertPage(pageRes);
        res.getList().parallelStream().forEach(this::addModel);
        return res;
    }

    @Override
    public List<TreeNodeBindDO> getTreeNodeBindList(TreeNodeBindExportReqVO exportReqVO) {
        return treeNodeBindMapper.selectList(exportReqVO);
    }

    @Override
    public List<TreeNodeBindDO> getByEqp(Long eqpId, Long processTreeId) {
        List<TreeNodeBindDO> bindDOS = treeNodeBindMapper.selectEqp(processTreeId, eqpId);
        return bindDOS;
    }

    @Resource
    private BpmFormService bpmFormService;

    @Resource
    private BpmModelService bpmModelService;

    @Resource
    private BpmProcessTreeMapper bpmProcessTreeMapper;

    @Resource
    private TreeNodeBindModuleRelationMapper treeNodeBindModuleRelationMapper;

    @Resource
    private TreeNodeBindAssignRuleMapper treeNodeBindAssignRuleMapper;

    @Resource
    private BpmTaskAssignRuleMapper bpmTaskAssignRuleMapper;

    @Resource
    private BpmBindTaskAssignRuleService bpmBindTaskAssignRuleService;

    @Resource
    private BpmModelModuleRelationMapper bpmModelModuleRelationMapper;

    @Override
    public String migration() {
        List<BpmProcessTreeDO> treeDOS = bpmProcessTreeMapper.selectList();
        treeDOS.forEach(node -> {
            BpmModelPageReqVO pageReqVO = new BpmModelPageReqVO();
            pageReqVO.setProcessTreeId(node.getId());
            pageReqVO.setPageNo(1);
            pageReqVO.setPageSize(10000);
            PageResult<BpmModelPageItemRespVO> res = bpmModelService.getModelPage(pageReqVO);
            res.getList().forEach(model -> {
                TreeNodeBindDO definitionExt = new TreeNodeBindDO();
                definitionExt.setProcessTreeId(node.getId());
                definitionExt.setProcessDefinitionId(model.getProcessDefinition() == null ? null : model.getProcessDefinition().getId());
                definitionExt.setModelId(model.getId());
                definitionExt.setDescription(model.getDescription());
                definitionExt.setName(model.getName());
                definitionExt.setQuartzId(model.getQuartzId());

                treeNodeBindMapper.insert(definitionExt);

                BpmModelModuleRelationExportReqVO relationDO = new BpmModelModuleRelationExportReqVO();
                relationDO.setFlowKey(model.getKey());
                List<BpmModelModuleRelationDO> eqps =
                        bpmModelModuleRelationMapper.selectList(relationDO);

                eqps.forEach(eqp -> {
                    TreeNodeBindModuleRelationDO moduleRelationDO =
                            new TreeNodeBindModuleRelationDO();

                    moduleRelationDO.setEqpId(eqp.getEqpId());
                    moduleRelationDO.setEqpName(eqp.getEqpName());
                    moduleRelationDO.setId(eqp.getId());
                    moduleRelationDO.setTreeNodeBindId(definitionExt.getId());
                    moduleRelationDO.setProcessTreeId(node.getId());
                    moduleRelationDO.setFlowKey(model.getKey());
                    treeNodeBindModuleRelationMapper.insert(moduleRelationDO);
                });

                List<BpmTaskAssignRuleDO> rules =
                        bpmTaskAssignRuleMapper.selectAllListByModelId(model.getId());

                rules.forEach(rule -> {
                    TreeNodeBindAssignRuleDO bpmBindTaskAssignRuleDO = new TreeNodeBindAssignRuleDO();
                    BeanUtils.copyProperties(rule, bpmBindTaskAssignRuleDO);
                    bpmBindTaskAssignRuleDO.setTreeNodeBindId(definitionExt.getId());
                    treeNodeBindAssignRuleMapper.insert(bpmBindTaskAssignRuleDO);
                });
            });
        });
        return "";
    }

    /**
     * 根据流程分组id跟流程key删除关联
     *
     * @param treeNodeBindId
     */
    private void cleanModelModuleRelationByBindId(Long treeNodeBindId) {
        treeNodeBindModuleRelationMapper.deleteByTreeNodeId(treeNodeBindId);
    }
}
