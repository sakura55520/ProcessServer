package com.cczn.pms.module.bpm.service.otherprocess;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.tenant.core.aop.TenantIgnore;
import com.cczn.pms.module.bpm.api.task.BpmProcessInstanceApi;
import com.cczn.pms.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.cczn.pms.module.bpm.controller.admin.otherprocess.vo.*;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.convert.otherprocess.OtherProcessConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.dataobject.otherprocess.OtherProcessDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmTaskExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
import com.cczn.pms.module.bpm.dal.mysql.otherprocess.OtherProcessMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmTaskExtMapper;
import com.cczn.pms.module.bpm.dal.mysql.tasktimeconsume.TaskTimeConsumeMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceDeleteReasonEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceResultEnum;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilService;
import com.cczn.pms.module.bpm.service.definition.BpmModelService;
import com.cczn.pms.module.bpm.service.processinstanceuserrelation.ProcessInstanceUserRelationService;
import com.cczn.pms.module.bpm.service.task.BpmProcessInstanceService;
import com.cczn.pms.module.bpm.service.task.BpmTaskService;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpExportReqVo;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleDO;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleMenuDO;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.permission.RoleMenuMapper;
import com.cczn.pms.module.system.dal.mysql.user.AdminUserMapper;
import com.cczn.pms.module.system.enums.permission.RoleCodeEnum;
import com.cczn.pms.module.system.service.permission.RoleService;
import org.flowable.engine.TaskService;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskQuery;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.framework.common.util.collection.CollectionUtils.convertSet;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;
import static com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum.已接单;
import static com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum.未接单;

