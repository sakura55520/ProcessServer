package com.cczn.pms.module.bpm.service.definition;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.collection.CollectionUtils;
import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.framework.common.util.object.PageUtils;
import com.cczn.pms.framework.common.util.validation.ValidationUtils;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationRespVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.*;
import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.TreeNodeBindExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.TreeNodeBindModuleRelationExportReqVO;
import com.cczn.pms.module.bpm.convert.bpmmodelmodulerelation.BpmModelModuleRelationConvert;
import com.cczn.pms.module.bpm.convert.definition.BpmModelConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmmodelmodulerelation.BpmModelModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmFormDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmmodelmodulerelation.BpmModelModuleRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
import com.cczn.pms.module.bpm.dal.mysql.definition.BpmFormMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebind.TreeNodeBindMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindmodulerelation.TreeNodeBindModuleRelationMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmModelFormTypeEnum;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairServiceImpl;
import com.cczn.pms.module.bpm.service.definition.dto.BpmModelMetaInfoRespDTO;
import com.cczn.pms.module.bpm.service.definition.dto.BpmProcessDefinitionCreateReqDTO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import lombok.extern.slf4j.Slf4j;
import org.flowable.bpmn.converter.BpmnXMLConverter;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.common.engine.impl.db.SuspensionState;
import org.flowable.common.engine.impl.util.io.BytesStreamSource;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ModelQuery;
import org.flowable.engine.repository.ProcessDefinition;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.framework.common.util.collection.CollectionUtils.convertMap;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

/**
 * Flowable流程模型实现
 * 主要进行 Flowable {@link Model} 的维护
 *
 * @author yunlongn
 * PMS
 * @author jason
 */
@Service
@Validated
@Slf4j
public class BpmModelServiceImpl implements BpmModelService {

    @Resource
    private RepositoryService repositoryService;
    @Resource
    private BpmProcessDefinitionService processDefinitionService;
    @Resource
    private BpmFormService bpmFormService;
    @Resource
    private BpmBindTaskAssignRuleService taskAssignRuleService;

    @Resource
    private BpmModelModuleRelationMapper bpmModelModuleRelationMapper;

    @Resource
    private TreeNodeBindModuleRelationMapper treeNodeBindModuleRelationMapper;

    @Resource
    private BpmFormMapper bpmFormMapper;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private BpmDeviceCheckMapper bpmDeviceCheckMapper;

    @Resource
    private BpmProcessTreeMapper bpmProcessTreeMapper;

    @Resource
    private TreeNodeBindMapper treeNodeBindMapper;


//    @Override
//    public PageResult<BpmModelPageItemRespVO> appModelPage(BpmModelPageReqVO pageVO) {
//        PageResult<BpmModelPageItemRespVO> res = getModelPage(pageVO);
//
//        return new PageResult<>(BpmModelConvert.INSTANCE.convertList(models, formMap,
//                deploymentMap, processDefinitionMap, flowKeyMap), modelCount);
//    }
//

    @Override
    public PageResult<BpmModelPageItemRespVO> getModelPage(BpmModelPageReqVO pageVO) {
        ModelQuery modelQuery = repositoryService.createModelQuery();
        if (StrUtil.isNotBlank(pageVO.getKey())) {
            modelQuery.modelKey(pageVO.getKey());
        }
        if (StrUtil.isNotBlank(pageVO.getName())) {
            modelQuery.modelNameLike("%" + pageVO.getName() + "%"); // 模糊匹配
        }
        if (pageVO.getProcessTreeId() != null) {
            modelQuery.modelCategory(pageVO.getProcessTreeId().toString());
        }
        // 执行查询
        List<Model> models = modelQuery.orderByCreateTime().desc()
                .listPage(PageUtils.getStart(pageVO), pageVO.getPageSize());

        // 获得 Form Map
        Set<Long> formIds = CollectionUtils.convertSet(models, model -> {
            BpmModelMetaInfoRespDTO metaInfo = JsonUtils.parseObject(model.getMetaInfo(), BpmModelMetaInfoRespDTO.class);
            return metaInfo != null ? metaInfo.getFormId() : null;
        });
        Map<Long, BpmFormDO> formMap = bpmFormService.getFormMap(formIds);

        // 获得 Deployment Map
        Set<String> deploymentIds = new HashSet<>();
        models.forEach(model -> CollectionUtils.addIfNotNull(deploymentIds, model.getDeploymentId()));
        Map<String, Deployment> deploymentMap = processDefinitionService.getDeploymentMap(deploymentIds);

        Set<String> flowKeys = new HashSet<>();
        models.forEach(model -> CollectionUtils.addIfNotNull(flowKeys, model.getKey()));
//        Map<String, List<BpmModelModuleRelationDO>> flowKeyMap = new HashMap<>();
        flowKeys.forEach(flowKey -> {
            BpmModelModuleRelationExportReqVO relationDO = new BpmModelModuleRelationExportReqVO();
            relationDO.setFlowKey(flowKey);
//            List<BpmModelModuleRelationDO> eqps =
//                    bpmModelModuleRelationMapper.selectList(relationDO);
//            flowKeyMap.put(flowKey, eqps);
        });


        // 获得 ProcessDefinition Map
        List<ProcessDefinition> processDefinitions = processDefinitionService.getProcessDefinitionListByDeploymentIds(deploymentIds);
        Map<String, ProcessDefinition> processDefinitionMap = convertMap(processDefinitions, ProcessDefinition::getDeploymentId);

        // 拼接结果
        long modelCount = modelQuery.count();
//        PageResult<BpmModelPageItemRespVO> result = new PageResult<>(BpmModelConvert.INSTANCE.convertList(models, formMap,
//                deploymentMap, processDefinitionMap, flowKeyMap), modelCount);
        PageResult<BpmModelPageItemRespVO> result = new PageResult<>(BpmModelConvert.INSTANCE.convertList(models, formMap,
                deploymentMap, processDefinitionMap), modelCount);

        // <表单id，表单json>
        Map<Long, String> formId_formJson = new HashMap<>();
        for (BpmModelPageItemRespVO bpmModelPageItemRespVO : result.getList()) {
            // 表单id
            Long formId = bpmModelPageItemRespVO.getFormId();
            // 存在直接获取
            if (formId_formJson.containsKey(bpmModelPageItemRespVO.getFormId())) {
                bpmModelPageItemRespVO.setFormJson(formId_formJson.get(formId));
            } else {// 不存 在查询
                String formJson = bpmFormMapper.selectFormJsonById(formId);
                bpmModelPageItemRespVO.setFormJson(formJson);
                formId_formJson.put(formId, formJson);
            }
        }
        return result;
    }

