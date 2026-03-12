package com.cczn.pms.module.bpm.service.maintanenceplan;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.exception.ServerException;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.date.TimeUtils;
import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.module.bpm.api.task.BpmProcessInstanceApi;
import com.cczn.pms.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo.BpmDeviceMaintanenceCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.*;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo.MaintanencePlanBpmInstanceExportReqVO;
import com.cczn.pms.module.bpm.convert.maintanenceplan.MaintanencePlanConvert;
import com.cczn.pms.module.bpm.dal.dataobject.approval.BpmMaintanencePlanApprovalDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanApprovalVO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanEqpDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance.MaintanencePlanBpmInstanceDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanoperate.MaintanencePlanOperateDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;
import com.cczn.pms.module.bpm.dal.mysql.approval.BpmMaintanencePlanApprovalMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplan.MaintanencePlanMapper;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplan.MaintanencePlanRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplanbpminstance.MaintanencePlanBpmInstanceMapper;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplanoperate.MaintanencePlanOperateMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebind.TreeNodeBindMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanWrapperEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceResultEnum;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
import com.cczn.pms.module.bpm.service.bpmprocesstree.BpmProcessTreeService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.bpm.service.definition.BpmModelService;
import com.cczn.pms.module.bpm.service.definition.BpmProcessDefinitionService;
import com.cczn.pms.module.bpm.service.processinstanceuserrelation.ProcessInstanceUserRelationService;
import com.cczn.pms.module.bpm.service.task.BpmProcessInstanceService;
import com.cczn.pms.module.bpm.service.treenodebind.TreeNodeBindService;
import com.cczn.pms.module.system.controller.admin.dict.vo.data.DictDataExportReqVO;
import com.cczn.pms.module.system.dal.dataobject.dict.DictDataDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.service.dict.DictDataService;
import com.cczn.pms.module.system.service.user.AdminUserService;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ProcessDefinition;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;
import static com.cczn.pms.module.bpm.enums.definition.BpmApprovalEnum.待办;
import static com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanApprovalEnum.*;
import static com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanOperateEnum.*;
import static com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanWrapperEnum.*;
import static com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl.getDay;
import static com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl.getMonth;

