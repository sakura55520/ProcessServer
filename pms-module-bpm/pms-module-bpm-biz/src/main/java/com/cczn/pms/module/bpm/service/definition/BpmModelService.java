package com.cczn.pms.module.bpm.service.definition;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.*;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ProcessDefinition;

import java.util.List;
import javax.validation.Valid;

/**
 * Flowable流程模型接口
 *
 * @author yunlongn
 */
public interface BpmModelService {

    /**
     * 获得流程模型分页
     *
     * @param pageVO 分页查询
     * @return 流程模型分页
     */
    PageResult<BpmModelPageItemRespVO> getModelPage(BpmModelPageReqVO pageVO);
    PageResult<BpmModelPageItemRespVO> getModelSimplePage(BpmModelPageReqVO pageVO);

    List<ProcessDefinition> getDefinitions(Long eqpId, Long treeId);

    List<Model> getByProcessTreeId(Long treeId);
    /**
     * 创建流程模型
     *
     * @param modelVO 创建信息
     * @param bpmnXml BPMN XML
     * @return 创建的流程模型的编号
     */
    String createModel(@Valid BpmModelCreateReqVO modelVO, String bpmnXml);

    /**
     * 获得流程模块
     *
     * @param id 编号
     * @return 流程模型
     */
    BpmModelRespVO getModel(String id);

    Model getModelById(String id);

    BpmModelPageItemRespVO getItemModel(String id,Long processTreeId);
    /**
     * 修改流程模型
     *
     * @param updateReqVO 更新信息
     */
    void updateModel(@Valid BpmModelUpdateReqVO updateReqVO);

    /**
     * 将流程模型，部署成一个流程定义
     *
     * @param id 编号
     */
    void deployModel(String id);

    /**
     * 删除模型
     *
     * @param id 编号
     */
    void deleteModel(String id);

    /**
     * 修改模型的状态，实际更新的部署的流程定义的状态
     *
     * @param id    编号
     * @param state 状态
     */
    void updateModelState(String id, Integer state);

    /**
     * 获得流程模型编号对应的 BPMN Model
     *
     * @param id 流程模型编号
     * @return BPMN Model
     */
    BpmnModel getBpmnModel(String id);

    /**
     * 获得流程定义编号对应的 BPMN Model
     *
     * @param processDefinitionId 流程定义编号
     * @return BPMN Model
     */
    BpmnModel getBpmnModelByDefinitionId(String processDefinitionId);

    /**
     * 批量修改模型
     * @param modelList
     */
    BpmModelBatchUpdateRespVO batchUpdateModel(List<BpmModelUpdateReqVO> modelList);

    /**
     * 批量发布模型
     * @param modelList
     */
    BpmModelBatchUpdateRespVO batchDeployModel(List<BpmModelUpdateReqVO> modelList);

    /**
     *获得app端除去禁用的模型 数据结构与之前保持一致
     * @param pageVO
     * @return
     */
    PageResult<BpmModelPageItemRespVO> getModelAppList(BpmModelPageReqVO pageVO);

    /**
     * 根据设备id与类型找流程
     * @param type
     * @param eqpId
     * @return
     */
    BpmModelPageItemRespVO findByEqpIdAndType(String type, Long eqpId);


    List<BpmModelPageItemRespVO> simpleList(BpmModelPageReqVO pageVO);
}
