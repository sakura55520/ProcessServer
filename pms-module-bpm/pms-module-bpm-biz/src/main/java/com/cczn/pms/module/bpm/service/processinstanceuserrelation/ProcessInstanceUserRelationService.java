package com.cczn.pms.module.bpm.service.processinstanceuserrelation;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationUpdateReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import com.cczn.pms.module.system.controller.admin.user.vo.user.UserSimpleRespVO;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.validation.Valid;

/**
 * 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过 Service 接口
 *
 * @author 管理员
 */
public interface ProcessInstanceUserRelationService {

    /**
     * 创建流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过
     *
     * @param processInstanceId processInstanceId
     * @param userId            userId
     * @return 编号
     */
    Long createProcessInstanceUserRelation(String processInstanceId,
                                           Long userId);

    void createMany(String processInstanceId, Set<Long> userIds);

    /**
     * 更新流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过
     *
     * @param updateReqVO 更新信息
     */
    void updateProcessInstanceUserRelation(@Valid ProcessInstanceUserRelationUpdateReqVO updateReqVO);

    /**
     * 删除流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过
     *
     * @param id 编号
     */
    void deleteProcessInstanceUserRelation(Long id);

    /**
     * 获得流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过
     *
     * @param id 编号
     * @return 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过
     */
    ProcessInstanceUserRelationDO getProcessInstanceUserRelation(Long id);

    /**
     * 获得流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过列表
     *
     * @param ids 编号
     * @return 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过列表
     */
    List<ProcessInstanceUserRelationDO> getProcessInstanceUserRelationList(Collection<Long> ids);

    /**
     * 获得流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过分页
     *
     * @param pageReqVO 分页查询
     * @return 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过分页
     */
    PageResult<ProcessInstanceUserRelationDO> getProcessInstanceUserRelationPage(ProcessInstanceUserRelationPageReqVO pageReqVO);

    /**
     * 获得流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过列表
     */
    List<ProcessInstanceUserRelationDO> getProcessInstanceUserRelationList(ProcessInstanceUserRelationExportReqVO exportReqVO);

    List<UserSimpleRespVO> getUser(String processInstanceId);
}