    @Override
    public PageResult<BpmModelPageItemRespVO> getModelSimplePage(BpmModelPageReqVO pageVO) {
        ModelQuery modelQuery = repositoryService.createModelQuery();
        if (StrUtil.isNotBlank(pageVO.getKey())) {
            modelQuery.modelKey(pageVO.getKey());
        }
        if (StrUtil.isNotBlank(pageVO.getName())) {
            modelQuery.modelNameLike("%" + pageVO.getName() + "%"); // 模糊匹配
        }
        if (pageVO.getProcessTreeId() != null) {
            modelQuery.modelCategory(pageVO.getProcessTreeId().toString());
        }
        // 执行查询
        List<Model> models = modelQuery.orderByCreateTime().desc()
                .listPage(PageUtils.getStart(pageVO), pageVO.getPageSize());

        // 拼接结果
        long modelCount = modelQuery.count();
        PageResult<BpmModelPageItemRespVO> result = new PageResult<>(BpmModelConvert.INSTANCE.convertSimpleList(models), modelCount);

        return result;
    }

    @Override
    public List<BpmModelPageItemRespVO> simpleList(BpmModelPageReqVO pageVO) {
        List<TreeNodeBindDO> treeNodeBindDOS =
                treeNodeBindMapper.selectList(new TreeNodeBindExportReqVO().setProcessTreeId(pageVO.getProcessTreeId()));
        ModelQuery modelQuery = repositoryService.createModelQuery();
        if (StrUtil.isNotBlank(pageVO.getKey())) {
            modelQuery.modelKey(pageVO.getKey());
        }
        if (StrUtil.isNotBlank(pageVO.getName())) {
            modelQuery.modelNameLike("%" + pageVO.getName() + "%"); // 模糊匹配
        }
        if (pageVO.getProcessTreeId() != null) {
            modelQuery.modelCategory(pageVO.getProcessTreeId().toString());
        }
        // 执行查询
        List<Model> models = modelQuery.orderByCreateTime().desc().list();


        // 获得 Form Map
        Set<Long> formIds = CollectionUtils.convertSet(models, model -> {
            BpmModelMetaInfoRespDTO metaInfo = JsonUtils.parseObject(model.getMetaInfo(), BpmModelMetaInfoRespDTO.class);
            return metaInfo != null ? metaInfo.getFormId() : null;
        });
        Map<Long, BpmFormDO> formMap = bpmFormService.getFormMap(formIds);

        // 获得 Deployment Map
        Set<String> deploymentIds = new HashSet<>();
        models.forEach(model -> CollectionUtils.addIfNotNull(deploymentIds, model.getDeploymentId()));
        Map<String, Deployment> deploymentMap = processDefinitionService.getDeploymentMap(deploymentIds);

        Set<String> flowKeys = new HashSet<>();
        models.forEach(model -> CollectionUtils.addIfNotNull(flowKeys, model.getKey()));

        // 获得 ProcessDefinition Map
        List<ProcessDefinition> processDefinitions = processDefinitionService.getProcessDefinitionListByDeploymentIds(deploymentIds);
        Map<String, ProcessDefinition> processDefinitionMap = convertMap(processDefinitions, ProcessDefinition::getDeploymentId);

        // 拼接结果
        long modelCount = modelQuery.count();
        PageResult<BpmModelPageItemRespVO> result = new PageResult<>(BpmModelConvert.INSTANCE.convertList(models, formMap,
                deploymentMap, processDefinitionMap), modelCount);

        // 过滤未部署的 || 禁用的维修表单
        result.getList().removeIf(bpmModelPageItemRespVO -> Objects.isNull(bpmModelPageItemRespVO.getProcessDefinition())
                ||
                bpmModelPageItemRespVO.getProcessDefinition().getSuspensionState() == SuspensionState.SUSPENDED.getStateCode());

        // 返回列表
        List<BpmModelPageItemRespVO> list = new ArrayList<>();
        // <modelId,流程模型对象>
        Map<String, BpmModelPageItemRespVO> modelId_o = result.getList().stream().collect(Collectors.toMap(
                BpmModelPageItemRespVO::getId, o -> o, (o1, o2) -> o2));
        for (TreeNodeBindDO treeNodeBindDO : treeNodeBindDOS) {
            // 查找规则所用流程模型
            BpmModelPageItemRespVO source = modelId_o.get(treeNodeBindDO.getModelId());
            // 未找到或者因未启用而过滤流程模型  跳过
            if (Objects.isNull(source)){
                continue;
            }
            BpmModelPageItemRespVO target = new BpmModelPageItemRespVO();
            BeanUtils.copyProperties(source,target);
            target.setTreeNodeBindId(treeNodeBindDO.getId());
            // 重新赋值规则名与关联设备
            target.setName(treeNodeBindDO.getName());
            List<TreeNodeBindModuleRelationDO> eqps = treeNodeBindModuleRelationMapper.selectList(
                    new TreeNodeBindModuleRelationExportReqVO().setTreeNodeBindId(treeNodeBindDO.getId()).setFlowKey(target.getKey()));
            List<BpmModelModuleRelationRespVO> eqpRespVOs = BpmModelModuleRelationConvert.INSTANCE.convertBindList(eqps);
            target.setEqps(eqpRespVOs);
            target.setFormPermission(null);
            list.add(target);
        }
        return list;
    }

