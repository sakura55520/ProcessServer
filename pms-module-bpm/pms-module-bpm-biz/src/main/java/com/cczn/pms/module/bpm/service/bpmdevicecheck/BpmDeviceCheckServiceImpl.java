package com.cczn.pms.module.bpm.service.bpmdevicecheck;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.aliyuncs.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.date.TimeUtils;
import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.tenant.core.aop.TenantIgnore;
import com.cczn.pms.module.bpm.api.status.EqpStatusConfig;
import com.cczn.pms.module.bpm.api.task.BpmProcessInstanceApi;
import com.cczn.pms.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.BpmDeviceCheckModuleRelationPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.BpmDeviceCheckModuleRelationRespVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.ProcessInstanceIdVO;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceIdReqVo;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmTaskExcelVo;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.convert.bpmdevicecheck.BpmDeviceCheckConvert;
import com.cczn.pms.module.bpm.convert.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationConvert;
import com.cczn.pms.module.bpm.convert.bpmutilservice.BpmUtilServiceConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmmodelmodulerelation.BpmModelModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.dataobject.devicecheckformextra.DeviceCheckFormExtraDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmTaskExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
import com.cczn.pms.module.bpm.dal.mysql.devicecheckformextra.DeviceCheckFormExtraMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmTaskExtMapper;
import com.cczn.pms.module.bpm.dal.mysql.tasktimeconsume.TaskTimeConsumeMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsLedgerEnum;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum;
import com.cczn.pms.module.bpm.enums.definition.MqTypeEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceDeleteReasonEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceResultEnum;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmVariableService;
import com.cczn.pms.module.bpm.service.processinstanceuserrelation.ProcessInstanceUserRelationService;
import com.cczn.pms.module.bpm.service.task.BpmProcessInstanceService;
import com.cczn.pms.module.bpm.service.task.BpmTaskService;
import com.cczn.pms.module.system.api.status.StatusApi;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpExportReqVo;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleDO;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleMenuDO;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.permission.RoleMenuMapper;
import com.cczn.pms.module.system.dal.mysql.user.AdminUserMapper;
import com.cczn.pms.module.system.enums.permission.RoleCodeEnum;
import com.cczn.pms.module.system.service.factory.FactoryServiceImpl;
import com.cczn.pms.module.system.service.permission.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.flowable.engine.TaskService;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskQuery;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.framework.common.util.collection.CollectionUtils.convertSet;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;
import static com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum.*;
import static com.cczn.pms.module.bpm.enums.definition.MqTypeEnum.CHANGEDISPLAY;