/**
 * 保养计划 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class MaintanencePlanServiceImpl implements MaintanencePlanService {

    @Resource
    private MaintanencePlanMapper maintanencePlanMapper;

    @Resource
    private MaintanencePlanRelationMapper maintanencePlanRelationMapper;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private MaintanencePlanBpmInstanceMapper maintanencePlanBpmInstanceMapper;

    @Resource
    private BpmProcessTreeMapper bpmProcessTreeMapper;

    @Resource
    private BpmMaintanencePlanApprovalMapper bpmMaintanencePlanApprovalMapper;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    @Resource
    private BpmUtilServiceImpl bpmUtilService;

    @Resource
    private ProcessInstanceUserRelationService processInstanceUserRelationService;

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Resource
    private MaintanencePlanOperateMapper maintanencePlanOperateMapper;

    @Override
    public Long createMaintanencePlan(Long userId,
                                      MaintanencePlanCreateReqVO createReqVO) {
        validType(createReqVO.getType());
        validBelong(createReqVO.getBelong());
        if (createReqVO.getScheduleTime() != null) {
            createReqVO.setScheduleTime(getDay(createReqVO.getScheduleTime()));
        }

        if (createReqVO.getPlanTime() != null) {
            createReqVO.setPlanTime(getMonth(createReqVO.getPlanTime()));
        }

        validPlanBelongTypeCreate(createReqVO);

        // 出现情况 一个月有两个排期时间情况  注释掉
//        if (Objects.nonNull(createReqVO.getScheduleTime())){
//            // 判断该设备当前排期时间是否有保养计划
//            validScheduleTimeCreate(createReqVO.getBelong(),createReqVO.getScheduleTime(),createReqVO.getEqpId(),null);
//        }


        // 插入
        MaintanencePlanDO maintanencePlan = MaintanencePlanConvert.INSTANCE.convert(createReqVO);
        maintanencePlan.setStatus(待审批.getId());
        maintanencePlan.setApprovalStatus(草稿.getId());
        maintanencePlan.setOperateFlag(新增.getId());
        EqpDO eqp = eqpMapper.selectById(createReqVO.getEqpId());
        maintanencePlan.setEqpName(eqp.getEqpName());
        maintanencePlan.setUserId(userId);

        maintanencePlanMapper.insert(maintanencePlan);

        // 新增或修改镜像表数据
        saveOrUpdateMaintanencePlanOperate(maintanencePlan);
        // 返回
        return maintanencePlan.getId();
    }

    /**
     * 新增或修改镜像表数据
     *
     * @param maintanencePlan
     */
    private void saveOrUpdateMaintanencePlanOperate(MaintanencePlanDO maintanencePlan) {
        MaintanencePlanOperateDO find = maintanencePlanOperateMapper.selectByPlanIdAndNullProcessInstanceId(maintanencePlan.getId());
        if (Objects.isNull(find)) {
            find = new MaintanencePlanOperateDO();
        }
        find.setBpmMaintanencePlanId(maintanencePlan.getId());
        find.setEqpName(maintanencePlan.getEqpName());
        find.setEqpId(maintanencePlan.getEqpId());
        find.setOperateFlag(maintanencePlan.getOperateFlag());
        find.setType(maintanencePlan.getType());
        find.setBelong(maintanencePlan.getBelong());
        find.setPlanTime(maintanencePlan.getPlanTime());
        find.setScheduleTime(maintanencePlan.getScheduleTime());
        maintanencePlanOperateMapper.saveOrUpdateBatch(Collections.singletonList(find));
    }

    @Override
    public void updateMaintanencePlan(MaintanencePlanUpdateReqVO updateReqVO) {
        // 校验存在
        MaintanencePlanDO find = validateMaintanencePlanExists(updateReqVO.getId());

        validPlanStatus(updateReqVO.getId(), updateReqVO);

        validType(updateReqVO.getType());
        validBelong(updateReqVO.getBelong());

        validPlanBelongTypeUpdate(updateReqVO);

        // 出现情况 一个月有两个排期时间情况  注释掉
//        if (Objects.nonNull(updateReqVO.getScheduleTime())){
//            validScheduleTimeCreate(updateReqVO.getBelong(),updateReqVO.getScheduleTime(),updateReqVO.getEqpId(),updateReqVO.getId());
//        }

        if (updateReqVO.getScheduleTime() != null) {
            updateReqVO.setScheduleTime(getDay(updateReqVO.getScheduleTime()));
        }

        if (updateReqVO.getPlanTime() != null) {
            updateReqVO.setPlanTime(getMonth(updateReqVO.getPlanTime()));
        }

        // 校验是否只修改了备注
        Boolean same = validSameValue(find, updateReqVO);
        if (same) {
            // 更新备注 直接结束
            find.setComment(updateReqVO.getComment());
            maintanencePlanMapper.updateById(find);
            return;
        }

        // 如果是新增的保养计划 整体修改掉 否则就是生效中的 修改审批状态

        if (Objects.equals(find.getOperateFlag(), 新增.getId())) {
            // 更新整体数据
            find = MaintanencePlanConvert.INSTANCE.convert(updateReqVO);
        } else {
            find.setApprovalStatus(草稿.getId());
            find.setOperateFlag(修改.getId());
            find.setComment(updateReqVO.getComment());
        }
        maintanencePlanMapper.updateById(find);

        // 新增或修改快照表数据
        MaintanencePlanDO convert = MaintanencePlanConvert.INSTANCE.convert(updateReqVO);
        convert.setOperateFlag(find.getOperateFlag());
        saveOrUpdateMaintanencePlanOperate(convert);
    }

    /**
     * 校验是否只修改备注
     *
     * @param find
     * @param updateReqVO
     * @return
     */
    private Boolean validSameValue(MaintanencePlanDO find, MaintanencePlanUpdateReqVO updateReqVO) {
        // 如果这4个值任意一个不相同 false
        if (!Objects.equals(find.getType(), updateReqVO.getType())
                || !Objects.equals(find.getBelong(), updateReqVO.getBelong())
                || !Objects.equals(find.getPlanTime(), updateReqVO.getPlanTime())
                || !Objects.equals(find.getScheduleTime(), updateReqVO.getScheduleTime())) {
            return false;
        }
        return true;
    }

    @Override
    public void deleteMaintanencePlan(Long id) {
        // 校验存在
        MaintanencePlanDO find = validateMaintanencePlanExists(id);
        // 如果是新增的保养计划 直接删除掉
        if (Objects.equals(find.getOperateFlag(), 新增.getId())) {
            // 删除
            maintanencePlanMapper.deleteById(id);
            // 删除关联
            maintanencePlanBpmInstanceMapper.deleteByMaintanencePlanId(id);
            // 删除快照数据
            maintanencePlanOperateMapper.deleteByPlanIdAndInstanceIdIsNull(id);
        } else {
            // 生效中的 更改审批状态
            find.setApprovalStatus(草稿.getId());
            find.setOperateFlag(删除.getId());
            maintanencePlanMapper.updateById(find);
            // 针对的是编辑后删除的情况 没有这步 会导致快照数据变为编辑前的
            fillNewValue(find);
            // 新增或修改快照数据
            saveOrUpdateMaintanencePlanOperate(find);
        }
    }

    private MaintanencePlanDO validateMaintanencePlanExists(Long id) {
        MaintanencePlanDO maintanencePlanDO = maintanencePlanMapper.selectById(id);
        if (maintanencePlanDO == null) {
            throw exception(MAINTANENCE_PLAN_NOT_EXISTS);
        }
        return maintanencePlanDO;
    }

    private void validIdPlanBelong(MaintanencePlanExcelVO row) {
        Long count =
                maintanencePlanMapper.selectIdBelong(row);
        if (count <= 0) {

        } else {
            throw exception(MAINTANENCE_SCHEDULE_TIME_EXISTS);
        }
    }

    private void validPlanBelong(MaintanencePlanExcelVO row) {
        Long count =
                maintanencePlanMapper.selectBelong(row);
        if (count <= 0) {

        } else {
            throw exception(MAINTANENCE_PLAN_BELONG_EXISTS);
        }
    }

    private void validPlanBelongTypeCreate(MaintanencePlanCreateReqVO createReqVO) {
        Long count =
                maintanencePlanMapper.selectBelongTypeCreate(createReqVO);
        if (count <= 0) {

        } else {
            throw exception(MAINTANENCE_SCHEDULE_TIME_EXISTS);
        }
    }

    /**
     * 判断当年当前设备当月是否有计划时间
     *
     * @param belong
     * @param scheduleTime
     * @param eqpId
     * @param id
     */
    // 出现情况 一个月有两个排期时间情况  不使用
    private void validScheduleTimeCreate(String belong, LocalDateTime scheduleTime, Long eqpId, Long id) {
        Long count =
                maintanencePlanMapper.selectScheduleCreate(belong, scheduleTime.getMonthValue(), eqpId, id);
        if (count <= 0) {

        } else {
            throw exception(MAINTANENCE_SCHEDULE_TIME_EXISTS);
        }
    }

    private void validPlanBelongTypeUpdate(MaintanencePlanUpdateReqVO updateReqVO) {
        Long count =
                maintanencePlanMapper.selectBelongTypeUpdate(updateReqVO);
        if (count <= 0) {

        } else {
            throw exception(MAINTANENCE_SCHEDULE_TIME_EXISTS);
        }
    }


    private void validPlanStatus(Long id) {
        MaintanencePlanDO maintanencePlanDO =
                maintanencePlanMapper.selectById(id);
        if (未开始.getId().equals(maintanencePlanDO.getStatus())) {

        } else {
            throw exception(MAINTANENCE_PLAN_CANNOT_EDIT_COMPLETE_PLAN);
        }
    }

    private void validPlanStatus(Long id, MaintanencePlanUpdateReqVO updateReqVO) {
        MaintanencePlanDO maintanencePlanDO =
                maintanencePlanMapper.selectById(id);
        if (Objects.equals(审批中.getId(), maintanencePlanDO.getApprovalStatus())) {
            throw exception(PLAN_ALREADY_APPROVE);
        }
        if (未开始.getId().equals(maintanencePlanDO.getStatus())
                || 待审批.getId().equals(maintanencePlanDO.getStatus())) {

        } else {// 如果是进行中或者已完成的 不允许改时间 允许改备注
            if (!Objects.equals(updateReqVO.getBelong(), maintanencePlanDO.getBelong())
                    || !Objects.equals(updateReqVO.getType(), maintanencePlanDO.getType())
                    || !Objects.equals(updateReqVO.getPlanTime(), maintanencePlanDO.getPlanTime())
                    || !Objects.equals(updateReqVO.getScheduleTime(), maintanencePlanDO.getScheduleTime())) {
                throw exception(MAINTANENCE_PLAN_CANNOT_EDIT_COMPLETE_PLAN);
            }
        }
    }

    @Override
    public MaintanencePlanEqpDO getMaintanencePlan(Long id) {
        validateMaintanencePlanExists(id);
        MaintanencePlanEqpDO eqpDO =
                maintanencePlanRelationMapper.selectById(id);
        fillProcessInstances(eqpDO);
        fillNewValue(eqpDO);
        return eqpDO;
    }

    @Override
    public List<MaintanencePlanDO> getMaintanencePlanList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return maintanencePlanMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<MaintanencePlanEqpDO> getMaintanencePlanPage(MaintanencePlanPageReqVO pageReqVO) {
        // 获取暂存表内排期时间符合的保养计划id
        List<Long> maintanenceIds = maintanencePlanOperateMapper.selectByScheduleTime(pageReqVO).stream()
                .map(MaintanencePlanOperateDO::getBpmMaintanencePlanId).collect(Collectors.toList());
        PageResult<MaintanencePlanEqpDO> res =
                MaintanencePlanConvert.INSTANCE.convertPage2(maintanencePlanRelationMapper.selectPageWithEqp(pageReqVO, maintanenceIds));
        // 保养计划ids
        List<Long> planIds = res.getList().stream().map(MaintanencePlanEqpDO::getId).collect(Collectors.toList());
        if (CollUtil.isEmpty(planIds)) {
            return res;
        }
        // 根据保养计划id获取流程instance
        Map<Long, List<MaintanencePlanBpmInstanceDO>> planId_instances = maintanencePlanBpmInstanceMapper.selectByPlanIds(planIds)
                .stream().collect(Collectors.groupingBy(MaintanencePlanBpmInstanceDO::getBpmMaintanencePlanId));
        // 获取本次查询的保养计划对应的暂存数据
        Map<Long, MaintanencePlanOperateDO> planId_o = maintanencePlanOperateMapper.selectByPlanIdsAndNullInstance(planIds)
                .stream().collect(Collectors.toMap(MaintanencePlanOperateDO::getBpmMaintanencePlanId, o -> o, (o1, o2) -> o1));

        // 填充保养数据
        res.getList().parallelStream().forEach(plan -> fillProcessInstances(plan, planId_instances));
        // 填充暂存数据
        res.getList().parallelStream().forEach(plan -> fillNewValue(plan, planId_o));
        return res;
    }

    @Resource
    AdminUserService adminUserService;

    @Override
    @DataPermission(enable = false)
    public List<MaintanencePlanExcelVO> getMaintanencePlanList(MaintanencePlanExportReqVO exportReqVO) {
        List<MaintanencePlanDO> planDOS =
                maintanencePlanMapper.selectList(exportReqVO);
        List<MaintanencePlanExcelVO> export = new CopyOnWriteArrayList<>();
        planDOS.parallelStream().forEach(plan -> {
            MaintanencePlanExcelVO excelVO =
                    MaintanencePlanConvert.INSTANCE.convert02(plan);
            AdminUserDO user = adminUserService.getUser(excelVO.getUserId());
            excelVO.setUser(user.getUsername());
            EqpDO eqp = eqpMapper.selectById(plan.getEqpId());
            if (eqp != null) {
                excelVO.setDepartment(eqp.getDepartment());
            } else {
                excelVO.setDepartment("未知部门");
            }
            excelVO.setStatus("未知状态");
            for (BpmMaintanencePlanWrapperEnum v :
                    BpmMaintanencePlanWrapperEnum.values()) {
                if (v.getId().equals(plan.getStatus())) {
                    excelVO.setStatus(v.getDesc());
                }
            }

            export.add(excelVO);
        });
        return export;
    }

    @Override
    public List<MaintanencePlanExcelTemplateVO> getMaintanencePlanTemplateList() {
        List<MaintanencePlanExcelTemplateVO> list = new ArrayList<>();
        List<EqpDO> eqpDOs = eqpMapper.selectList();
        eqpDOs.forEach(eqp -> {
            MaintanencePlanExcelTemplateVO vo = new MaintanencePlanExcelTemplateVO();
            vo.setEqpId(eqp.getId());
            vo.setEqpName(eqp.getEqpName());
            vo.setDepartment(eqp.getDepartment());
            vo.setInstallLocation(eqp.getInstallLocation());
            list.add(vo);
        });
        return list;
    }

    @Resource
    private BpmDeviceMaintanenceService bpmDeviceMaintanenceService;

    @Resource
    private BpmProcessTreeService bpmProcessTreeService;

    @Resource
    private BpmProcessDefinitionService bpmProcessDefinitionService;

    @Resource
    private BpmModelService bpmModelService;

    @Resource
    private BpmProcessDefinitionService processDefinitionService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long startMaintanence(Long loginUserId, MaintanencePlanStartReqVO createReqVO) {
        MaintanencePlanDO plan =
                maintanencePlanMapper.selectById(createReqVO.getId());
        if (!未开始.getId().equals(plan.getStatus())) {
            throw exception(MAINTANENCE_PLAN_CANNOT_EDIT_COMPLETE_PLAN);
        }
        if (!生效中.getId().equals(plan.getApprovalStatus())) {
            throw exception(PLAN_NOT_ALLOW);
        }
        if (plan.getScheduleTime() == null) {
            throw exception(MAINTANENCE_PLAN_NO_SCHEDULE);
        }

        BpmProcessTreeDO tree =
                bpmProcessTreeService.getProcessTreeNode(
                        "process_maintanence_type", plan.getType());

        List<TreeNodeBindDO> bindDOs = treeNodeBindService.getByEqp(plan.getEqpId(), tree.getId());
        if (bindDOs.isEmpty()) {
            throw new ServerException(TREE_NODE_BIND_NOT_EXISTS);
        }
        for (TreeNodeBindDO bindDO : bindDOs) {
            try {
                Model model = bpmModelService.getModelById(bindDO.getModelId());
                Deployment deployment = processDefinitionService.getDeployment(model.getDeploymentId());
                ProcessDefinition definition =
                        processDefinitionService.getProcessDefinitionByDeploymentId(deployment.getId());

                // 过滤未启动的流程
                if (definition.isSuspended()) {
                    continue;
                }
                BpmDeviceMaintanenceCreateReqVO create =
                        new BpmDeviceMaintanenceCreateReqVO();
                create.setProcessDefinitionId(definition.getId());
                create.setEqpIds(Arrays.asList(plan.getEqpId()));
                create.setProcessTreeId(tree.getId());
                create.setFormData("{}");
                create.setFlowKey(definition.getKey());
                create.setScheduleTime(plan.getScheduleTime());
                create.setTreeNodeBindId(bindDO.getId());

                Long flowId =
                        bpmDeviceMaintanenceService.createDeviceMaintanence(loginUserId, create);

                BpmDeviceMaintanenceDO flow =
                        bpmDeviceMaintanenceService.getDeviceMaintanence(flowId);
                MaintanencePlanBpmInstanceDO bpmInstanceDO =
                        new MaintanencePlanBpmInstanceDO();
                bpmInstanceDO.setBpmMaintanenceId(flowId);
                bpmInstanceDO.setProcessInstanceId(flow.getProcessInstanceId());
                bpmInstanceDO.setBpmMaintanencePlanId(plan.getId());
                maintanencePlanBpmInstanceMapper.insert(bpmInstanceDO);
            } catch (Exception e) {
                throw new RuntimeException("创建工单失败:" + e.getMessage());
            }
        }


        plan.setStatus(进行中.getId());
        maintanencePlanMapper.updateById(plan);

        return plan.getId();
    }

    @Resource
    private DictDataService dictDataService;

    @Override
    public List<String> getMaintanencePlanTypes() {
        List<BpmProcessTreeDO> maintanenceDOS =
                bpmProcessTreeService.getProcessTreeNode("process_maintanence_type");
        return maintanenceDOS.stream().map(BpmProcessTreeDO::getDictValue).collect(Collectors.toList());
    }

    @Override
    public List<String> getMaintanencePlanBelongs() {
        List<DictDataDO> dictDataDOS =
                dictDataService.getEnabledDictDataListByType(
                        "maintanence_plan_belongs");
        Set<String> planTypes = new HashSet<>();
        if (dictDataDOS != null) {
            planTypes =
                    dictDataDOS.stream().map(DictDataDO::getValue).collect(Collectors.toSet());
        }
        return new ArrayList<>(planTypes);
    }

    @Override
    public MaintanencePlanImportRespVO importPlanList(Long loginUserId, List<MaintanencePlanExcelVO> list, Boolean updateSupport) {
        MaintanencePlanImportRespVO resp = new MaintanencePlanImportRespVO();
        resp.setCreatePlans(new CopyOnWriteArrayList<>());
        resp.setUpdatePlans(new CopyOnWriteArrayList<>());
        resp.setFailReasons(new CopyOnWriteArrayList<>());

        list.parallelStream().forEach(row -> {
            importRow(loginUserId, resp, row, updateSupport);
        });
        return resp;
    }

    @Override
    public Map<String, List<EqpDO>> getEqpsByLocation() {
        Map<String, List<EqpDO>> res = new HashMap<>();
        List<EqpDO> eqps = eqpMapper.selectList();
        eqps.forEach(eqp -> {
            res.put(eqp.getInstallLocation(), new ArrayList<>());
        });
        eqps.forEach(eqp -> {
            res.get(eqp.getInstallLocation()).add(eqp);
        });
        return res;
    }

    private boolean hasPlanTypeBelong(Long eqpId,
                                      MaintanencePlanExcelVO row) {
        MaintanencePlanDO planDO = new MaintanencePlanDO();
        planDO.setEqpId(eqpId);
        planDO.setBelong(row.getBelong());
        planDO.setType(row.getType());
        Long count = maintanencePlanMapper.selectCount(planDO);
        return count >= 1;
    }

    private void validPlanTime(LocalDateTime time) {
        if (time == null) {
            throw exception(MAINTANENCE_PLAN_NO_PLAN);
        }
    }

    private void validEqp(Long eqpId) {
        Long count = eqpMapper.selectCount("id", eqpId);
        if (count < 1) {
            throw exception(MAINTANENCE_PLAN_NO_EQP);
        }
    }

    private void validBelong(String belong) {
        List<String> belongs = getMaintanencePlanBelongs();
        if (!belongs.contains(belong)) {
            throw exception(MAINTANENCE_PLAN_NO_BELONG);
        }
    }

    private void validType(String type) {
        List<String> types = getMaintanencePlanTypes();
        if (!types.contains(type)) {
            throw exception(MAINTANENCE_PLAN_NO_TYPE);
        }
    }

    private void importRow(Long loginUserId, MaintanencePlanImportRespVO resp,
                           MaintanencePlanExcelVO row, Boolean updateSupport) {

        try {
            validPlanTime(row.getPlanTime());
        } catch (Exception e) {
            resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
                    e.getMessage()));
            return;
        }

        try {
            validEqp(row.getEqpId());
        } catch (Exception e) {
            resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
                    "设备id [" + row.getEqpId() + "] 对应的设备不存在"));
            return;
        }

        try {
            validBelong(row.getBelong());
        } catch (Exception e) {
            resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
                    "保养归属 [" + row.getBelong() + "] 不存在"));
            return;
        }

        try {
            validType(row.getType());
        } catch (Exception e) {
            resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
                    "保养类型 [" + row.getType() + "] 不存在"));
            return;
        }

        if (!updateSupport && row.getId() != null) {
            resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
                    "跳过更新已存在的数据"));
            return;
        }


        if (row.getId() != null) {
            try {
                validPlanStatus(row.getId());
            } catch (Exception e) {
                resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
                        e.getMessage()));
                return;
            }
            try {
                validIdPlanBelong(row);
            } catch (Exception e) {
                resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
                        e.getMessage()));
                return;
            }

            // 出现情况 一个月有两个排期时间情况  注释掉