    //    @Override
//    public List<ProcessDefinition> getDefinitions(Long eqpId, Long treeId) {
//        ModelQuery modelQuery = repositoryService.createModelQuery();
//
//        modelQuery.modelCategory(treeId.toString());
//
//        // 执行查询
//        List<Model> models = modelQuery.orderByCreateTime().desc().list();
//
//
//        // 获得 Deployment Map
//        Set<String> deploymentIds = new HashSet<>();
//
//        Set<String> flowKeys = new HashSet<>();
//        models.forEach(model -> CollectionUtils.addIfNotNull(flowKeys, model.getKey()));
//
//        models.forEach(model -> {
//            BpmModelModuleRelationExportReqVO relationDO = new BpmModelModuleRelationExportReqVO();
//            relationDO.setFlowKey(model.getKey());
//            relationDO.setEqpId(eqpId);
//            List<BpmModelModuleRelationDO> eqps =
//                    bpmModelModuleRelationMapper.selectList(relationDO);
//            if (eqps != null && !eqps.isEmpty()) {
//                deploymentIds.add(model.getDeploymentId());
//            }
//        });
//
//
//        // 获得 ProcessDefinition Map
//        List<ProcessDefinition> processDefinitions = processDefinitionService.getProcessDefinitionListByDeploymentIds(deploymentIds);
//        return processDefinitions;
//    }

    @Override
    public List<ProcessDefinition> getDefinitions(Long eqpId, Long treeId) {
        List<TreeNodeBindModuleRelationDO> relations =
                treeNodeBindModuleRelationMapper.selectEqpTreeList(eqpId, treeId);

        // 获得 Deployment Map
        Set<String> deploymentIds = new HashSet<>();

        relations.forEach(relation -> {

            ModelQuery modelQuery = repositoryService.createModelQuery();

            modelQuery.modelKey(relation.getFlowKey());

            // 执行查询
            List<Model> models = modelQuery.orderByCreateTime().desc().list();


//        Set<String> flowKeys = new HashSet<>();
//        models.forEach(model -> CollectionUtils.addIfNotNull(flowKeys, model.getKey()));

            models.forEach(model -> {
//                BpmModelModuleRelationExportReqVO relationDO = new BpmModelModuleRelationExportReqVO();
//                relationDO.setFlowKey(model.getKey());
//                relationDO.setEqpId(eqpId);
//            List<BpmModelModuleRelationDO> eqps =
//                    bpmModelModuleRelationMapper.selectList(relationDO);
//            if (eqps != null && !eqps.isEmpty()) {
                deploymentIds.add(model.getDeploymentId());
//            }
            });

        });


        // 获得 ProcessDefinition Map
        List<ProcessDefinition> processDefinitions = processDefinitionService.getProcessDefinitionListByDeploymentIds(deploymentIds);
        return processDefinitions;
    }

