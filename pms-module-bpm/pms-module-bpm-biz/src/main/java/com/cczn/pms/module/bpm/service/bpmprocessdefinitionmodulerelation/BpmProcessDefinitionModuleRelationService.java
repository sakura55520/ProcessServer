package com.cczn.pms.module.bpm.service.bpmprocessdefinitionmodulerelation;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 流程定义 和设备（腔室）关联 Service 接口
 *
 * @author 管理员
 */
public interface BpmProcessDefinitionModuleRelationService {

    /**
     * 创建流程定义 和设备（腔室）关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProcessDefinitionModuleRelation(@Valid BpmProcessDefinitionModuleRelationCreateReqVO createReqVO);

    /**
     * 更新流程定义 和设备（腔室）关联
     *
     * @param updateReqVO 更新信息
     */
    void updateProcessDefinitionModuleRelation(@Valid BpmProcessDefinitionModuleRelationUpdateReqVO updateReqVO);

    /**
     * 删除流程定义 和设备（腔室）关联
     *
     * @param id 编号
     */
    void deleteProcessDefinitionModuleRelation(Long id);

    /**
     * 获得流程定义 和设备（腔室）关联
     *
     * @param id 编号
     * @return 流程定义 和设备（腔室）关联
     */
    BpmProcessDefinitionModuleRelationDO getProcessDefinitionModuleRelation(Long id);

    /**
     * 获得流程定义 和设备（腔室）关联列表
     *
     * @param ids 编号
     * @return 流程定义 和设备（腔室）关联列表
     */
    List<BpmProcessDefinitionModuleRelationDO> getProcessDefinitionModuleRelationList(Collection<Long> ids);

    /**
     * 获得流程定义 和设备（腔室）关联分页
     *
     * @param pageReqVO 分页查询
     * @return 流程定义 和设备（腔室）关联分页
     */
    PageResult<BpmProcessDefinitionModuleRelationDO> getProcessDefinitionModuleRelationPage(BpmProcessDefinitionModuleRelationPageReqVO pageReqVO);

    /**
     * 获得流程定义 和设备（腔室）关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 流程定义 和设备（腔室）关联列表
     */
    List<BpmProcessDefinitionModuleRelationDO> getProcessDefinitionModuleRelationList(BpmProcessDefinitionModuleRelationExportReqVO exportReqVO);

}