/**
 * 其他流程 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class OtherProcessServiceImpl implements OtherProcessService {

    /**
     * other 对应的流程定义 KEY
     */
    public static final String PROCESS_KEY = "process_other_type";

    @Resource
    private OtherProcessMapper otherProcessMapper;

    @Resource
    private BpmProcessTreeMapper bpmProcessTreeMapper;

    @Resource
    private BpmModelService bpmModelService;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    @Resource
    private BpmUtilService bpmUtilService;


    @Resource
    private ProcessInstanceUserRelationService processInstanceUserRelationService;

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Resource
    private BpmTaskService bpmTaskService;

    @Resource
    private AdminUserMapper adminUserMapper;

    @Resource
    private TaskService taskService;

    @Resource
    private TaskTimeConsumeMapper taskTimeConsumeMapper;

    @Resource
    private RoleService roleService;

    @Resource
    private RoleMenuMapper roleMenuMapper;

    @Resource
    private BpmTaskExtMapper bpmTaskExtMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @DataPermission(enable = false) // 避免获取不到用户信息
    public Long createOtherProcess(Long userId,OtherProcessCreateReqVO createReqVO) {
        // 填充过程树信息
        fillAppOther(userId,createReqVO);

        // 获取 BPM 表单body
        Map<String, Object> processInstanceVariables = JsonUtils.parseObject(createReqVO.getFormData(), HashMap.class);
        String reason = "";
        Long eqpId = null;
        String eqpName = null;
        if (processInstanceVariables.containsKey("EQP")) {
            Object object = processInstanceVariables.get("EQP");
            Long _eqpId = Long.valueOf(object.toString());
            EqpDO eqp = eqpMapper.selectById(_eqpId);
            if (Objects.nonNull(eqp)) {
                reason = eqp.getEqpName() + "的" + createReqVO.getType();
                eqpId = _eqpId;
                eqpName = eqp.getEqpName();
            }
        }else {
            reason = createReqVO.getType();
        }

        if (StrUtil.isBlank(createReqVO.getFlowKey())) {
            throw exception(PROCESS_NOT_EXISTS);
        }


        // 插入 OA 请假单
        OtherProcessDO otherProcessDO =
                OtherProcessConvert.INSTANCE.convert(createReqVO)
                        .setUserId(userId)
                        .setResult(BpmProcessInstanceResultEnum.PROCESS.getResult())
                        .setBpmProcessTreeId(createReqVO.getProcessTreeId())
                        .setReason(reason)
                        .setEqpId(eqpId)
                        .setEqpName(eqpName)
                        .setFlowKey(createReqVO.getFlowKey());
        otherProcessDO.setWrapResult(未接单.getId());
        otherProcessDO.setCreator(String.valueOf(userId));
        otherProcessDO.setUpdater(String.valueOf(userId));
        otherProcessMapper.insert(otherProcessDO);

        String processInstanceId = processInstanceApi.createProcessInstance(userId,
                createReqVO.getTreeNodeBindId(), createReqVO.getProcessTreeId(),
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(createReqVO.getFlowKey()).setVariables(processInstanceVariables).setBusinessKey(String.valueOf(otherProcessDO.getId())));

        Set<Long> userIds = bpmUtilService.getUserIds(processInstanceId);

        processInstanceUserRelationService.createMany(processInstanceId, userIds);

        processInstanceService.addProcessInstanceFormVariables(processInstanceId, processInstanceVariables);

        // 将工作流的编号，更新到 单中
        otherProcessDO.setProcessInstanceId(processInstanceId).setFormData(JsonUtils.toJsonString(processInstanceVariables));


        otherProcessMapper.updateById(otherProcessDO);

        return otherProcessDO.getId();
    }

    @Override
    public void updateOtherProcess(OtherProcessUpdateReqVO updateReqVO) {
        // 校验存在
        validateOtherProcessExists(updateReqVO.getId());
        // 更新
        OtherProcessDO updateObj = OtherProcessConvert.INSTANCE.convert(updateReqVO);
        otherProcessMapper.updateById(updateObj);
    }

    @Override
    public void deleteOtherProcess(Long id,Boolean batchFlag) {
        // 批量删除的话 跳过存在校验
        if (!batchFlag) {
            // 校验存在
            validateOtherProcessExists(id);
        }
        // 删除
        otherProcessMapper.deleteById(id);
    }

    private void validateOtherProcessExists(Long id) {
        if (otherProcessMapper.selectById(id) == null) {
            throw exception(OTHER_PROCESS_NOT_EXISTS);
        }
    }

    @Override
    public OtherProcessDO getOtherProcess(Long id) {
        return otherProcessMapper.selectById(id);
    }

    @Override
    public List<OtherProcessDO> getOtherProcessList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return otherProcessMapper.selectBatchIds(ids);
    }

    @Override
    public List<OtherProcessDO> getOtherProcessList(OtherProcessExportReqVO exportReqVO) {
        return otherProcessMapper.selectList(exportReqVO);
    }

    private void fillAppOther(Long userId, OtherProcessCreateReqVO createReqVO) {
        BpmProcessTreeDO treeDO = bpmProcessTreeMapper.selectById(createReqVO.getProcessTreeId());
        if (treeDO == null) {
            throw exception(PROCESS_TREE_NOT_EXISTS);
        }
        createReqVO.setType(treeDO.getDictValue());
        createReqVO.setProcessTreeId(treeDO.getId());
        createReqVO.setReason("");
        createReqVO.setUserId(userId);
    }

    @Override
    public void updateDirectorByInstanceId(String processInstanceId) {
        List<OtherProcessDO> list = otherProcessMapper.selectByInstance(processInstanceId);
        Map<String, Set<Long>> directorsKeysMap = bpmUtilService.getDirectorsKeys();
        Set<String> directorsKeys = directorsKeysMap.keySet();
        Set<Long> directorIds = new HashSet<>();
        for (OtherProcessDO otherProcessDO : list) {
            List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(processInstanceId);
            for (BpmTaskRespVO task : tasks) {
                // 责任人来源节点
                if (directorsKeys.contains(task.getName()) && BpmProcessInstanceDeleteReasonEnum.isTaskDoneUser(task.getReason())) {
                    Long id = task.getAssigneeUser().getId();
                    // 如果查到责任人信息 && 该节点最新责任人为空
                    if (Objects.nonNull(id) && directorsKeysMap.get(task.getName()).isEmpty()) {
                        // 添加责任人
                        directorsKeysMap.get(task.getName()).add(id);
                    }
                }
            }

            for (Map.Entry<String, Set<Long>> stringListEntry : directorsKeysMap.entrySet()) {
                if (!stringListEntry.getValue().isEmpty()) {
                    directorIds = stringListEntry.getValue();
                }
            }
            if (!directorIds.isEmpty()) {
                //获取用户名数组
                List<String> usernames = adminUserMapper.selectBatchIds(directorIds).stream().map(AdminUserDO::getNickname).collect(Collectors.toList());
                String join = StrUtil.join("/", usernames);
//                otherProcessDO.setDirector(StrUtil.isNotBlank(join) ? join : "暂无");
                otherProcessMapper.update(new LambdaUpdateWrapper<OtherProcessDO>()
                        .eq(OtherProcessDO::getId,otherProcessDO.getId())
                        .set(OtherProcessDO::getDirector,StrUtil.isNotBlank(join) ? join : "暂无"));
            }
//            otherProcessMapper.updateById(otherProcessDO);
        }
    }

    @Override
    public void updateTakeWrapResult(String taskId, String processInstanceId) {
        List<OtherProcessDO> otherProcessDOList = otherProcessMapper.selectByInstance(processInstanceId);
        otherProcessDOList.forEach(otherProcessDO->{
            if (已接单.getId().equals(otherProcessDO.getWrapResult())){
                return;
            }
            TaskQuery taskQuery = taskService.createTaskQuery().taskId(taskId);
            List<? extends Task> tasks = taskQuery.list();
            Set<String> jiedanKeys = bpmUtilService.getJiedanKeys();
            tasks.forEach(task -> {
                if (jiedanKeys.contains(task.getName())) {
//                    otherProcessDO.setWrapResult(已接单.getId());
//                    otherProcessMapper.updateById(otherProcessDO);
                    otherProcessMapper.update(new LambdaUpdateWrapper<OtherProcessDO>()
                            .eq(OtherProcessDO::getId,otherProcessDO.getId())
                            .set(OtherProcessDO::getWrapResult,已接单.getId()));
                }
            });
        });
    }

    @Override
    public void assignTakeWrapResult(TaskEntity entity) {
        List<OtherProcessDO> otherProcessDOList = otherProcessMapper.selectByInstance(entity.getProcessInstanceId());
        if (otherProcessDOList == null || otherProcessDOList.size() == 0) {
            return;
        }
        // 如果将要指派的任务 不是接单的节点 就是在处理中 wrapResult为1
        if (!bpmUtilService.getJiedanKeys().contains(entity.getName())) {
            otherProcessDOList.forEach(otherProcessDO -> {
//                otherProcessDO.setWrapResult(已接单.getId());
//                otherProcessMapper.updateById(otherProcessDO);
                otherProcessMapper.update(new LambdaUpdateWrapper<OtherProcessDO>()
                        .eq(OtherProcessDO::getId,otherProcessDO.getId())
                        .set(OtherProcessDO::getWrapResult,已接单.getId()));
            });
        }
    }

    @Override
    public void backTakeWrapResult(String processInstanceId) {
        List<OtherProcessDO> otherProcessDOList = otherProcessMapper.selectByInstance(processInstanceId);
        if (otherProcessDOList == null || otherProcessDOList.size() == 0) {
            return;
        }
        otherProcessDOList.forEach(otherProcessDO -> {
//            otherProcessDO.setWrapResult(未接单.getId());
//            otherProcessMapper.updateById(otherProcessDO);
            otherProcessMapper.update(new LambdaUpdateWrapper<OtherProcessDO>()
                    .eq(OtherProcessDO::getId,otherProcessDO.getId())
                    .set(OtherProcessDO::getWrapResult,未接单.getId()));
        });
    }


    @Override
    public void updateFinishResult(BpmProcessInstanceResultEvent event) {
        List<OtherProcessDO> otherProcessDOList = otherProcessMapper.selectByInstance(event.getId());
        otherProcessDOList.forEach(otherProcessDO -> {
//            otherProcessDO.setResult(event.getResult());
            //拒绝的工单也要设置为已完成
//            if (BpmProcessInstanceResultEnum.APPROVE.getResult().equals(event.getResult())) {
//            otherProcessDO.setWrapResult(BpmPmsWrapperEnum.已完成.getId());
//            otherProcessDO.setEndTime(LocalDateTime.now());
//            }
            otherProcessMapper.updateById(otherProcessDO);
            otherProcessMapper.update(new LambdaUpdateWrapper<OtherProcessDO>()
                    .eq(OtherProcessDO::getId,otherProcessDO.getId())
                    .set(OtherProcessDO::getResult,event.getResult())
                    .set(OtherProcessDO::getWrapResult,BpmPmsWrapperEnum.已完成.getId())
                    .set(OtherProcessDO::getEndTime,LocalDateTime.now()));
        });
    }

    @Override
    @TenantIgnore
    public void insertTaskTimeCost(String processInstanceId) {
        List<OtherProcessDO> list = otherProcessMapper.selectByInstance(processInstanceId);
        for (OtherProcessDO otherProcessDO : list) {
            List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(processInstanceId);
            List<TaskTimeConsumeDO> insertList = new ArrayList<>();
            for (BpmTaskRespVO task : tasks) {
                if (BpmProcessInstanceDeleteReasonEnum.isTaskDoneUser(task.getReason())
                        && Objects.nonNull(task.getEndTime())) {
                    TaskTimeConsumeDO taskTimeConsumeDO = new TaskTimeConsumeDO();
                    taskTimeConsumeDO.setRelationId(otherProcessDO.getId());
                    taskTimeConsumeDO.setType(otherProcessDO.getType());
                    taskTimeConsumeDO.setProcessInstanceId(otherProcessDO.getProcessInstanceId());
                    if (Objects.nonNull(task.getAssigneeUser())) {
                        taskTimeConsumeDO.setUserId(task.getAssigneeUser().getId());
                    }
                    taskTimeConsumeDO.setTaskName(task.getName());
                    taskTimeConsumeDO.setEndTime(task.getEndTime());
                    taskTimeConsumeDO.setCreateTime(task.getCreateTime());
                    if (Objects.nonNull(task.getCreateTime()) && Objects.nonNull(task.getEndTime())) {
                        Duration between = LocalDateTimeUtil.between(task.getCreateTime(), task.getEndTime());
                        taskTimeConsumeDO.setCostMinute(Convert.toInt(between.toMinutes()));
                    }
                    insertList.add(taskTimeConsumeDO);
                }
            }
            taskTimeConsumeMapper.deleteByInstanceId(otherProcessDO.getProcessInstanceId());
            taskTimeConsumeMapper.insertBatch(insertList);
        }
    }


    @Override
    public List<OtherCountVO> getAppOtherMyCount(Long userId, OtherProcessPageReqVO pageVO) {
        List<OtherCountVO> counts = new ArrayList<>();
        Set<Long> treeIds = treeIds(pageVO.getProcessTreeId());
        Arrays.asList(BpmPmsWrapperEnum.values()).forEach(v -> {
            OtherCountVO count = new OtherCountVO();
            count.setId(v.getId());
            count.setDesc(v.getDesc());
            count.setCount(otherProcessMapper.selectCount( v.getId(), treeIds));
            counts.add(count);
        });

        return counts;
    }

    @Override
    public PageResult<OtherRespVO> getOtherPage(Long userId,OtherProcessPageReqVO pageVO) {
        // 根据用户id获取到拥有的角色
        List<RoleDO> rolesFind = roleService.getRolesByUserId(userId);
        // 表单保存权限
        RoleMenuDO roleMenuDO = roleMenuMapper.canUpdateForm(convertSet(rolesFind, RoleDO::getId));
        boolean canUpdateForm = Objects.nonNull(roleMenuDO);
        Set<Long> treeIds = treeIds(pageVO.getProcessTreeId());
        // 工厂下的所有eqpIds
        List<Long> factoryEqpIds = getFactoryEqpIds(pageVO.getFactoryTreeIds());
        // 分页数据
        IPage<OtherProcessDO> page = otherProcessMapper.selectPage(pageVO,factoryEqpIds,treeIds);

        // 是否管理员
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(convertSet(rolesFind, RoleDO::getCode));
        // 允许修改表单标识
        boolean canUpdateFormFlag = isAdmin || canUpdateForm;
        PageResult<OtherRespVO> myPage = getMyPage(userId, page, pageVO);
        myPage.getList().forEach(o -> o.setAdminFlag(canUpdateFormFlag));
        return myPage;
    }

    private PageResult<OtherRespVO> getMyPage(Long userId, IPage<OtherProcessDO> page, OtherProcessPageReqVO pageVO) {
        PageResult<OtherRespVO> deviceCheckPage;

        deviceCheckPage = OtherProcessConvert.INSTANCE.convertPage2(page);

        //基础条件先填充
        deviceCheckPage.getList().forEach(t -> bpmUtilService.fillDefinitionId(t));
        deviceCheckPage.getList().forEach(t -> bpmUtilService.fillTaskUsers(t, t.getProcessInstanceId(), userId));

        deviceCheckPage.getList().forEach(t -> bpmUtilService.fillIssueUser(t, userId));

        return deviceCheckPage;
    }

    private Set<Long> treeIds(Long processTreeId) {
        List<BpmProcessTreeDO> childTreeNodes = bpmProcessTreeMapper.selectParent(processTreeId);
        Set<Long> treeIds = new HashSet<>();
        treeIds.add(processTreeId);
        try {
            treeIds.addAll(childTreeNodes.stream().map(BpmProcessTreeDO::getId).collect(Collectors.toSet()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return treeIds;
    }

    private List<Long> getFactoryEqpIds(List<Long> factoryTreeIds) {
        if (Objects.isNull(factoryTreeIds)) {
            return null;
        }
        List<EqpDO> eqpDOS = eqpMapper.selectEqpList(new EqpExportReqVo().setTreeIds(factoryTreeIds));
        return eqpDOS.stream().map(EqpDO::getId).collect(Collectors.toList());
    }


    @Override
    public Boolean updateDisplay(List<Long> ids, Boolean displayFlag) {
        LambdaUpdateWrapper<OtherProcessDO> updateWrapper = new LambdaUpdateWrapper<>();
        if (CollUtil.isNotEmpty(ids)) {
            updateWrapper.in(OtherProcessDO::getId, ids);
            updateWrapper.set(OtherProcessDO::getDisplayFlag, displayFlag);
            otherProcessMapper.update(updateWrapper);
        }
        return true;
    }

    /**
     * 获取节点耗时
     *
     * @param id
     * @return
     */
    @Override
    @TenantIgnore
    public List<TaskTimeConsumeDO> getTaskTime(Long id) {
        OtherProcessDO otherProcessDO = otherProcessMapper.selectById(id);
        if (Objects.isNull(otherProcessDO)){
            return Collections.emptyList();
        }
        LambdaQueryWrapperX<TaskTimeConsumeDO> wrapper = new LambdaQueryWrapperX<>();
        wrapper.eq(TaskTimeConsumeDO::getRelationId, id);
        wrapper.eq(TaskTimeConsumeDO::getType, otherProcessDO.getType());

        wrapper.orderByDesc(TaskTimeConsumeDO::getId);
        return taskTimeConsumeMapper.selectList(wrapper);
    }

    /**
     * 修改工单时间
     *
     * @return
     */
    @Override
    @Transactional
    @TenantIgnore
    public Boolean updateTime(List<TaskTimeConsumeDO> list) {
        if (CollUtil.isNotEmpty(list)) {

            String processInstanceId = list.get(0).getProcessInstanceId();
            Long relationId = list.get(0).getRelationId();
            // 修改bpm_device_check
            OtherProcessDO otherProcessDO = otherProcessMapper.selectById(relationId);
            otherProcessDO.setCreateTime(list.get(0).getCreateTime());
            otherProcessDO.setEndTime(list.get(list.size() - 1).getEndTime());
            otherProcessDO.setUpdateTimeFlag(true);
            otherProcessMapper.updateById(otherProcessDO);

            // 修改bpm_task_time_consume
            for (TaskTimeConsumeDO task : list) {
                if (Objects.nonNull(task.getCreateTime()) && Objects.nonNull(task.getEndTime())) {

                    Duration between = LocalDateTimeUtil.between(task.getCreateTime(), task.getEndTime());
                    task.setCostMinute(Convert.toInt(between.toMinutes()));
                }
                taskTimeConsumeMapper.updateById(task);
            }

            // 修改 bpm_task_ext
            List<BpmTaskExtDO> bpmTaskExtDOS = bpmTaskExtMapper.selectByProcessInstanceId(processInstanceId);
            for (TaskTimeConsumeDO taskTimeConsumeDO : list) {
                for (BpmTaskExtDO bpmTaskExtDO : bpmTaskExtDOS) {
                    // 如果节点名相同 修改节点名
                    if (StrUtil.equals(taskTimeConsumeDO.getTaskName(), bpmTaskExtDO.getName())) {

                        bpmTaskExtDO.setCreateTime(taskTimeConsumeDO.getCreateTime());
                        bpmTaskExtDO.setEndTime(taskTimeConsumeDO.getEndTime());
                        bpmTaskExtMapper.updateById(bpmTaskExtDO);
                    }
                }
            }
            bpmUtilService.updateFormExt(processInstanceId);

            // 修改 ACT_HI_TASKINST 时长
            for (TaskTimeConsumeDO task : list) {
                if (Objects.nonNull(task.getCreateTime()) && Objects.nonNull(task.getEndTime())) {
                    Duration between = LocalDateTimeUtil.between(task.getCreateTime(), task.getEndTime());
                    otherProcessMapper.updateActHiTaskInst(processInstanceId, task.getTaskName(), task.getCreateTime(),
                            task.getEndTime(), between.toMillis());
                }
            }

        }
        return true;
    }
}