    @Override
    public List<Model> getByProcessTreeId(Long treeId) {
        ModelQuery modelQuery = repositoryService.createModelQuery();

        modelQuery.modelCategory(treeId.toString());

        // 执行查询
        List<Model> models = modelQuery.orderByCreateTime().desc().list();

        return models;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createModel(@Valid BpmModelCreateReqVO createReqVO, String bpmnXml) {
        checkKeyNCName(createReqVO.getKey());
        // 校验流程标识已经存在
        Model keyModel = getModelByKey(createReqVO.getKey());
        if (keyModel != null) {
            throw exception(MODEL_KEY_EXISTS, createReqVO.getKey());
        }

        List<BpmModelModuleRelationDO> relationDOS = new ArrayList<>();

//        // 删除该流程与设备的所有绑定 再添加关联
//        cleanModelModuleRelationByFlowKey(createReqVO.getKey());
//
//        createReqVO.getEqpIds().forEach(eqpId -> {
////            cleanModelModuleRelation(createReqVO.getProcessTreeId(), eqpId);
//            EqpDO eqp = eqpMapper.selectOne("id", eqpId);
//            if (Objects.isNull(eqp)) {
//                return;
//            }
//            BpmModelModuleRelationDO relation = new BpmModelModuleRelationDO();
//            relation.setFlowKey(createReqVO.getKey());
//            relation.setProcessTreeId(createReqVO.getProcessTreeId());
//            relation.setEqpId(eqpId);
//            relation.setEqpName(eqp.getEqpName());
//            relationDOS.add(relation);
//        });

//        bpmModelModuleRelationMapper.insertBatch(relationDOS);
        // 创建流程定义
        Model model = repositoryService.newModel();
        BpmModelConvert.INSTANCE.copy(model, createReqVO);
        model.setCategory(String.valueOf(createReqVO.getProcessTreeId()));
        // 保存流程定义
        repositoryService.saveModel(model);
        // 保存 BPMN XML
        saveModelBpmnXml(model, bpmnXml);
        return model.getId();
    }

    public Model getModelByKey(String key) {
        return repositoryService.createModelQuery().modelKey(key).singleResult();
    }

    @Override
    public Model getModelById(String id) {
        return repositoryService.createModelQuery().modelId(id).singleResult();
    }

    @Override
    public BpmModelPageItemRespVO getItemModel(String id,Long processTreeId) {

        Model model = repositoryService.getModel(id);
        if (model == null) {
            return null;
        }

        BpmModelPageItemRespVO bpmModelPageItemRespVO = BpmModelConvert.INSTANCE.convertItem(model);

        BpmModelModuleRelationExportReqVO relationDO = new BpmModelModuleRelationExportReqVO();
        relationDO.setFlowKey(model.getKey());


        List<TreeNodeBindModuleRelationDO> eqps =
                treeNodeBindModuleRelationMapper.selectList(new TreeNodeBindModuleRelationExportReqVO().setFlowKey(model.getKey()));
        eqps.sort(Comparator.comparing(TreeNodeBindModuleRelationDO::getEqpName));
//        List<BpmModelModuleRelationDO> eqps =
//                bpmModelModuleRelationMapper.selectList(relationDO);
//        List<BpmModelModuleRelationRespVO> eqpRespVOs = BpmModelModuleRelationConvert.INSTANCE.convertList(eqps);
        List<BpmModelModuleRelationRespVO> eqpRespVOs =
                BpmModelModuleRelationConvert.INSTANCE.convertBindList(eqps);
        BpmProcessTreeDO bpmProcessTreeDO = bpmProcessTreeMapper.selectById(processTreeId);
        if (Objects.nonNull(bpmProcessTreeDO) && "开炉点检".equals(bpmProcessTreeDO.getName())){
            // 添加下一次开炉点检时间属性
            for (BpmModelModuleRelationRespVO eqpRespVO : eqpRespVOs) {
                LocalDateTime nextCheckTime = bpmDeviceCheckMapper.selectLastLimitOne(eqpRespVO.getEqpId());
                eqpRespVO.setNextCheckTime(nextCheckTime);
            }
        }
        bpmModelPageItemRespVO.setEqps(eqpRespVOs);

        return bpmModelPageItemRespVO;

    }


    @Override
    public BpmModelRespVO getModel(String id) {
        Model model = repositoryService.getModel(id);
        if (model == null) {
            return null;
        }

        BpmModelRespVO modelRespVO = BpmModelConvert.INSTANCE.convert(model);


        BpmModelModuleRelationExportReqVO relationDO = new BpmModelModuleRelationExportReqVO();
        relationDO.setFlowKey(model.getKey());
        List<TreeNodeBindModuleRelationDO> eqps = treeNodeBindModuleRelationMapper.selectList(
                new TreeNodeBindModuleRelationExportReqVO().setFlowKey(model.getKey()));
//        List<BpmModelModuleRelationDO> eqps =
//                bpmModelModuleRelationMapper.selectList(relationDO);
        modelRespVO.setEqpIds(eqps.stream().map(TreeNodeBindModuleRelationDO::getEqpId).collect(Collectors.toSet()));

        // 拼接 bpmn XML
        byte[] bpmnBytes = repositoryService.getModelEditorSource(id);
        modelRespVO.setBpmnXml(StrUtil.utf8Str(bpmnBytes));
        return modelRespVO;
    }

//    private void cleanModelModuleRelation(Long processTreeId, Long eqpId) {
//        BpmModelModuleRelationDO relationDO = new BpmModelModuleRelationDO();
//        relationDO.setProcessTreeId(processTreeId);
//        relationDO.setEqpId(eqpId);
//        bpmModelModuleRelationMapper.deleteByModel(relationDO);
//    }

//    /**
//     * 根据流程分组id跟流程key删除关联
//     *
//     * @param flowKey
//     */
//    private void cleanModelModuleRelationByFlowKey(String flowKey) {
//        BpmModelModuleRelationDO relationDO = new BpmModelModuleRelationDO();
//        relationDO.setFlowKey(flowKey);
//        bpmModelModuleRelationMapper.deleteByModel(relationDO);
//    }

    @Override
    @Transactional(rollbackFor = Exception.class) // 因为进行多个操作，所以开启事务
    public void updateModel(@Valid BpmModelUpdateReqVO updateReqVO) {
        // 校验流程模型存在
        Model model = repositoryService.getModel(updateReqVO.getId());
        if (model == null) {
            throw exception(MODEL_NOT_EXISTS);
        }

//        cleanModelModuleRelation(updateReqVO.getProcessTreeId(), model.getKey());

//        List<BpmModelModuleRelationDO> relationDOS = new ArrayList<>();
//        // 删除该流程与设备的所有绑定 再添加关联
//        cleanModelModuleRelationByFlowKey(updateReqVO.getKey());
//        updateReqVO.getEqpIds().forEach(eqpId -> {
////            cleanModelModuleRelation(updateReqVO.getProcessTreeId(), eqpId);
//            EqpDO eqp = eqpMapper.selectOne("id", eqpId);
//            if (Objects.isNull(eqp)) {
//                return;
//            }
//            BpmModelModuleRelationDO relation = new BpmModelModuleRelationDO();
//            relation.setFlowKey(model.getKey());
//            relation.setProcessTreeId(updateReqVO.getProcessTreeId());
//            relation.setEqpId(eqpId);
//            relation.setEqpName(eqp.getEqpName());
//            relationDOS.add(relation);
//        });
//
//        bpmModelModuleRelationMapper.insertBatch(relationDOS);

        // 修改流程定义
        BpmModelConvert.INSTANCE.copy(model, updateReqVO);
        // 更新模型
        repositoryService.saveModel(model);
        // 更新 BPMN XML
        saveModelBpmnXml(model, updateReqVO.getBpmnXml());
    }

    @Transactional(rollbackFor = Exception.class) // 因为进行多个操作，所以开启事务
    public String updateModelForBatch(BpmModelUpdateReqVO updateReqVO) {
        try {
            updateModel(updateReqVO);
        } catch (Exception e) {
            // 手动让事务进行回滚
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return e.getMessage();
        }
        return "";
    }


    @Override
    @Transactional(rollbackFor = Exception.class) // 因为进行多个操作，所以开启事务
    public void deployModel(String id) {
        // 1.1 校验流程模型存在
        Model model = repositoryService.getModel(id);
        if (ObjectUtils.isEmpty(model)) {
            throw exception(MODEL_NOT_EXISTS);
        }
        ProcessDefinition oldDefinition = processDefinitionService.getProcessDefinitionByDeploymentId(model.getDeploymentId());
        // 未激活 发布失败
        if (Objects.nonNull(oldDefinition) && oldDefinition.isSuspended()){
            throw exception(MODEL_SUSPENDED,model.getName());
        }
        // 1.2 校验流程图
        // TODO PMS：校验流程图的有效性；例如说，是否有开始的元素，是否有结束的元素；
        byte[] bpmnBytes = repositoryService.getModelEditorSource(model.getId());
        if (bpmnBytes == null) {
            throw exception(MODEL_NOT_EXISTS);
        }
        // 1.3 校验表单已配
        BpmFormDO form = checkFormConfig(model.getMetaInfo());
        // 1.4 校验任务分配规则已配置
        taskAssignRuleService.checkTaskAssignRuleAllConfig(id);

        // 1.5 校验模型是否发生修改。如果未修改，则不允许创建
        BpmProcessDefinitionCreateReqDTO definitionCreateReqDTO =
                BpmModelConvert.INSTANCE.convert2(model, form).setBpmnBytes(bpmnBytes).setBpmProcessTreeId(Long.valueOf(model.getCategory()));
        if (processDefinitionService.isProcessDefinitionEquals(definitionCreateReqDTO)) { // 流程定义的信息相等
//            ProcessDefinition oldProcessDefinition = processDefinitionService.getProcessDefinitionByDeploymentId(model.getDeploymentId());
//            if (oldProcessDefinition != null && taskAssignRuleService.isTaskAssignRulesEquals(model.getId(), oldProcessDefinition.getId())) {
//                throw exception(MODEL_DEPLOY_FAIL_TASK_INFO_EQUALS);
//            }
        }

        // 2.1 创建流程定义
        String definitionId = processDefinitionService.createProcessDefinition(definitionCreateReqDTO);

        treeNodeBindMapper.updateDefinitionId(id, definitionId);

        // 2.2 将老的流程定义进行挂起。也就是说，只有最新部署的流程定义，才可以发起任务。
        updateProcessDefinitionSuspended(model.getDeploymentId());


        // 2.3 更新 model 的 deploymentId，进行关联
        ProcessDefinition definition = processDefinitionService.getProcessDefinition(definitionId);
        model.setDeploymentId(definition.getDeploymentId());
        repositoryService.saveModel(model);

        // 2.4 复制任务分配规则
        taskAssignRuleService.copyTaskAssignRules(id, definition.getId());
    }

    /**
     * （没有事务的方法不能调用有事务的方法 事务会失效）
     *
     * @param id
     * @return
     */
    @Transactional(rollbackFor = Exception.class) // 因为进行多个操作，所以开启事务
    public String deployModelForBatch(String id) {
        try {
            deployModel(id);
        } catch (Exception e) {
            // 手动让事务进行回滚
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return e.getMessage();
        }
        return "";
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteModel(String id) {
        // 校验流程模型存在
        Model model = repositoryService.getModel(id);
        if (model == null) {
            throw exception(MODEL_NOT_EXISTS);
        }
        // 执行删除
        repositoryService.deleteModel(id);
        // 禁用流程定义
        updateProcessDefinitionSuspended(model.getDeploymentId());
    }

    @Override
    public void updateModelState(String id, Integer state) {
        // 校验流程模型存在
        Model model = repositoryService.getModel(id);
        if (model == null) {
            throw exception(MODEL_NOT_EXISTS);
        }
        // 校验流程定义存在
        ProcessDefinition definition = processDefinitionService.getProcessDefinitionByDeploymentId(model.getDeploymentId());
        if (definition == null) {
            throw exception(PROCESS_DEFINITION_NOT_EXISTS);
        }

        // 更新状态
        processDefinitionService.updateProcessDefinitionState(definition.getId(), state);
    }

    @Override
    public BpmnModel getBpmnModel(String id) {
        byte[] bpmnBytes = repositoryService.getModelEditorSource(id);
        if (ArrayUtil.isEmpty(bpmnBytes)) {
            return null;
        }
        BpmnXMLConverter converter = new BpmnXMLConverter();
        return converter.convertToBpmnModel(new BytesStreamSource(bpmnBytes), true, true);
    }

    @Override
    public BpmnModel getBpmnModelByDefinitionId(String processDefinitionId) {
        return repositoryService.getBpmnModel(processDefinitionId);
    }

    private void checkKeyNCName(String key) {
        if (!ValidationUtils.isXmlNCName(key)) {
            throw exception(MODEL_KEY_VALID);
        }
    }

    /**
     * 校验流程表单已配置
     *
     * @param metaInfoStr 流程模型 metaInfo 字段
     * @return 流程表单
     */
    private BpmFormDO checkFormConfig(String metaInfoStr) {
        BpmModelMetaInfoRespDTO metaInfo = JsonUtils.parseObject(metaInfoStr, BpmModelMetaInfoRespDTO.class);
        if (metaInfo == null || metaInfo.getFormType() == null) {
            throw exception(MODEL_DEPLOY_FAIL_FORM_NOT_CONFIG);
        }
        // 校验表单存在
        if (Objects.equals(metaInfo.getFormType(), BpmModelFormTypeEnum.NORMAL.getType())) {
            BpmFormDO form = bpmFormService.getForm(metaInfo.getFormId());
            if (form == null) {
                throw exception(FORM_NOT_EXISTS);
            }
            return form;
        }
        return null;
    }

    private void saveModelBpmnXml(Model model, String bpmnXml) {
        if (StrUtil.isEmpty(bpmnXml)) {
            return;
        }
        repositoryService.addModelEditorSource(model.getId(), StrUtil.utf8Bytes(bpmnXml));
    }

    /**
     * 挂起 deploymentId 对应的流程定义。 这里一个deploymentId 只关联一个流程定义
     *
     * @param deploymentId 流程发布Id.
     */
    private void updateProcessDefinitionSuspended(String deploymentId) {
        if (StrUtil.isEmpty(deploymentId)) {
            return;
        }
        ProcessDefinition oldDefinition = processDefinitionService.getProcessDefinitionByDeploymentId(deploymentId);
        if (oldDefinition == null) {
            return;
        }
        processDefinitionService.updateProcessDefinitionState(oldDefinition.getId(), SuspensionState.SUSPENDED.getStateCode());
    }

    @Override
    @Transactional
    public BpmModelBatchUpdateRespVO batchUpdateModel(List<BpmModelUpdateReqVO> modelList) {
        // 更新总数
        Integer total = modelList.size();
        // 失败数
        Integer fail = 0;
        // 成功数
        Integer success = 0;
        List<BpmModelBatchUpdateRespVO.Item> items = new ArrayList<>();
        for (BpmModelUpdateReqVO bpmModelUpdateReqVO : modelList) {
            BpmModelBatchUpdateRespVO.Item item = new BpmModelBatchUpdateRespVO.Item();
            item.setName(bpmModelUpdateReqVO.getName());
            item.setProcessInstanceId(bpmModelUpdateReqVO.getId());
            // 更新模型
            String resultMessage = updateModelForBatch(bpmModelUpdateReqVO);
            // 不为空代表有报错message
            if (StrUtil.isNotBlank(resultMessage)) {
                fail++;
                // 失败原因
                item.setFailReason(resultMessage);
                items.add(item);
            } else {
                success++;
            }
        }
        return new BpmModelBatchUpdateRespVO(total, fail, success, items);
    }

    /**
     * 批量发布 catch中回滚  （没有事务的方法不能调用有事务的方法 事务会失效）
     *
     * @param modelList
     * @return
     */
    @Override
    @Transactional
    public BpmModelBatchUpdateRespVO batchDeployModel(List<BpmModelUpdateReqVO> modelList) {
        // 更新总数
        Integer total = modelList.size();
        // 失败数
        Integer fail = 0;
        // 成功数
        Integer success = 0;
        List<BpmModelBatchUpdateRespVO.Item> items = new ArrayList<>();
        for (BpmModelUpdateReqVO bpmModelUpdateReqVO : modelList) {
            BpmModelBatchUpdateRespVO.Item item = new BpmModelBatchUpdateRespVO.Item();
            item.setName(bpmModelUpdateReqVO.getName());
            item.setProcessInstanceId(bpmModelUpdateReqVO.getId());
            // 发布模型 是否成功
            String resultMessage = deployModelForBatch(bpmModelUpdateReqVO.getId());
            // 不为空代表有报错message
            if (StrUtil.isNotBlank(resultMessage)) {
                fail++;
                // 失败原因
                item.setFailReason(resultMessage);
                items.add(item);
            } else {
                success++;
            }
        }
        return new BpmModelBatchUpdateRespVO(total, fail, success, items);
    }


    @Override
    public PageResult<BpmModelPageItemRespVO> getModelAppList(BpmModelPageReqVO pageVO) {
        List<TreeNodeBindDO> treeNodeBindDOS =
                treeNodeBindMapper.selectList(new TreeNodeBindExportReqVO().setProcessTreeId(pageVO.getProcessTreeId()));

        ModelQuery modelQuery = repositoryService.createModelQuery();
        if (pageVO.getProcessTreeId() != null) {
            modelQuery.modelCategory(pageVO.getProcessTreeId().toString());
        }
        // 执行查询
        List<Model> models = modelQuery.orderByCreateTime().desc().list();

        // 获得 Form Map
        Set<Long> formIds = CollectionUtils.convertSet(models, model -> {
            BpmModelMetaInfoRespDTO metaInfo = JsonUtils.parseObject(model.getMetaInfo(), BpmModelMetaInfoRespDTO.class);
            return metaInfo != null ? metaInfo.getFormId() : null;
        });
        Map<Long, BpmFormDO> formMap = bpmFormService.getFormMap(formIds);

        // 获得 Deployment Map
        Set<String> deploymentIds = new HashSet<>();
        models.forEach(model -> CollectionUtils.addIfNotNull(deploymentIds, model.getDeploymentId()));
        Map<String, Deployment> deploymentMap = processDefinitionService.getDeploymentMap(deploymentIds);

        Set<String> flowKeys = new HashSet<>();
        models.forEach(model -> CollectionUtils.addIfNotNull(flowKeys, model.getKey()));
//        Map<String, List<BpmModelModuleRelationDO>> flowKeyMap = new HashMap<>();
//        flowKeys.forEach(flowKey -> {
//            BpmModelModuleRelationExportReqVO relationDO = new BpmModelModuleRelationExportReqVO();
//            relationDO.setFlowKey(flowKey);
//            List<BpmModelModuleRelationDO> eqps =
//                    bpmModelModuleRelationMapper.selectList(relationDO);
//            flowKeyMap.put(flowKey, eqps);
//        });


        // 获得 ProcessDefinition Map
        List<ProcessDefinition> processDefinitions = processDefinitionService.getProcessDefinitionListByDeploymentIds(deploymentIds);
        Map<String, ProcessDefinition> processDefinitionMap = convertMap(processDefinitions, ProcessDefinition::getDeploymentId);

        // 拼接结果
        long modelCount = modelQuery.count();
        PageResult<BpmModelPageItemRespVO> result = new PageResult<>(BpmModelConvert.INSTANCE.convertList(models, formMap,
                deploymentMap, processDefinitionMap), modelCount);

        // <表单id，表单json>
        Map<Long, String> formId_formJson = new HashMap<>();
        Iterator<BpmModelPageItemRespVO> iterator = result.getList().iterator();
        while (iterator.hasNext()) {
            BpmModelPageItemRespVO bpmModelPageItemRespVO = iterator.next();
            // 过滤未部署的 || 禁用的维修表单
            if (Objects.isNull(bpmModelPageItemRespVO.getProcessDefinition())
                    ||
                    bpmModelPageItemRespVO.getProcessDefinition().getSuspensionState() == SuspensionState.SUSPENDED.getStateCode()) {
                iterator.remove();
                continue;
            }
            // 表单id
            Long formId = bpmModelPageItemRespVO.getFormId();
            // 存在直接获取
            if (formId_formJson.containsKey(bpmModelPageItemRespVO.getFormId())) {
                bpmModelPageItemRespVO.setFormJson(formId_formJson.get(formId));
            } else {// 不存 在查询
                String formJson = bpmFormMapper.selectFormJsonById(formId);
                bpmModelPageItemRespVO.setFormJson(formJson);
                formId_formJson.put(formId, formJson);
            }
        }

        // 返回列表
        List<BpmModelPageItemRespVO> list = new ArrayList<>();
        // <modelId,流程模型对象>
        Map<String, BpmModelPageItemRespVO> modelId_o = result.getList().stream().collect(Collectors.toMap(
                BpmModelPageItemRespVO::getId, o -> o, (o1, o2) -> o2));
        for (TreeNodeBindDO treeNodeBindDO : treeNodeBindDOS) {
            // 查找规则所用流程模型
            BpmModelPageItemRespVO source = modelId_o.get(treeNodeBindDO.getModelId());
            // 未找到或者因未启用而过滤流程模型  跳过
            if (Objects.isNull(source)){
                continue;
            }
            BpmModelPageItemRespVO target = new BpmModelPageItemRespVO();
            BeanUtils.copyProperties(source,target);
            target.setTreeNodeBindId(treeNodeBindDO.getId());
            // 重新赋值规则名与关联设备
            target.setName(treeNodeBindDO.getName());
            List<TreeNodeBindModuleRelationDO> eqps = treeNodeBindModuleRelationMapper.selectList(
                    new TreeNodeBindModuleRelationExportReqVO().setTreeNodeBindId(treeNodeBindDO.getId()).setFlowKey(target.getKey()));
            List<BpmModelModuleRelationRespVO> eqpRespVOs = BpmModelModuleRelationConvert.INSTANCE.convertBindList(eqps);
            target.setEqps(eqpRespVOs);
            list.add(target);
        }
        return new PageResult<>(list, (long) list.size());
    }

    @Override
    public BpmModelPageItemRespVO findByEqpIdAndType(String type, Long eqpId) {
        // 返回值
        BpmModelPageItemRespVO res = null;
        BpmProcessTreeDO treeDO = bpmProcessTreeMapper.selectByName(BpmDeviceRepairServiceImpl.PROCESS_KEY, type);
        if (treeDO == null) {
            throw exception(PROCESS_TREE_NOT_EXISTS);
        }
        BpmModelPageReqVO modelReq = new BpmModelPageReqVO();
        modelReq.setProcessTreeId(treeDO.getId()).setPageSize(100);
        PageResult<BpmModelPageItemRespVO> page = getModelAppList(modelReq);
        a:
        for (BpmModelPageItemRespVO model : page.getList()) {
            for (BpmModelModuleRelationRespVO eqp : model.getEqps()) {
                if (Objects.equals(eqpId, eqp.getEqpId())) {
                    res = model;
                    break a;
                }
            }
        }
        if (Objects.isNull(res)) {
            throw exception(PROCESS_NOT_EXISTS);
        }
        return res;
    }
}
