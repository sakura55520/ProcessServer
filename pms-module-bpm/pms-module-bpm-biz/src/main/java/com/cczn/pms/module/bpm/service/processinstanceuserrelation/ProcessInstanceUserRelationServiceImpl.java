package com.cczn.pms.module.bpm.service.processinstanceuserrelation;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationUpdateReqVO;
import com.cczn.pms.module.bpm.convert.processinstanceuserrelation.ProcessInstanceUserRelationConvert;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.processinstanceuserrelation.ProcessInstanceUserRelationMapper;
import com.cczn.pms.module.bpm.service.definition.BpmBindTaskAssignRuleService;
import com.cczn.pms.module.bpm.service.definition.BpmProcessDefinitionService;
import com.cczn.pms.module.bpm.service.task.BpmProcessInstanceService;
import com.cczn.pms.module.system.controller.admin.user.vo.user.UserSimpleRespVO;
import com.cczn.pms.module.system.convert.user.UserConvert;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.service.user.AdminUserService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.PROCESS_INSTANCE_USER_RELATION_NOT_EXISTS;

/**
 * 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ProcessInstanceUserRelationServiceImpl implements ProcessInstanceUserRelationService {

    @Resource
    private ProcessInstanceUserRelationMapper processInstanceUserRelationMapper;

    @Resource
    private BpmProcessDefinitionService processDefinitionService;

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Resource
    private BpmBindTaskAssignRuleService bpmTaskAssignRuleService;

    @Resource
    private AdminUserService userService;

    @Override
    public Long createProcessInstanceUserRelation(String processInstanceId,
                                                  Long userId) {
        // 插入
        ProcessInstanceUserRelationDO processInstanceUserRelation =
                new ProcessInstanceUserRelationDO().setUserId(userId).setProcessInstanceId(processInstanceId);
        processInstanceUserRelationMapper.insert(processInstanceUserRelation);
        // 返回
        return processInstanceUserRelation.getId();
    }

    @Override
    @DataPermission(enable = false) // 避免获取不到用户信息
    public void createMany(String processInstanceId, Set<Long> userIds) {
        List<ProcessInstanceUserRelationDO> relationDOS = new ArrayList<>();
        userIds.forEach(userId -> {
            ProcessInstanceUserRelationDO processInstanceUserRelation =
                    new ProcessInstanceUserRelationDO().setUserId(userId).setProcessInstanceId(processInstanceId);
            // 获取用户信息
            AdminUserDO user = userService.getUser(userId);
            // 设置部门
            if (Objects.nonNull(user)) {
                processInstanceUserRelation.setDeptId(user.getDeptId());
            }
            relationDOS.add(processInstanceUserRelation);
        });
        processInstanceUserRelationMapper.insertBatch(relationDOS);
    }


    @Override
    public void updateProcessInstanceUserRelation(ProcessInstanceUserRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateProcessInstanceUserRelationExists(updateReqVO.getId());
        // 更新
        ProcessInstanceUserRelationDO updateObj = ProcessInstanceUserRelationConvert.INSTANCE.convert(updateReqVO);
        processInstanceUserRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteProcessInstanceUserRelation(Long id) {
        // 校验存在
        validateProcessInstanceUserRelationExists(id);
        // 删除
        processInstanceUserRelationMapper.deleteById(id);
    }

    private void validateProcessInstanceUserRelationExists(Long id) {
        if (processInstanceUserRelationMapper.selectById(id) == null) {
            throw exception(PROCESS_INSTANCE_USER_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public ProcessInstanceUserRelationDO getProcessInstanceUserRelation(Long id) {
        return processInstanceUserRelationMapper.selectById(id);
    }

    @Override
    public List<ProcessInstanceUserRelationDO> getProcessInstanceUserRelationList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return processInstanceUserRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProcessInstanceUserRelationDO> getProcessInstanceUserRelationPage(ProcessInstanceUserRelationPageReqVO pageReqVO) {
        return processInstanceUserRelationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProcessInstanceUserRelationDO> getProcessInstanceUserRelationList(ProcessInstanceUserRelationExportReqVO exportReqVO) {
        return processInstanceUserRelationMapper.selectList(exportReqVO);
    }

    @Override
    @DataPermission(enable = false) // 避免获取不到用户信息
    public List<UserSimpleRespVO> getUser(String processInstanceId) {
        ProcessInstanceUserRelationExportReqVO req = new ProcessInstanceUserRelationExportReqVO().setProcessInstanceId(processInstanceId);
        List<Long> collect = getProcessInstanceUserRelationList(req).stream().map(ProcessInstanceUserRelationDO::getUserId).collect(Collectors.toList());
        if (CollUtil.isEmpty(collect)){
            return Collections.emptyList();
        }
        List<AdminUserDO> userList = userService.getUserList(collect);
        return UserConvert.INSTANCE.convertList04(userList);
    }
}