//            if (Objects.nonNull(row.getScheduleTime())){
//                try {
//                    validScheduleTimeCreate(row.getBelong(),row.getScheduleTime(),row.getEqpId(),null);
//                } catch (Exception e) {
//                    resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
//                            e.getMessage()));
//                    return;
//                }
//            }

            MaintanencePlanDO maintanencePlanDO =
                    MaintanencePlanConvert.INSTANCE.convertRow(row,
                            row.getEqpId());

            maintanencePlanDO.setStatus(未开始.getId());
            maintanencePlanDO.setUserId(loginUserId);

            maintanencePlanMapper.updateById(maintanencePlanDO);
            resp.getUpdatePlans().add(new MaintanencePlanImportRowVO(row, ""));
            return;
        } else {

            EqpDO eqp = eqpMapper.selectById(row.getEqpId());
            if (eqp == null) {
                resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
                        "不存在该设备:" + row.getEqpName()));
                return;
            }

            try {
                validPlanBelong(row);
            } catch (Exception e) {
                resp.getFailReasons().add(new MaintanencePlanImportRowVO(row,
                        e.getMessage()));
                return;
            }

            MaintanencePlanCreateReqVO maintanencePlanCreateReqVO =
                    new MaintanencePlanCreateReqVO();
            maintanencePlanCreateReqVO.setType(row.getType());
            maintanencePlanCreateReqVO.setBelong(row.getBelong());
            maintanencePlanCreateReqVO.setComment(row.getComment());
            maintanencePlanCreateReqVO.setEqpId(row.getEqpId());
            maintanencePlanCreateReqVO.setPlanTime(row.getPlanTime());
            maintanencePlanCreateReqVO.setScheduleTime(row.getScheduleTime());

            createMaintanencePlan(loginUserId, maintanencePlanCreateReqVO);
            resp.getCreatePlans().add(new MaintanencePlanImportRowVO(row, ""));
        }
    }


    public void fillProcessInstances(MaintanencePlanEqpDO maintanencePlanEqpDO) {
        maintanencePlanEqpDO.setProcessInstances(new ArrayList<>());
        MaintanencePlanBpmInstanceExportReqVO req =
                new MaintanencePlanBpmInstanceExportReqVO();
        req.setBpmMaintanencePlanId(maintanencePlanEqpDO.getId());
        List<MaintanencePlanBpmInstanceDO> instances =
                maintanencePlanBpmInstanceMapper.selectList(req);
        if (instances != null) {
            maintanencePlanEqpDO.setProcessInstances(instances);
        }
    }


    public void fillNewValue(MaintanencePlanEqpDO planDO) {
        MaintanencePlanOperateDO find = maintanencePlanOperateMapper.selectByPlanIdAndNullProcessInstanceId(planDO.getId());
        if (Objects.nonNull(find)) {
            planDO.setType(find.getType());
            planDO.setBelong(find.getBelong());
            planDO.setPlanTime(find.getPlanTime());
            planDO.setScheduleTime(find.getScheduleTime());
        }
    }

    public void fillNewValue(MaintanencePlanDO planDO) {
        MaintanencePlanOperateDO find = maintanencePlanOperateMapper.selectByPlanIdAndNullProcessInstanceId(planDO.getId());
        if (Objects.nonNull(find)) {
            planDO.setType(find.getType());
            planDO.setBelong(find.getBelong());
            planDO.setPlanTime(find.getPlanTime());
            planDO.setScheduleTime(find.getScheduleTime());
        }
    }

    @Override
    public void updateFinishResult(BpmProcessInstanceResultEvent event) {

        List<MaintanencePlanBpmInstanceDO> instanceDOS =
                maintanencePlanBpmInstanceMapper.selectByInstance(event.getId());
        instanceDOS.forEach(instanceDO -> {
            MaintanencePlanDO maintanencePlanDO =
                    maintanencePlanMapper.selectById(instanceDO.getBpmMaintanencePlanId());

            if (maintanencePlanDO == null) {
                log.error("保养计划 {} {} 已删除", event.getId(), instanceDO.getBpmMaintanencePlanId());
                return;
            }
            LocalDateTime current = LocalDateTime.now();
            maintanencePlanDO.setActualCompleteTime(current);
            if (maintanencePlanDO.getScheduleTime() == null) {
                maintanencePlanDO.setStatus(完成.getId());
                maintanencePlanMapper.updateById(maintanencePlanDO);
                return;
            }

            List<DictDataDO> ranges = dictDataService.getDictDataList(new DictDataExportReqVO().setDictType("finish_on_time_range"));
            int minusDays = 0;
            int plusDays = 0;
            if (CollUtil.isNotEmpty(ranges)) {
                List<String> rangeList = StrUtil.split(ranges.get(0).getValue(), ",");
                if (rangeList.size() == 2) {
                    minusDays = Convert.toInt(rangeList.get(0));
                    plusDays = Convert.toInt(rangeList.get(1));
                }
            }
            if (LocalDateTimeUtil.isIn(current,
                    toDayStart(maintanencePlanDO.getScheduleTime().minusDays(minusDays)),
                    toDayEnd(maintanencePlanDO.getScheduleTime().plusDays(plusDays)))) {
                maintanencePlanDO.setStatus(完成.getId());
            } else {
                maintanencePlanDO.setStatus(超期完成.getId());
            }
            maintanencePlanMapper.updateById(maintanencePlanDO);
        });
    }


    private LocalDateTime toDayEnd(LocalDateTime date) {
        return LocalDateTime.of(date.getYear(), date.getMonth(),
                date.getDayOfMonth(),
                23, 59, 59);
    }

    private LocalDateTime toDayStart(LocalDateTime date) {
        return LocalDateTime.of(date.getYear(), date.getMonth(),
                date.getDayOfMonth(),
                0, 0, 0);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    @DataPermission(enable = false) // 避免获取不到用户信息
    public Boolean startMaintanencePlanApproval(Long userId, BpmMaintanencePlanApprovalCreateReqVO createReqVO) {
        // 需要审批的保养计划
        List<MaintanencePlanApprovalVO> list = createReqVO.getList();
        if (CollUtil.isEmpty(list)) {
            return false;
        }
        for (MaintanencePlanApprovalVO planVO : list) {
            MaintanencePlanDO planDO = maintanencePlanMapper.selectById(planVO.getId());
            // 校验审批状态
            validApprovalStatus(planDO);
            // 更新审批状态
            planDO.setApprovalStatus(审批中.getId());
            maintanencePlanMapper.updateById(planDO);
        }

        // 保养归属
        String belong = list.get(0).getBelong();
        // 创建保养计划审批流程
        String processInstanceId = createMaintanencePlanApproval(userId, belong);

        for (MaintanencePlanApprovalVO plan : list) {
            // 获取镜像数据 添加与审批工单的关联
            MaintanencePlanOperateDO find = maintanencePlanOperateMapper.selectByPlanIdAndNullProcessInstanceId(plan.getId());

            if (Objects.nonNull(find)) {
                find.setProcessInstanceId(processInstanceId);
                find.setApprovalReason(plan.getApprovalReason());
                find.setRemark(plan.getRemark());
                maintanencePlanOperateMapper.updateById(find);
                // 更新完之后新增一条同样的快照数据 保证前端展示的保养计划是最新的值
                find.setId(null);
                find.setApprovalReason(null);
                find.setRemark(null);
                find.setProcessInstanceId(null);
                maintanencePlanOperateMapper.insert(find);
            }
        }
        return true;
    }


    private void validApprovalStatus(MaintanencePlanDO plan) {
        // 如果提交上来的不是草稿状态 报错
        if (!Objects.equals(plan.getApprovalStatus(), 草稿.getId())) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
            throw exception(PLAN_NOT_DRAFT, plan.getEqpName(), sdf.format(TimeUtils.toDate(plan.getPlanTime())));
        }
    }

    /**
     * 创建保养计划审批流程
     *
     * @param belong
     */
    private String createMaintanencePlanApproval(Long userId, String belong) {

        BpmMaintanencePlanApprovalDO bpmMaintanencePlanApprovalDO = new BpmMaintanencePlanApprovalDO();
        // 填充过程树信息
        fillProcessTreeInfo(bpmMaintanencePlanApprovalDO);

        // 获取模型
        List<Model> models = bpmModelService.getByProcessTreeId(bpmMaintanencePlanApprovalDO.getBpmProcessTreeId());
        if (CollUtil.isEmpty(models)) {
            throw exception(MODEL_NOT_EXISTS);
        }
        bpmMaintanencePlanApprovalDO.setUserId(userId).setReason(belong + "保养计划审批").setResult(BpmProcessInstanceResultEnum.PROCESS.getResult());

        bpmMaintanencePlanApprovalDO.setCreator(String.valueOf(userId));
        bpmMaintanencePlanApprovalDO.setUpdater(String.valueOf(userId));
        bpmMaintanencePlanApprovalDO.setWrapResult(待办.getId());
        bpmMaintanencePlanApprovalDO.setFormData("{}");
        bpmMaintanencePlanApprovalMapper.insert(bpmMaintanencePlanApprovalDO);

        // 发起 BPM 流程
        Map<String, Object> processInstanceVariables = JsonUtils.parseObject(bpmMaintanencePlanApprovalDO.getFormData(), HashMap.class);

        List<TreeNodeBindDO> treeNodeBindDOs =
                getBindId(bpmMaintanencePlanApprovalDO.getBpmProcessTreeId());

        String processInstanceId = processInstanceApi.createProcessInstance(userId,
                treeNodeBindDOs.get(0).getId(), bpmMaintanencePlanApprovalDO.getBpmProcessTreeId(),
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(models.get(0).getKey()).setVariables(processInstanceVariables).setBusinessKey(String.valueOf(bpmMaintanencePlanApprovalDO.getId())));

        Set<Long> userIds = bpmUtilService.getUserIds(processInstanceId);

        processInstanceUserRelationService.createMany(processInstanceId, userIds);

        processInstanceService.addProcessInstanceFormVariables(processInstanceId, processInstanceVariables);

        // 将工作流的编号，更新到 单中
        bpmMaintanencePlanApprovalDO.setProcessInstanceId(processInstanceId).setFormData(JsonUtils.toJsonString(processInstanceVariables));
        bpmMaintanencePlanApprovalMapper.updateById(bpmMaintanencePlanApprovalDO);
        return processInstanceId;
    }

    @Resource
    private TreeNodeBindMapper treeNodeBindMapper;

    @Resource
    private TreeNodeBindService treeNodeBindService;

    private List<TreeNodeBindDO> getBindId(Long treeId) {
        List<TreeNodeBindDO> treeNodeBindDOs = treeNodeBindMapper.selectByTree(treeId);
        if (treeNodeBindDOs == null || treeNodeBindDOs.isEmpty()) {
            throw exception(TREE_NODE_BIND_NOT_EXISTS);
        }
        return treeNodeBindDOs;
    }

    private void fillProcessTreeInfo(BpmMaintanencePlanApprovalDO bpmMaintanencePlanApprovalDO) {
        List<BpmProcessTreeDO> treeDOs = bpmProcessTreeMapper.selectByType("maintanence_plan_approval");
        if (CollUtil.isEmpty(treeDOs)) {
            throw exception(PROCESS_TREE_NOT_EXISTS);
        }
        bpmMaintanencePlanApprovalDO.setType(treeDOs.get(0).getDictValue());
        bpmMaintanencePlanApprovalDO.setBpmProcessTreeId(treeDOs.get(0).getId());
    }

    @Override
    public List<MaintanencePlanEqpDO> getMaintanencePlanTotalList(MaintanencePlanPageReqVO listVo) {
        // 获取暂存表内排期时间符合的保养计划id
        List<Long> maintanencePlanIds = maintanencePlanOperateMapper.selectByScheduleTime(listVo).stream()
                .map(MaintanencePlanOperateDO::getBpmMaintanencePlanId).collect(Collectors.toList());
        List<MaintanencePlanEqpDO> res = maintanencePlanRelationMapper.selectListWithEqp(listVo, maintanencePlanIds);
        res.sort(Comparator.comparing(MaintanencePlanEqpDO::getUpdateTime).reversed());
        // 保养计划ids
        List<Long> planIds = res.stream().map(MaintanencePlanEqpDO::getId).collect(Collectors.toList());
        if (CollUtil.isEmpty(planIds)) {
            return res;
        }
        // 根据保养计划id获取流程instance
        Map<Long, List<MaintanencePlanBpmInstanceDO>> planId_instances = maintanencePlanBpmInstanceMapper.selectByPlanIds(planIds)
                .stream().collect(Collectors.groupingBy(MaintanencePlanBpmInstanceDO::getBpmMaintanencePlanId));
        // 获取本次查询的保养计划对应的暂存数据
        Map<Long, MaintanencePlanOperateDO> planId_o = maintanencePlanOperateMapper.selectByPlanIdsAndNullInstance(planIds)
                .stream().collect(Collectors.toMap(MaintanencePlanOperateDO::getBpmMaintanencePlanId, o -> o, (o1, o2) -> o1));

        // 填充保养数据
        res.parallelStream().forEach(plan -> fillProcessInstances(plan, planId_instances));
        // 填充暂存数据
        res.parallelStream().forEach(plan -> fillNewValue(plan, planId_o));
        return res;
    }

    @Override
    @Transactional
    public MaintanencePlanBatchRespVO batchCreateMaintanencePlan(Long loginUserId, MaintanenceBatchCreateReqVO createReqVO) {
        // 失败数
        Integer fail = 0;
        // 成功数
        Integer success = 0;
        List<MaintanencePlanBatchRespVO.Item> items = new ArrayList<>();
        List<Long> eqpIdList = createReqVO.getEqpIdList();
        List<LocalDateTime> scheduleTimeList = createReqVO.getScheduleTimeList();
        List<String> typeList = createReqVO.getTypeList();
        // 年份
        String belong = createReqVO.getBelong();
        // <eqpId,eqpName>
        Map<Long, String> eqpId_eqpName = eqpMapper.selectBatchIds(eqpIdList).stream().collect(Collectors.toMap(EqpDO::getId, EqpDO::getEqpName));
        for (Long eqpId : eqpIdList) {
            // 排期时间
            for (LocalDateTime scheduleTime : scheduleTimeList) {
                int month = scheduleTime.getMonth().getValue();
                // 是否有当月保养计划
                Long count = maintanencePlanMapper.selectPlanCreate(belong, month, eqpId);
                if (count > 0) {
                    // 添加失败原因
                    fail++;
                    addFailList(items, typeList.get(month - 1), eqpId_eqpName.get(eqpId),
                            DateUtil.format(scheduleTime, "yyyy-MM"), MAINTANENCE_SCHEDULE_TIME_EXISTS.getMsg());
                    continue;
                }
                // 不存在当月保养计划的 创建
                MaintanencePlanCreateReqVO reqVO = new MaintanencePlanCreateReqVO();
                reqVO.setEqpId(eqpId);
                reqVO.setBelong(belong);
                reqVO.setType(typeList.get(month - 1));
                reqVO.setPlanTime(getMonth(scheduleTime));
                reqVO.setScheduleTime(getDay(scheduleTime));
                createMaintanencePlan(loginUserId, reqVO);
                success++;
            }
        }
        return new MaintanencePlanBatchRespVO(fail, success, items);
    }

    @Override
    @Transactional
    public MaintanencePlanBatchRespVO batchUpdateMaintanencePlan(Long loginUserId, MaintanenceBatchCreateReqVO updateReqVO) {
        // 失败数
        Integer fail = 0;
        // 成功数
        Integer success = 0;
        List<MaintanencePlanBatchRespVO.Item> items = new ArrayList<>();
        List<Long> eqpIdList = updateReqVO.getEqpIdList();
        List<LocalDateTime> scheduleTimeList = updateReqVO.getScheduleTimeList();
        List<String> typeList = updateReqVO.getTypeList();
        // 年份
        String belong = updateReqVO.getBelong();
        // <eqpId,eqpName>
        Map<Long, String> eqpId_eqpName = eqpMapper.selectBatchIds(eqpIdList).stream().collect(Collectors.toMap(EqpDO::getId, EqpDO::getEqpName));
        for (Long eqpId : eqpIdList) {
            // 排期时间
            for (LocalDateTime scheduleTime : scheduleTimeList) {
                scheduleTime = getDay(scheduleTime);
                LocalDateTime planTime = getMonth(scheduleTime);
                int month = planTime.getMonthValue();
                MaintanencePlanUpdateReqVO findVO = new MaintanencePlanUpdateReqVO();
                findVO.setPlanTime(planTime).setEqpId(eqpId).setBelong(belong);
                // 根据年份 月份 设备找计划
                List<MaintanencePlanDO> updateDOs = maintanencePlanMapper.selectByPlanAndBelongList(findVO);

                if (CollUtil.isEmpty(updateDOs)) {
                    // 添加失败原因
                    fail++;
                    addFailList(items, typeList.get(month - 1), eqpId_eqpName.get(eqpId),
                            DateUtil.format(scheduleTime, "yyyy-MM"), MAINTANENCE_SCHEDULE_TIME_NOT_EXISTS.getMsg());
                    continue;
                }
                for (MaintanencePlanDO updateDO : updateDOs) {
                    updateDO.setType(typeList.get(month - 1));
                    updateDO.setScheduleTime(scheduleTime);
                    MaintanencePlanUpdateReqVO vo = MaintanencePlanConvert.INSTANCE.convert04(updateDO);
                    try {
                        updateMaintanencePlan(vo);
                        success++;

                    } catch (Exception e) {
                        fail++;
                        addFailList(items, typeList.get(month - 1), eqpId_eqpName.get(eqpId),
                                DateUtil.format(scheduleTime, "yyyy-MM"), e.getMessage());
                    }
                }
            }
        }
        return new MaintanencePlanBatchRespVO(fail, success, items);
    }


    /**
     * 添加失败原因
     *
     * @param items
     * @param type
     * @param eqpName
     * @param month
     * @param failReason
     */
    private void addFailList(List<MaintanencePlanBatchRespVO.Item> items, String type, String eqpName, String month, String failReason) {
        MaintanencePlanBatchRespVO.Item item = new MaintanencePlanBatchRespVO.Item();
        item.setMonth(month).setFailReason(failReason).setEqpName(eqpName).setType(type);
        items.add(item);
    }


    @Override
    public List<MaintanencePlanSimpleVO> getMaintanencePlanApprovalList() {
        List<MaintanencePlanDO> list = maintanencePlanMapper.selectApprovalList();
        List<Long> planIds = list.stream().map(MaintanencePlanDO::getId).collect(Collectors.toList());
        if (CollUtil.isEmpty(planIds)) {
            return MaintanencePlanConvert.INSTANCE.convertList01(list);
        }
        // 获取本次查询的保养计划对应的暂存数据
        Map<Long, MaintanencePlanOperateDO> planId_o = maintanencePlanOperateMapper.selectByPlanIdsAndNullInstance(planIds)
                .stream().collect(Collectors.toMap(MaintanencePlanOperateDO::getBpmMaintanencePlanId, o -> o, (o1, o2) -> o1));
        // 填充暂存数据
        list.parallelStream().forEach(plan -> fillNewValue(plan, planId_o));
        return MaintanencePlanConvert.INSTANCE.convertList01(list);
    }

    /**
     * 填充暂存数据
     *
     * @param plan
     * @param planId_o
     */
    private void fillNewValue(MaintanencePlanDO plan, Map<Long, MaintanencePlanOperateDO> planId_o) {
        MaintanencePlanOperateDO data = planId_o.get(plan.getId());
        if (Objects.nonNull(data)) {
            plan.setType(data.getType());
            plan.setBelong(data.getBelong());
            plan.setPlanTime(data.getPlanTime());
            plan.setScheduleTime(data.getScheduleTime());
        }
    }

    /**
     * 填充暂存数据
     *
     * @param plan
     * @param planId_o
     */
    private void fillNewValue(MaintanencePlanEqpDO plan, Map<Long, MaintanencePlanOperateDO> planId_o) {
        MaintanencePlanOperateDO data = planId_o.get(plan.getId());
        if (Objects.nonNull(data)) {
            plan.setType(data.getType());
            plan.setBelong(data.getBelong());
            plan.setPlanTime(data.getPlanTime());
            plan.setScheduleTime(data.getScheduleTime());
        }
    }

    /**
     * 填充暂存数据
     *
     * @param plan
     * @param
     */
    private void fillProcessInstances(MaintanencePlanEqpDO plan, Map<Long, List<MaintanencePlanBpmInstanceDO>> planId_instances) {
        List<MaintanencePlanBpmInstanceDO> instances = planId_instances.get(plan.getId());
        plan.setProcessInstances(instances);

    }
}