/**
 * BPM 机器维修工作流 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class BpmDeviceCheckServiceImpl implements BpmDeviceCheckService {
    /**
     * device check 对应的流程定义 KEY
     */
    public static final String PROCESS_KEY = "process_check_type";

    @Resource
    private BpmDeviceCheckMapper deviceCheckMapper;

    @Resource
    private TaskService taskService;

    @Resource
    private BpmDeviceCheckModuleRelationMapper bpmDeviceCheckModuleRelationMapper;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private BpmProcessTreeMapper bpmProcessTreeMapper;


    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Resource
    private ProcessInstanceUserRelationService processInstanceUserRelationService;

    @Resource
    private BpmTaskService bpmTaskService;

    @Resource
    private AdminUserMapper adminUserMapper;

    @Resource
    private BpmUtilServiceImpl bpmUtilService;

    @Resource
    private RoleService roleService;

    @Resource
    private FactoryServiceImpl factoryService;

    @Resource
    private DeviceCheckFormExtraMapper deviceCheckFormExtraMapper;

    @Resource
    private TaskTimeConsumeMapper taskTimeConsumeMapper;

    @Resource
    private BpmDeviceRepairMapper deviceRepairMapper;

    @Resource
    private BpmTaskExtMapper bpmTaskExtMapper;

    @Resource
    private StatusApi statusApi;

    @Resource
    private RoleMenuMapper roleMenuMapper;

    public static final String START = "start";

    private void fillAppCheck(Long userId, BpmDeviceCheckCreateReqVO createReqVO) {
        BpmProcessTreeDO treeDO = bpmProcessTreeMapper.selectByName(PROCESS_KEY, createReqVO.getType());
        if (treeDO == null) {
            throw exception(PROCESS_TREE_NOT_EXISTS);
        }
        createReqVO.setType(createReqVO.getType());
        createReqVO.setProcessTreeId(treeDO.getId());
        createReqVO.setReason("");
        createReqVO.setUserId(userId);
    }

    private Map<String, Object> addVariables(List<BpmDeviceCheckModuleRelationDO> relations, String instanceId) {
        Map<String, Object> processInstanceVariables = new HashMap<>();
        List<String> eqpNames = relations.stream().map(BpmDeviceCheckModuleRelationDO::getEqpName).collect(Collectors.toList());
        String pmsEqpNames = String.join(",", eqpNames);

        processInstanceVariables.put("pmsEqpNames", pmsEqpNames);
        processInstanceVariables.put("pmsInstanceId", instanceId);
        if (!relations.isEmpty()) {
            processInstanceVariables.put("EQP", relations.get(0).getEqpId());
        }
        return processInstanceVariables;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    @DataPermission(enable = false) // 避免获取不到用户信息
    public Long createDeviceCheck(Long userId, BpmDeviceCheckCreateReqVO createReqVO) {
        fillAppCheck(userId, createReqVO);
        Long _eqpId = null;
        Map<String, Object> processInstanceVariables = JsonUtils.parseObject(createReqVO.getFormData(), HashMap.class);
        // 手动触发
        if (Objects.nonNull(createReqVO.getEqpIds()) && createReqVO.getEqpIds().size() == 1 && Objects.nonNull(createReqVO.getEqpIds().get(0)) && StringUtils.isEmpty(createReqVO.getReason())) {
            _eqpId = createReqVO.getEqpIds().get(0);
        } else {
            // app触发 没有EQP表单项就报错
            if (!processInstanceVariables.containsKey("EQP")) {
                throw exception(PROCESS_MODEL_MODULE_RELATION_NOT_EXISTS);
            }
            Object object = processInstanceVariables.get("EQP");
            _eqpId = Long.valueOf(object.toString());
            createReqVO.setEqpIds(Collections.singletonList(_eqpId));
        }
        log.info("点检eqpId={}", _eqpId);
        EqpDO eqp = eqpMapper.selectOne("id", _eqpId);
        if (eqp == null) {
            throw exception(BPM_EQP_NOT_EXIST);
        }
        createReqVO.setReason(eqp.getEqpName() + "的" + createReqVO.getType() + "单");
        // 插入 OA 请假单
        BpmDeviceCheckDO deviceCheck = BpmDeviceCheckConvert.INSTANCE.convert(createReqVO).setUserId(userId).setResult(BpmProcessInstanceResultEnum.PROCESS.getResult()).setBpmProcessTreeId(createReqVO.getProcessTreeId());
        deviceCheck.setWrapResult(未接单.getId());
        deviceCheck.setCreator(String.valueOf(userId));
        deviceCheck.setUpdater(String.valueOf(userId));
        deviceCheckMapper.insert(deviceCheck);

        List<BpmDeviceCheckModuleRelationDO> relations = new ArrayList<>();
        createReqVO.getEqpIds().forEach(eqpId -> {
            EqpDO eqp1 = eqpMapper.selectOne("id", eqpId);
            BpmDeviceCheckModuleRelationDO relation = new BpmDeviceCheckModuleRelationDO();
            relation.setDeviceCheckId(deviceCheck.getId());
            relation.setEqpId(eqpId);
            relation.setEqpName(eqp1.getEqpName());
            relation.setCheckType(createReqVO.getCheckType());
            relations.add(relation);
        });

        bpmDeviceCheckModuleRelationMapper.insertBatch(relations);

//        String flowKey =
//                bpmUtilService.getFlowKey(createReqVO.getEqpIds().get(0),
//                        createReqVO.getProcessTreeId());

        // 发起 BPM 流程
        //Map<String, Object> processInstanceVariables = JsonUtils.parseObject(createReqVO.getFormData(), HashMap.class);

        String processInstanceId = processInstanceApi.createProcessInstance(userId, createReqVO.getTreeNodeBindId(), createReqVO.getProcessTreeId(), new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(createReqVO.getFlowKey()).setVariables(processInstanceVariables).setBusinessKey(String.valueOf(deviceCheck.getId())));

        Set<Long> userIds = bpmUtilService.getUserIds(processInstanceId);

        processInstanceUserRelationService.createMany(processInstanceId, userIds);

        Map<String, Object> addVariables = addVariables(relations, processInstanceId);
        processInstanceVariables.putAll(addVariables);

        processInstanceService.addProcessInstanceFormVariables(processInstanceId, processInstanceVariables);

        // 将工作流的编号，更新到 单中
        deviceCheck.setProcessInstanceId(processInstanceId).setFormData(JsonUtils.toJsonString(processInstanceVariables));
        deviceCheckMapper.updateById(deviceCheck);


//        bpmUtilService.newNotificationMessage(processInstanceId, BpmDeviceCheckModuleRelationConvert.INSTANCE.convertList03(relations), 未接单.getId());

        return deviceCheck.getId();
    }


    @Override
    public void updateDeviceCheck(BpmDeviceCheckUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceCheckExists(updateReqVO.getId());
        // 更新
        BpmDeviceCheckDO updateObj = BpmDeviceCheckConvert.INSTANCE.convert(updateReqVO);
        deviceCheckMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceCheck(Long id, Boolean batchFlag) {
        // 批量删除的话 跳过存在校验
        if (!batchFlag) {
            // 校验存在
            validateDeviceCheckExists(id);
        }
        BpmDeviceCheckDO find = deviceCheckMapper.selectById(id);
        // 删除
        deviceCheckMapper.deleteById(id);
        deleteCheckReportDetail(id);
        taskTimeConsumeMapper.deleteByTypeAndId("点检", id);
        if (Objects.nonNull(find)) {
            bpmUtilService.mqSecondProcess(find.getProcessInstanceId(), MqTypeEnum.DELETE.getType());
        }
    }

    /**
     * 删除后处理点检清洗报表
     *
     * @param id
     */
    private void deleteCheckReportDetail(Long id) {
        List<Long> collect = deviceCheckFormExtraMapper.selectByRelationId(id).stream().map(DeviceCheckFormExtraDO::getId).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(collect)) {
            bpmUtilService.mqSecondProcess(collect, MqTypeEnum.DELETECHECK.getType());
        }
    }

    private void validateDeviceCheckExists(Long id) {
        if (deviceCheckMapper.selectById(id) == null) {
            throw exception(DEVICE_REPAIR_NOT_EXISTS);
        }
    }

    @Override
    public BpmDeviceCheckDO getDeviceCheck(Long id) {
        return deviceCheckMapper.selectById(id);
    }


    @Override
    public List<BpmDeviceCheckDO> getDeviceCheckList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return deviceCheckMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<BpmDeviceCheckRespVO> getDeviceCheckPage(BpmDeviceCheckPageReqVO pageReqVO) {
        PageResult<BpmDeviceCheckRespVO> deviceCheckPage = BpmDeviceCheckConvert.INSTANCE.convertPage(deviceCheckMapper.selectPage(pageReqVO));
        deviceCheckPage.getList().forEach(this::fillModule);
        return deviceCheckPage;
    }

    @Override
    public PageResult<BpmDeviceCheckRespVO> getDeviceCheckLedgerPage(BpmDeviceCheckPageReqVO pageReqVO) {
        PageResult<BpmDeviceCheckRespVO> deviceCheckPage = BpmDeviceCheckConvert.INSTANCE.convertPage(deviceCheckMapper.selectEqpPage(pageReqVO));
        deviceCheckPage.getList().forEach(this::fillModule);
        deviceCheckPage.getList().forEach(this::fillFlowData);
        return deviceCheckPage;
    }

    @Override
    public BpmDeviceCheckTableRespVO getDeviceCheckLedgerPageNew(BpmDeviceCheckPageReqVO pageVO) {
        PageResult<BpmDeviceCheckRespVO> deviceCheckPage = BpmDeviceCheckConvert.INSTANCE.convertPage(deviceCheckMapper.selectEqpPage(pageVO));
        deviceCheckPage.getList().forEach(this::fillModule);
        deviceCheckPage.getList().forEach(this::fillFlowData);
        return dataToTableDataMap(deviceCheckPage);
    }

    private void fillFlowData(BpmDeviceCheckRespVO data) {
        if (data.getFlowData() == null) {
            data.setFlowData(new HashMap<>());
        }
        data.getFlowData().putAll(bpmVariableService.makeParams(data.getProcessInstanceId()));
    }

    /**
     * 动态数据
     */
    private BpmDeviceCheckTableRespVO dataToTableDataMap(PageResult<BpmDeviceCheckRespVO> deviceCheckPage) {
        BpmDeviceCheckTableRespVO result = new BpmDeviceCheckTableRespVO();
        List<Map<String, String>> tableDatas = new ArrayList<>();
        deviceCheckPage.getList().forEach(vo -> {
            Map<String, String> record = new LinkedHashMap<>();
            record.put("processInstanceId", vo.getProcessInstanceId());
            List<BpmDeviceCheckTableRespVO.FieldVO> tableFields = new ArrayList<>();
            // 列表要展示的列数据来源
            BpmDeviceCheckTableRespVO.PropertyVO propertyVO = BpmDeviceCheckConvert.INSTANCE.convert(vo);
            record.put("createTime", TimeUtils.Formate(propertyVO.getCreateTime()));
            BpmDeviceCheckTableRespVO.FieldVO timeLabel = new BpmDeviceCheckTableRespVO.FieldVO("createTime", "点检时间");
            tableFields.add(timeLabel);
            // 类型
            record.put("type", propertyVO.getType());
            BpmDeviceCheckTableRespVO.FieldVO typeLabel = new BpmDeviceCheckTableRespVO.FieldVO("type", "类型");
            tableFields.add(typeLabel);
            // 结果
            record.put("wrapResult", BpmPmsWrapperEnum.getName(propertyVO.getWrapResult()));
            BpmDeviceCheckTableRespVO.FieldVO wrapResultLabel = new BpmDeviceCheckTableRespVO.FieldVO("wrapResult", "点检结果");
            tableFields.add(wrapResultLabel);
            String eqpName = "";
            List<BpmDeviceCheckModuleRelationRespVO> eqps1 = propertyVO.getEqps();
            if (CollUtil.isNotEmpty(eqps1)) {
                eqpName = eqps1.get(0).getEqpName();
            }
            // 设备
            record.put("eqpName", eqpName);
            BpmDeviceCheckTableRespVO.FieldVO eqpNameLabel = new BpmDeviceCheckTableRespVO.FieldVO("eqpName", "点检设备");
            tableFields.add(eqpNameLabel);
            // 时长
            String totalTime = "";
            // 人员
            String person = "";
            Map<String, String> dataMap = propertyVO.getFlowData();
            if (StrUtil.isNotBlank(dataMap.get("pmsWorkTotalTime"))) {
                String[] times = dataMap.get("pmsWorkTotalTime").split(":");
                float totalSeconds = Convert.toFloat(times[0]) * 60 * 60 + Convert.toFloat(times[1]) * 60 + Convert.toFloat(times[2]);
                totalTime = String.format("%.1f", totalSeconds / 60);
            }else {
                if (Objects.nonNull(vo.getCreateTime()) && Objects.nonNull(vo.getEndTime())){
                    totalTime = Convert.toStr(LocalDateTimeUtil.between(vo.getCreateTime(),vo.getEndTime(), ChronoUnit.MINUTES));
                }
            }
            if (StrUtil.isNotBlank(dataMap.get("pmsJiedanUser"))) {
                person = dataMap.get("pmsJiedanUser");
            }else {
                person = vo.getDirectors();
            }
            record.put("totalTime", totalTime);
            BpmDeviceCheckTableRespVO.FieldVO totalTimeLabel = new BpmDeviceCheckTableRespVO.FieldVO("totalTime", "点检时长");
            tableFields.add(totalTimeLabel);
            record.put("person", person);
            BpmDeviceCheckTableRespVO.FieldVO personLabel = new BpmDeviceCheckTableRespVO.FieldVO("person", "点检人员");
            tableFields.add(personLabel);

            for (Map.Entry<String, Object> stringObjectEntry : vo.getTableData().entrySet()) {
                record.put(stringObjectEntry.getKey(), JSONUtil.toJsonStr(stringObjectEntry.getValue()));
                BpmDeviceCheckTableRespVO.FieldVO tempLabel = new BpmDeviceCheckTableRespVO.FieldVO(stringObjectEntry.getKey(), stringObjectEntry.getKey());
                tableFields.add(tempLabel);
            }
            result.setTableFields(tableFields);
            tableDatas.add(record);
        });
        result.setTableDatas(tableDatas);
        result.setTotal(deviceCheckPage.getTotal());
        return result;

    }

    @Override
    public PageResult<BpmDeviceCheckRespVO> getAppDeviceCheckMyPage(Long userId, BpmDeviceCheckPageReqVO pageReqVO) {
        // 根据用户id获取到拥有的角色
        List<RoleDO> rolesFind = roleService.getRolesByUserId(userId);
        // 表单保存权限
        RoleMenuDO roleMenuDO = roleMenuMapper.canUpdateForm(convertSet(rolesFind, RoleDO::getId));
        boolean canUpdateForm = Objects.nonNull(roleMenuDO);

        // 分页数据
        IPage<BpmDeviceCheckDO> page;

        List<Long> factoryTreeIds = null;
        // 获取某节点下的所有节点
        if (Objects.nonNull(pageReqVO.getFactoryTreeId())) {
            factoryTreeIds = factoryService.getFactoryTree(pageReqVO.getFactoryTreeId());
        }
        // 节点下的所有eqpIds
        List<Long> factoryEqpIds = getFactoryEqpIds(factoryTreeIds);
        if (Objects.nonNull(factoryEqpIds) && factoryEqpIds.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(convertSet(rolesFind, RoleDO::getCode));
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = deviceCheckMapper.selectAdminAppPage(pageReqVO, pageReqVO.getWrapResult(), factoryEqpIds);
        } else {
            // 已完成标识
            boolean completeFlag = 已完成.getId().equals(pageReqVO.getWrapResult());
            page = deviceCheckMapper.selectAppPage(pageReqVO, pageReqVO.getWrapResult(), completeFlag, factoryEqpIds);
        }
        // 允许修改表单标识
        boolean canUpdateFormFlag = isAdmin || canUpdateForm;
                PageResult<BpmDeviceCheckRespVO> myPage = getMyPage(userId, page, pageReqVO);
        myPage.getList().forEach(o -> o.setAdminFlag(canUpdateFormFlag));
        return myPage;
    }

    @Override
    public PageResult<BpmDeviceCheckRespVO> getWebDeviceCheckMyPage(Long userId, BpmDeviceCheckPageReqVO pageReqVO) {
        Set<Long> treeIds = treeIds(pageReqVO.getBpmProcessTreeId());
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 工厂下的所有eqpIds
        List<Long> factoryEqpIds = getFactoryEqpIds(pageReqVO.getFactoryTreeIds());
        if (Objects.nonNull(factoryEqpIds) && factoryEqpIds.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        Set<Long> relationIds = null;
        // 如果传了点检异常标识
        if (Objects.nonNull(pageReqVO.getCheckAbnormal())) {
            relationIds = deviceCheckFormExtraMapper.selectAbnormalList().stream()
                    .map(DeviceCheckFormExtraDO::getRelationId).collect(Collectors.toSet());
        }
        // 分页数据
        IPage<BpmDeviceCheckDO> page;
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = deviceCheckMapper.selectAdminWebPage(pageReqVO, pageReqVO.getWrapResult(), treeIds,
                    factoryEqpIds, relationIds, pageReqVO.getCheckAbnormal());
        } else {
            page = deviceCheckMapper.selectWebPage(pageReqVO, pageReqVO.getWrapResult(), treeIds, factoryEqpIds,
                    userId, relationIds, pageReqVO.getCheckAbnormal());
        }
        PageResult<BpmDeviceCheckRespVO> myPage = getMyPage(userId, page, pageReqVO);
        // 根据用户id获取到拥有的角色
        List<RoleDO> rolesFind = roleService.getRolesByUserId(userId);
        // 表单保存权限
        RoleMenuDO roleMenuDO = roleMenuMapper.canUpdateForm(convertSet(rolesFind, RoleDO::getId));
        boolean canUpdateForm = Objects.nonNull(roleMenuDO);
        // 允许修改表单标识
        boolean canUpdateFormFlag = isAdmin || canUpdateForm;
        myPage.getList().forEach(o -> o.setAdminFlag(canUpdateFormFlag));
        return myPage;
    }

    public PageResult<BpmDeviceCheckRespVO> getMyPage(Long userId, IPage<BpmDeviceCheckDO> page, BpmDeviceCheckPageReqVO pageReqVO) {

        PageResult<BpmDeviceCheckRespVO> deviceCheckPage;

        deviceCheckPage = BpmDeviceCheckConvert.INSTANCE.convertPage2(page);

        //基础条件先填充
        deviceCheckPage.getList().forEach(this::fillModule);
        deviceCheckPage.getList().forEach(t -> bpmUtilService.fillDefinitionId(t));
        deviceCheckPage.getList().forEach(t -> bpmUtilService.fillTaskUsers(t, t.getProcessInstanceId(), userId));

        deviceCheckPage.getList().forEach(t -> bpmUtilService.fillIssueUser(t, userId));

        deviceCheckPage.getList().forEach(this::fillFlowData);

        // 填充当天数据
        deviceCheckPage.getList().forEach(this::fillTodayData);

        deviceCheckPage.getList().forEach(this::fillRelation);

        return deviceCheckPage;
    }

    /**
     * 填充关联工单信息
     *
     * @param vo
     */
    public void fillRelation(BpmDeviceCheckRespVO vo) {
        String relationProcessInstanceId = vo.getRelationProcessInstanceId();
        if (StrUtil.isNotBlank(relationProcessInstanceId)) {
            List<BpmDeviceRepairDO> repairDOS = deviceRepairMapper.selectByInstance(relationProcessInstanceId);
            for (BpmDeviceRepairDO repairDO : repairDOS) {
                ProcessInstanceIdVO processInstanceIdVO = new ProcessInstanceIdVO();
                BeanUtil.copyProperties(repairDO, processInstanceIdVO);
                vo.setRelation(processInstanceIdVO);
            }
        }
    }

    public void fillModule(BpmDeviceCheckRespVO pageReqVO) {
        try {
            BpmDeviceCheckModuleRelationDO req = new BpmDeviceCheckModuleRelationDO();
            req.setDeviceCheckId(pageReqVO.getId());
            BpmDeviceCheckModuleRelationPageReqVO p = new BpmDeviceCheckModuleRelationPageReqVO();
            p.setDeviceCheckId(pageReqVO.getId());
            PageResult<BpmDeviceCheckModuleRelationDO> list = bpmDeviceCheckModuleRelationMapper.selectPage(p);
            pageReqVO.setEqps(BpmDeviceCheckModuleRelationConvert.INSTANCE.convertList(list.getList()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 填充是否当天数据
     *
     * @param data
     */
    public void fillTodayData(BpmDeviceCheckRespVO data) {
        // 设置是否当天数据
        if (Objects.nonNull(data.getCreateTime())) {
            LocalDateTime todayStart = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
            LocalDateTime todayEnd = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
            data.setTodayData(LocalDateTimeUtil.isIn(data.getCreateTime(), todayStart, todayEnd));
        }
    }


    @Override
    public List<BpmDeviceCheckDO> getDeviceCheckList(BpmDeviceCheckExportReqVO exportReqVO) {
        return deviceCheckMapper.selectList(exportReqVO);
    }

    @Override
    public void getDeviceCheckListExport(HttpServletResponse response, BpmDeviceCheckExportReqVO exportReqVO) throws IOException {
        exportReqVO.setPageNo(1);
        exportReqVO.setPageSize(Integer.MAX_VALUE);
        Long userId = getLoginUserId();
        Set<Long> treeIds = treeIds(exportReqVO.getBpmProcessTreeId());
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 工厂下的所有eqpIds
        List<Long> factoryEqpIds = getFactoryEqpIds(exportReqVO.getFactoryTreeIds());
        if (Objects.nonNull(factoryEqpIds) && factoryEqpIds.isEmpty()) {
            return;
        }
        // 分页数据
        IPage<BpmDeviceCheckDO> page;
        BpmDeviceCheckPageReqVO convert = BpmDeviceCheckConvert.INSTANCE.convert(exportReqVO);
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = deviceCheckMapper.selectAdminWebPage(convert, convert.getWrapResult(), treeIds, factoryEqpIds, null, null);
        } else {
            page = deviceCheckMapper.selectWebPage(convert, convert.getWrapResult(), treeIds, factoryEqpIds, userId, null, null);
        }
        List<BpmTaskExcelVo> excelVos = new CopyOnWriteArrayList<>(BpmUtilServiceConvert.INSTANCE.convertCheckList(page.getRecords()));
        String uuid = UUID.randomUUID().toString();
        try {
            bpmUtilService.exportTask(PROCESS_KEY, BpmPmsLedgerEnum.check, response, uuid, excelVos);
        } finally {
            try {
                FileUtils.deleteDirectory(new File("ledger-export/" + uuid));
            } catch (Exception e) {

            }
            try {
                FileUtils.delete(new File("ledger-export/" + uuid + ".zip"));
            } catch (Exception e) {

            }
        }
    }

    private void validateCheckExists(Long id) {
        if (deviceCheckMapper.selectById(id) == null) {
            throw ServiceExceptionUtil.exception(DEVICE_REPAIR_NOT_EXISTS);
        }
    }

    @Override
    public void updateCheckResult(Long id, Integer result) {
        validateCheckExists(id);
        deviceCheckMapper.updateById(new BpmDeviceCheckDO().setId(id).setResult(result));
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

    /**
     * 获取工厂层级下的所有eqpId
     *
     * @param factoryTreeIds
     * @return
     */
    private List<Long> getFactoryEqpIds(List<Long> factoryTreeIds) {
        if (Objects.isNull(factoryTreeIds)) {
            return null;
        }
        List<EqpDO> eqpDOS = eqpMapper.selectEqpList(new EqpExportReqVo().setTreeIds(factoryTreeIds));
        return eqpDOS.stream().map(EqpDO::getId).collect(Collectors.toList());
    }

    @Override
    public List<BpmDeviceCheckCountVO> getWebDeviceCheckMyListCount(Long userId, Long processTreeId, Boolean displayFlag) {

        List<BpmDeviceCheckCountVO> counts = new ArrayList<>();

        Set<Long> treeIds = treeIds(processTreeId);
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 判断角色中有无管理员
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);

        Arrays.asList(BpmPmsWrapperEnum.values()).forEach(v -> {
            BpmDeviceCheckCountVO count = new BpmDeviceCheckCountVO();
            List<BpmDeviceCheckDO> all;
            // 如果是管理员 查全部
            if (isAdmin) {
                all = deviceCheckMapper.selectAdminWebMyAll(v.getId(), treeIds, displayFlag);
            } else {
                all = deviceCheckMapper.selectWebMyAll(v.getId(), treeIds, displayFlag);
            }
            count.setId(v.getId());
            count.setDesc(v.getDesc());
            count.setCount((Convert.toLong(all.size())));

            counts.add(count);
        });

        return counts;
    }


    @Resource
    @Lazy
    private BpmVariableService bpmVariableService;

    @Override
    public void updateFinishResult(BpmProcessInstanceResultEvent event) {
//        bpmVariableService.makeParams(event.getId());

        List<BpmDeviceCheckDO> checkDOList = deviceCheckMapper.selectByInstance(event.getId());
        checkDOList.forEach(bpmDeviceCheckDO -> {
//            bpmDeviceCheckDO.setResult(event.getResult());
            //拒绝的工单也要设置为已完成
//            if (BpmProcessInstanceResultEnum.APPROVE.getResult().equals(event.getResult())) {
//            bpmDeviceCheckDO.setWrapResult(BpmPmsWrapperEnum.已完成.getId());
//            bpmDeviceCheckDO.setEndTime(LocalDateTime.now());
//            }
            deviceCheckMapper.updateById(bpmDeviceCheckDO);
            deviceCheckMapper.update(new LambdaUpdateWrapper<BpmDeviceCheckDO>()
                    .eq(BpmDeviceCheckDO::getId,bpmDeviceCheckDO.getId())
                    .set(BpmDeviceCheckDO::getResult,event.getResult())
                    .set(BpmDeviceCheckDO::getWrapResult,BpmPmsWrapperEnum.已完成.getId())
                    .set(BpmDeviceCheckDO::getEndTime,LocalDateTime.now()));
        });
    }

    @Override
    public void updateFormVariable(String processInstanceId, Map<String, Object> newVariables) {
        List<BpmDeviceCheckDO> checkDOList = deviceCheckMapper.selectByInstance(processInstanceId);
        checkDOList.forEach(bpmDeviceCheckDO -> {
            Map<String, Object> processInstanceVariables = null;
            try {
                processInstanceVariables = JsonUtils.parseObject(bpmDeviceCheckDO.getFormData(), HashMap.class);
            } catch (Exception e) {

            }
            if (processInstanceVariables == null) {
                processInstanceVariables = new HashMap<>();
            }
            processInstanceVariables.putAll(newVariables);

//            bpmDeviceCheckDO.setFormData(JsonUtils.toJsonString(newVariables));
//            deviceCheckMapper.updateById(bpmDeviceCheckDO);
            deviceCheckMapper.update(new LambdaUpdateWrapper<BpmDeviceCheckDO>()
                    .eq(BpmDeviceCheckDO::getId,bpmDeviceCheckDO.getId())
                    .set(BpmDeviceCheckDO::getFormData,JsonUtils.toJsonString(newVariables)));
        });
    }


    @Override
    public void updateTakeWrapResult(String taskId,String processInstanceId) {
        List<BpmDeviceCheckDO> deviceCheckDOList = deviceCheckMapper.selectByInstance(processInstanceId);
        deviceCheckDOList.forEach(deviceCheckDO->{
            if (已接单.getId().equals(deviceCheckDO.getWrapResult())){
                return;
            }
            TaskQuery taskQuery = taskService.createTaskQuery().taskId(taskId);
            List<? extends Task> tasks = taskQuery.list();
            Set<String> jiedanKeys = bpmUtilService.getJiedanKeys();
            tasks.forEach(task -> {
                if (jiedanKeys.contains(task.getName())) {
//                    deviceCheckDO.setWrapResult(已接单.getId());
//                    deviceCheckMapper.updateById(deviceCheckDO);
                    deviceCheckMapper.update(new LambdaUpdateWrapper<BpmDeviceCheckDO>()
                            .eq(BpmDeviceCheckDO::getId,deviceCheckDO.getId())
                            .set(BpmDeviceCheckDO::getWrapResult,已接单.getId()));
                }
            });
            // 更改设备状态
            changeStatusByPosition(processInstanceId,START);
        });

    }

    /**
     * 如果是回退 先置为未结单 然后在去回退的节点判断这个节点是接单的节点还是其他的节点
     * 接单的节点保持未结单的状态 其他节点置为处理中的状态
     *
     * @param processInstanceId
     */
    @Override
    public void backTakeWrapResult(String processInstanceId) {
        List<BpmDeviceCheckDO> deviceCheckDOList = deviceCheckMapper.selectByInstance(processInstanceId);
        if (deviceCheckDOList == null || deviceCheckDOList.size() == 0) {
            return;
        }
        deviceCheckDOList.forEach(deviceCheckDO -> {
//            deviceCheckDO.setWrapResult(未接单.getId());
//            deviceCheckMapper.updateById(deviceCheckDO);
            deviceCheckMapper.update(new LambdaUpdateWrapper<BpmDeviceCheckDO>()
                    .eq(BpmDeviceCheckDO::getId,deviceCheckDO.getId())
                    .set(BpmDeviceCheckDO::getWrapResult,未接单.getId()));
        });
    }

    @Override
    public void assignTakeWrapResult(TaskEntity entity) {
        List<BpmDeviceCheckDO> deviceCheckDOList = deviceCheckMapper.selectByInstance(entity.getProcessInstanceId());
        if (deviceCheckDOList == null || deviceCheckDOList.size() == 0) {
            return;
        }
        // 如果将要指派的任务 不是接单的节点 就是在处理中 wrapResult为1
        if (!bpmUtilService.getJiedanKeys().contains(entity.getName())) {
            deviceCheckDOList.forEach(deviceCheckDO -> {
//                deviceCheckDO.setWrapResult(已接单.getId());
//                deviceCheckMapper.updateById(deviceCheckDO);
                deviceCheckMapper.update(new LambdaUpdateWrapper<BpmDeviceCheckDO>()
                        .eq(BpmDeviceCheckDO::getId,deviceCheckDO.getId())
                        .set(BpmDeviceCheckDO::getWrapResult,已接单.getId()));
            });
        }

    }


    @Override
    public List<BpmDeviceCheckCountVO> getAppDeviceCheckMyCount(Long userId, BpmDeviceIdReqVo pageVO) {
        List<BpmDeviceCheckCountVO> counts = new ArrayList<>();
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 判断角色中有无管理员
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        List<Long> factoryTreeIds = null;
        // 获取某节点下的所有节点
        if (Objects.nonNull(pageVO.getFactoryTreeId())) {
            factoryTreeIds = factoryService.getFactoryTree(pageVO.getFactoryTreeId());
        }
        // 节点下的所有eqpIds
        List<Long> factoryEqpIds = getFactoryEqpIds(factoryTreeIds);
        Arrays.asList(BpmPmsWrapperEnum.values()).forEach(v -> {
            BpmDeviceCheckCountVO count = new BpmDeviceCheckCountVO();
            Long all;
            // 传入工厂节点 && 没有任何设备
            if (Objects.nonNull(factoryEqpIds) && factoryEqpIds.isEmpty()) {
                all = 0L;
            } else {
                // 如果是管理员 查全部
                if (isAdmin) {
                    all = deviceCheckMapper.selectAdminAppMyAllNew(pageVO.getEqpId(), v.getId(), factoryEqpIds);
                } else {
                    // 完成标识
                    boolean completeFlag = 已完成.getId().equals(v.getId());
                    all = deviceCheckMapper.selectAppMyAllNew(pageVO.getEqpId(), v.getId(), completeFlag, factoryEqpIds);
                }
            }
            count.setId(v.getId());
            count.setDesc(v.getDesc());
            count.setCount(all);
            counts.add(count);
        });

        return counts;
    }

    @Override
    @DataPermission(enable = false)
    public void updateDirectorByInstanceId(String processInstanceId) {
        List<BpmDeviceCheckDO> list = deviceCheckMapper.selectByInstance(processInstanceId);
        Map<String, Set<Long>> directorsKeysMap = bpmUtilService.getDirectorsKeys();
        Set<String> directorsKeys = directorsKeysMap.keySet();
        Set<Long> directorIds = new HashSet<>();
        for (BpmDeviceCheckDO bpmDeviceCheckDO : list) {
            // 点检保养责任人为接单人  维修责任人为接单人和他的班长  去重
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
//                bpmDeviceCheckDO.setDirector(StrUtil.isNotBlank(join) ? join : "暂无");
                deviceCheckMapper.update(new LambdaUpdateWrapper<BpmDeviceCheckDO>()
                        .eq(BpmDeviceCheckDO::getId,bpmDeviceCheckDO.getId())
                        .set(BpmDeviceCheckDO::getDirector,StrUtil.isNotBlank(join) ? join : "暂无"));
            }
//            deviceCheckMapper.updateById(bpmDeviceCheckDO);

        }
    }

    /**
     * 工单完成时插入
     *
     * @param processInstanceId
     */
    @Override
    @TenantIgnore
    public void insertTaskTimeCost(String processInstanceId) {
        List<BpmDeviceCheckDO> list = deviceCheckMapper.selectByInstance(processInstanceId);
        for (BpmDeviceCheckDO bpmDeviceCheckDO : list) {
            BpmDeviceCheckModuleRelationDO eqpRelation = bpmDeviceCheckModuleRelationMapper.selectByRelationId(bpmDeviceCheckDO.getId());
            List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(processInstanceId);
            List<TaskTimeConsumeDO> insertList = new ArrayList<>();
            for (BpmTaskRespVO task : tasks) {
                if (BpmProcessInstanceDeleteReasonEnum.isTaskDoneUser(task.getReason())
                        && Objects.nonNull(task.getEndTime())) {
                    TaskTimeConsumeDO taskTimeConsumeDO = new TaskTimeConsumeDO();
                    taskTimeConsumeDO.setEqpId(eqpRelation.getEqpId());
                    taskTimeConsumeDO.setRelationId(bpmDeviceCheckDO.getId());
                    taskTimeConsumeDO.setType("点检");
                    taskTimeConsumeDO.setProcessInstanceId(bpmDeviceCheckDO.getProcessInstanceId());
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
            taskTimeConsumeMapper.deleteByInstanceId(bpmDeviceCheckDO.getProcessInstanceId());
            taskTimeConsumeMapper.insertBatch(insertList);
        }
    }

    /**
     * 修改需要展示的记录
     *
     * @param ids
     * @param displayFlag
     * @return
     */
    @Override
    public Boolean updateDisplay(List<Long> ids, Boolean displayFlag) {
        LambdaUpdateWrapper<BpmDeviceCheckDO> updateWrapper = new LambdaUpdateWrapper<>();
        if (CollUtil.isNotEmpty(ids)) {
            updateWrapper.in(BpmDeviceCheckDO::getId, ids);
            updateWrapper.set(BpmDeviceCheckDO::getDisplayFlag, displayFlag);
            deviceCheckMapper.update(updateWrapper);
        }
        List<BpmDeviceCheckDO> list = deviceCheckMapper.selectBatchIds(ids);
        list.forEach(o->{
            Map<String, Object> param = new HashMap<>();
            param.put("displayFlag",o.getDisplayFlag());
            bpmUtilService.mqSecondProcess(o.getProcessInstanceId(),CHANGEDISPLAY.getType(),param);
        });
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
        LambdaQueryWrapperX<TaskTimeConsumeDO> wrapper = new LambdaQueryWrapperX<>();
        wrapper.eq(TaskTimeConsumeDO::getRelationId, id);
        wrapper.eq(TaskTimeConsumeDO::getType, "点检");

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
            BpmDeviceCheckDO bpmDeviceCheckDO = deviceCheckMapper.selectById(relationId);
            bpmDeviceCheckDO.setCreateTime(list.get(0).getCreateTime());
            bpmDeviceCheckDO.setEndTime(list.get(list.size() - 1).getEndTime());
            bpmDeviceCheckDO.setUpdateTimeFlag(true);
            deviceCheckMapper.updateById(bpmDeviceCheckDO);

            // 修改bpm_device_check_module_relation
            BpmDeviceCheckModuleRelationDO moduleRelationDO = bpmDeviceCheckModuleRelationMapper.selectByRelationId(relationId);
            moduleRelationDO.setCreateTime(list.get(0).getCreateTime());
            bpmDeviceCheckModuleRelationMapper.updateById(moduleRelationDO);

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
            // 修改 bpm_device_check_form_extra
            bpmUtilService.updateFormExt(processInstanceId);

            // 修改 ACT_HI_TASKINST 时长
            for (TaskTimeConsumeDO task : list) {
                if (Objects.nonNull(task.getCreateTime()) && Objects.nonNull(task.getEndTime())) {
                    Duration between = LocalDateTimeUtil.between(task.getCreateTime(), task.getEndTime());
                    deviceCheckMapper.updateActHiTaskInst(processInstanceId, task.getTaskName(), task.getCreateTime(),
                            task.getEndTime(), between.toMillis());

                }
            }
            bpmUtilService.mqSecondProcess(processInstanceId, MqTypeEnum.TIMECOST2.getType());
        }
        return true;
    }

    @Override
    public void changeStatusByPosition(String processInstanceId,String position) {
        List<BpmDeviceCheckDO> list = deviceCheckMapper.selectByInstance(processInstanceId);
        list.forEach(o->{
            BpmDeviceCheckModuleRelationDO relation = bpmDeviceCheckModuleRelationMapper.selectByRelationId(o.getId());
            EqpDO eqpDO = eqpMapper.selectById(relation.getEqpId());
            if (Objects.isNull(eqpDO)){
                return;
            }
            // 点检下状态流转所有配置
            List<EqpStatusConfig> allStatusConfig = bpmUtilService.getAllStatusConfig();
            // 保留点检的状态流转配置
            allStatusConfig.removeIf(config->!Objects.equals("点检",config.getType()));
            for (EqpStatusConfig config : allStatusConfig) {
                // 如果设置了设备类型 && 不包含当前设备 跳过
                if (CollUtil.isNotEmpty(config.getCategory()) && !config.getCategory().contains(eqpDO.getCategory())){
                    continue;
                }
                // 变化位置不同
                if (!StrUtil.equalsIgnoreCase(position,config.getPosition())){
                    continue;
                }
                statusApi.changeStatusByLogic(relation.getEqpId(),config.getLogicName());
            }
        });
    }

    @Override
    public void changeStatus(String processInstanceId, String logic) {
        List<BpmDeviceCheckDO> list = deviceCheckMapper.selectByInstance(processInstanceId);
        list.forEach(o->{
            BpmDeviceCheckModuleRelationDO relation = bpmDeviceCheckModuleRelationMapper.selectByRelationId(o.getId());
            statusApi.changeStatusByLogic(relation.getEqpId(),logic);
        });
    }

    @Override
    public PageResult<BpmCheckSimpleRespVO> getPageOuter(BpmDeviceCheckPageReqVO pageVO) {
        // TODO 鉴权当前用户拥有设备权限

        Page<BpmDeviceCheckDO> page = deviceCheckMapper.getPageByEqpId(pageVO);
        EqpDO eqpDO = eqpMapper.selectById(pageVO.getEqpId());
        List<BpmCheckSimpleRespVO> list = new ArrayList<>();
        for (BpmDeviceCheckDO record : page.getRecords()) {
            BpmCheckSimpleRespVO res = buildSimpleRespVo(record, eqpDO.getEqpName());
            list.add(res);
        }
        PageResult<BpmCheckSimpleRespVO> result = new PageResult<>();
        result.setTotal(page.getTotal());
        result.setList(list);
        return result;
    }

    /**
     * 构建返回vo
     * @param record
     * @param eqpName
     * @return
     */
    private BpmCheckSimpleRespVO buildSimpleRespVo(BpmDeviceCheckDO record,String eqpName){
        BpmCheckSimpleRespVO res = new BpmCheckSimpleRespVO();
        res.setEqpName(eqpName);
        res.setDirector(record.getDirector());
        res.setCreateTime(record.getCreateTime());
        res.setType(record.getType());
        res.setTaskStatus(BpmPmsWrapperEnum.getName(record.getWrapResult()));
        res.setTaskResult(BpmProcessInstanceResultEnum.getName(record.getResult()));
        res.setProcessInstanceId(record.getProcessInstanceId());
        res.setWorkPeriod(bpmUtilService.getWorkPeriod(res.getProcessInstanceId()));
        return res;
    }

}
