package com.cczn.pms.module.bpm.service.bpmdevicemaintanence;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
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
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo.BpmDeviceMaintanenceModuleRelationPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo.BpmDeviceMaintanenceModuleRelationRespVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.ProcessInstanceIdVO;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceIdReqVo;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmTaskExcelVo;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.convert.bpmdevicemaintanence.BpmDeviceMaintanenceConvert;
import com.cczn.pms.module.bpm.convert.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationConvert;
import com.cczn.pms.module.bpm.convert.bpmutilservice.BpmUtilServiceConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmProcessInstanceExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmTaskExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence.BpmDeviceMaintanenceMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplan.MaintanencePlanMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmProcessInstanceExtMapper;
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
import com.cczn.pms.module.system.controller.admin.dict.vo.data.DictDataExportReqVO;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpExportReqVo;
import com.cczn.pms.module.system.dal.dataobject.dict.DictDataDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleDO;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleMenuDO;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.permission.RoleMenuMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusDefinitionMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusModelMapper;
import com.cczn.pms.module.system.dal.mysql.user.AdminUserMapper;
import com.cczn.pms.module.system.enums.permission.RoleCodeEnum;
import com.cczn.pms.module.system.service.dict.DictDataService;
import com.cczn.pms.module.system.service.factory.FactoryServiceImpl;
import com.cczn.pms.module.system.service.permission.RoleService;
import com.cczn.pms.module.system.service.user.AdminUserService;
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
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.framework.common.util.collection.CollectionUtils.convertSet;
import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.BPM_EQP_NOT_EXIST;
import static com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanWrapperEnum.完成;
import static com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanWrapperEnum.超期完成;
import static com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum.*;
import static com.cczn.pms.module.bpm.enums.definition.MqTypeEnum.CHANGEDISPLAY;

/**
 * BPM 机器保养工作流 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class BpmDeviceMaintanenceServiceImpl implements BpmDeviceMaintanenceService {
    /**
     * device maintanence 对应的流程定义 KEY
     */
    public static final String PROCESS_KEY = "process_maintanence_type";

    @Resource
    private BpmDeviceMaintanenceMapper deviceMaintanenceMapper;

    @Resource
    private TaskService taskService;

    @Resource
    private BpmDeviceMaintanenceModuleRelationMapper bpmDeviceMaintanenceModuleRelationMapper;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private BpmProcessTreeMapper bpmProcessTreeMapper;

    @Resource
    private BpmProcessInstanceExtMapper bpmProcessInstanceExtMapper;

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Resource
    private ProcessInstanceUserRelationService processInstanceUserRelationService;

    @Resource
    private AdminUserService userService;

    @Resource
    private BpmTaskService bpmTaskService;

    @Resource
    private AdminUserMapper adminUserMapper;

    @Resource
    private BpmUtilServiceImpl bpmUtilService;

    @Resource
    private DictDataService dictDataService;

    @Resource
    private RoleService roleService;

    @Resource
    private FactoryServiceImpl factoryService;

    @Resource
    private MaintanencePlanMapper maintanencePlanMapper;

    @Resource
    private TaskTimeConsumeMapper taskTimeConsumeMapper;

    @Resource
    private BpmDeviceRepairMapper deviceRepairMapper;

    @Resource
    private BpmTaskExtMapper bpmTaskExtMapper;

    @Resource
    private EqpStatusModelMapper statusModelMapper;

    @Resource
    private EqpStatusDefinitionMapper eqpStatusDefinitionMapper;

    @Resource
    private StatusApi statusApi;

    @Resource
    private RoleMenuMapper roleMenuMapper;

    public static final String START = "start";

    public static final String END = "end";


    private void fillAppMaintanence(Long userId, BpmDeviceMaintanenceCreateReqVO createReqVO) {
        BpmProcessTreeDO treeDO = bpmProcessTreeMapper.selectById(createReqVO.getProcessTreeId());
        if (treeDO == null) {
            treeDO = bpmProcessTreeMapper.selectByName(PROCESS_KEY, createReqVO.getType());
            if (Objects.isNull(treeDO)){
                throw exception(PROCESS_TREE_NOT_EXISTS);
            }
        }
        createReqVO.setType(treeDO.getDictValue());
        createReqVO.setProcessTreeId(treeDO.getId());
        createReqVO.setReason("");
        createReqVO.setUserId(userId);
    }

    private Map<String, Object> addVariables(List<BpmDeviceMaintanenceModuleRelationDO> relations, String instanceId,
                                             LocalDateTime scheduleTime) {
        Map<String, Object> processInstanceVariables = new HashMap<>();
        List<String> eqpNames =
                relations.stream().map(BpmDeviceMaintanenceModuleRelationDO::getEqpName).collect(Collectors.toList());
        String pmsEqpNames = String.join(",", eqpNames);

        processInstanceVariables.put("pmsEqpNames", pmsEqpNames);
        processInstanceVariables.put("pmsInstanceId", instanceId);
        if (!relations.isEmpty()) {
            processInstanceVariables.put("EQP", relations.get(0).getEqpId());
        }
        processInstanceVariables.put("scheduleTime", LocalDateTimeUtil.format(scheduleTime, "yyyy-MM-dd HH:mm:ss"));
        return processInstanceVariables;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @DataPermission(enable = false) // 避免获取不到用户信息
    public Long createDeviceMaintanence(Long userId, BpmDeviceMaintanenceCreateReqVO createReqVO) {
        fillAppMaintanence(userId, createReqVO);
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
        EqpDO eqp = eqpMapper.selectOne("id", _eqpId);
        if (eqp == null) {
            throw exception(BPM_EQP_NOT_EXIST);
        }
        createReqVO.setReason(eqp.getEqpName() + "的" + createReqVO.getType() + "单");


        // 插入 OA 请假单
        BpmDeviceMaintanenceDO deviceMaintanence =
                BpmDeviceMaintanenceConvert.INSTANCE.convert(createReqVO).setUserId(userId).setResult(BpmProcessInstanceResultEnum.PROCESS.getResult()).setBpmProcessTreeId(createReqVO.getProcessTreeId());
        deviceMaintanence.setCreator(String.valueOf(userId));
        deviceMaintanence.setUpdater(String.valueOf(userId));
        deviceMaintanence.setWrapResult(未接单.getId());
        deviceMaintanenceMapper.insert(deviceMaintanence);

        List<BpmDeviceMaintanenceModuleRelationDO> relations = new ArrayList<>();
        createReqVO.getEqpIds().forEach(eqpId -> {
            EqpDO find = eqpMapper.selectById(eqpId);
            BpmDeviceMaintanenceModuleRelationDO relation = new BpmDeviceMaintanenceModuleRelationDO();
            relation.setDeviceMaintanenceId(deviceMaintanence.getId());
            relation.setEqpId(eqpId);
            relation.setEqpName(find.getEqpName());
            relations.add(relation);
        });

        bpmDeviceMaintanenceModuleRelationMapper.insertBatch(relations);

        String processInstanceId = processInstanceApi.createProcessInstance(userId, createReqVO.getTreeNodeBindId(), createReqVO.getProcessTreeId(), new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(createReqVO.getFlowKey()).setVariables(processInstanceVariables).setBusinessKey(String.valueOf(deviceMaintanence.getId())));

        Set<Long> userIds = bpmUtilService.getUserIds(processInstanceId);

        processInstanceUserRelationService.createMany(processInstanceId, userIds);

        Map<String, Object> addVariables = addVariables(relations, processInstanceId, createReqVO.getScheduleTime());
        processInstanceVariables.putAll(addVariables);

        processInstanceService.addProcessInstanceFormVariables(processInstanceId, processInstanceVariables);

        // 将工作流的编号，更新到 单中
        deviceMaintanence.setProcessInstanceId(processInstanceId).setFormData(JsonUtils.toJsonString(processInstanceVariables));
        deviceMaintanenceMapper.updateById(deviceMaintanence);


        bpmUtilService.newNotificationMessage(processInstanceId,
                BpmDeviceMaintanenceModuleRelationConvert.INSTANCE.convertList03(relations),
                未接单.getId(),false);
        return deviceMaintanence.getId();
    }


    @Override
    public void updateDeviceMaintanence(BpmDeviceMaintanenceUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceMaintanenceExists(updateReqVO.getId());
        // 更新
        BpmDeviceMaintanenceDO updateObj = BpmDeviceMaintanenceConvert.INSTANCE.convert(updateReqVO);
        deviceMaintanenceMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceMaintanence(Long id, Boolean batchFlag) {
        if (!batchFlag) {
            // 校验存在
            validateDeviceMaintanenceExists(id);
        }
        BpmDeviceMaintanenceDO find = deviceMaintanenceMapper.selectById(id);
        // 删除
        deviceMaintanenceMapper.deleteById(id);
        taskTimeConsumeMapper.deleteByTypeAndId("保养", id);
        // 删除报表数据
        if (Objects.nonNull(find)) {
            // 更新设备状态
            changeStatusByPosition(find.getProcessInstanceId(), END);
            bpmUtilService.mqSecondProcess(find.getProcessInstanceId(), MqTypeEnum.DELETE.getType());
        }
    }

    private void validateDeviceMaintanenceExists(Long id) {
        if (deviceMaintanenceMapper.selectById(id) == null) {
            throw exception(DEVICE_REPAIR_NOT_EXISTS);
        }
    }

    @Override
    public BpmDeviceMaintanenceDO getDeviceMaintanence(Long id) {
        return deviceMaintanenceMapper.selectById(id);
    }


    @Override
    public List<BpmDeviceMaintanenceDO> getDeviceMaintanenceList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return deviceMaintanenceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<BpmDeviceMaintanenceRespVO> getDeviceMaintanencePage(BpmDeviceMaintanencePageReqVO pageReqVO) {
        PageResult<BpmDeviceMaintanenceRespVO> deviceMaintanencePage = BpmDeviceMaintanenceConvert.INSTANCE.convertPage(deviceMaintanenceMapper.selectPage(pageReqVO));
        deviceMaintanencePage.getList().forEach(this::fillModule);
        return deviceMaintanencePage;
    }

    @Override
    public PageResult<BpmDeviceMaintanenceRespVO> getDeviceMaintanenceLedgerPage(BpmDeviceMaintanencePageReqVO pageReqVO) {
        PageResult<BpmDeviceMaintanenceRespVO> deviceMaintanencePage = BpmDeviceMaintanenceConvert.INSTANCE.convertPage(deviceMaintanenceMapper.selectEqpPage(pageReqVO));
        deviceMaintanencePage.getList().forEach(this::fillModule);
        deviceMaintanencePage.getList().forEach(this::fillFlowData);
        return deviceMaintanencePage;
    }

    @Override
    public BpmDeviceMaintanenceTableRespVO getDeviceMaintanenceLedgerPageNew(BpmDeviceMaintanencePageReqVO pageVO) {
        PageResult<BpmDeviceMaintanenceRespVO> deviceMaintanencePage = BpmDeviceMaintanenceConvert.INSTANCE.convertPage(deviceMaintanenceMapper.selectEqpPage(pageVO));
        deviceMaintanencePage.getList().forEach(this::fillModule);
        deviceMaintanencePage.getList().forEach(this::fillFlowData);
        return dataToTableDataMap(deviceMaintanencePage);
    }

    /**
     * 动态数据
     */
    private BpmDeviceMaintanenceTableRespVO dataToTableDataMap(PageResult<BpmDeviceMaintanenceRespVO> deviceMaintanencePage) {
        BpmDeviceMaintanenceTableRespVO result = new BpmDeviceMaintanenceTableRespVO();
        List<Map<String, String>> tableDatas = new ArrayList<>();
        deviceMaintanencePage.getList().forEach(vo -> {
            Map<String, String> record = new LinkedHashMap<>();
            record.put("processInstanceId", vo.getProcessInstanceId());
            List<BpmDeviceMaintanenceTableRespVO.FieldVO> tableFields = new ArrayList<>();
            // 列表要展示的列数据来源
            BpmDeviceMaintanenceTableRespVO.PropertyVO propertyVO = BpmDeviceMaintanenceConvert.INSTANCE.convert(vo);
            record.put("createTime", TimeUtils.Formate(propertyVO.getCreateTime()));
            BpmDeviceMaintanenceTableRespVO.FieldVO timeLabel = new BpmDeviceMaintanenceTableRespVO.FieldVO("createTime", "保养时间");
            tableFields.add(timeLabel);
            // 类型
            record.put("type", propertyVO.getType());
            BpmDeviceMaintanenceTableRespVO.FieldVO typeLabel = new BpmDeviceMaintanenceTableRespVO.FieldVO("type", "类型");
            tableFields.add(typeLabel);
            // 结果
            record.put("wrapResult", BpmPmsWrapperEnum.getName(propertyVO.getWrapResult()));
            BpmDeviceMaintanenceTableRespVO.FieldVO wrapResultLabel = new BpmDeviceMaintanenceTableRespVO.FieldVO("wrapResult", "保养结果");
            tableFields.add(wrapResultLabel);
            String eqpName = "";
            List<BpmDeviceMaintanenceModuleRelationRespVO> eqps1 = propertyVO.getEqps();
            if (CollUtil.isNotEmpty(eqps1)) {
                eqpName = eqps1.get(0).getEqpName();
            }
            // 设备
            record.put("eqpName", eqpName);
            BpmDeviceMaintanenceTableRespVO.FieldVO eqpNameLabel = new BpmDeviceMaintanenceTableRespVO.FieldVO("eqpName", "保养设备");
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
            }
            if (StrUtil.isNotBlank(dataMap.get("pmsJiedanUser"))) {
                person = dataMap.get("pmsJiedanUser");
            }
            record.put("totalTime", totalTime);
            BpmDeviceMaintanenceTableRespVO.FieldVO totalTimeLabel = new BpmDeviceMaintanenceTableRespVO.FieldVO("totalTime", "保养时长");
            tableFields.add(totalTimeLabel);
            record.put("person", person);
            BpmDeviceMaintanenceTableRespVO.FieldVO personLabel = new BpmDeviceMaintanenceTableRespVO.FieldVO("person", "保养人员");
            tableFields.add(personLabel);

            for (Map.Entry<String, Object> stringObjectEntry : vo.getTableData().entrySet()) {
                record.put(stringObjectEntry.getKey(), JSONUtil.toJsonStr(stringObjectEntry.getValue()));
                BpmDeviceMaintanenceTableRespVO.FieldVO tempLabel = new BpmDeviceMaintanenceTableRespVO.FieldVO(stringObjectEntry.getKey(), stringObjectEntry.getKey());
                tableFields.add(tempLabel);
            }
            result.setTableFields(tableFields);
            tableDatas.add(record);
        });
        result.setTableDatas(tableDatas);
        result.setTotal(deviceMaintanencePage.getTotal());
        return result;
    }

    private void fillFlowData(BpmDeviceMaintanenceRespVO data) {
        if (data.getFlowData() == null) {
            data.setFlowData(new HashMap<>());
        }
        data.getFlowData().putAll(bpmVariableService.makeParams(data.getProcessInstanceId()));
    }


    @Override
    public PageResult<BpmDeviceMaintanenceRespVO> getAppDeviceMaintanenceMyPage(Long userId, BpmDeviceMaintanencePageReqVO pageReqVO) {
        // 根据用户id获取到拥有的角色
        List<RoleDO> rolesFind = roleService.getRolesByUserId(userId);
        // 表单保存权限
        RoleMenuDO roleMenuDO = roleMenuMapper.canUpdateForm(convertSet(rolesFind, RoleDO::getId));
        boolean canUpdateForm = Objects.nonNull(roleMenuDO);
        // 分页数据
        IPage<BpmDeviceMaintanenceDO> page;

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
            page = deviceMaintanenceMapper.selectAdminAppPage(pageReqVO, pageReqVO.getWrapResult(), factoryEqpIds);
        } else {
            // 已完成标识
            boolean completeFlag = 已完成.getId().equals(pageReqVO.getWrapResult());
            page = deviceMaintanenceMapper.selectAppPage(pageReqVO, pageReqVO.getWrapResult(), completeFlag,
                    factoryEqpIds);
        }
        // 允许修改表单标识
        boolean canUpdateFormFlag = isAdmin || canUpdateForm;
        PageResult<BpmDeviceMaintanenceRespVO> myPage = getMyPage(userId, page, pageReqVO);
        myPage.getList().forEach(o -> o.setAdminFlag(canUpdateFormFlag));
        return myPage;
    }

    @Override
    public PageResult<BpmDeviceMaintanenceRespVO> getWebDeviceMaintanenceMyPage(Long userId, BpmDeviceMaintanencePageReqVO pageReqVO) {
        Set<Long> treeIds = treeIds(pageReqVO.getBpmProcessTreeId());
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 工厂下的所有eqpIds
        List<Long> factoryEqpIds = getFactoryEqpIds(pageReqVO.getFactoryTreeIds());
        if (Objects.nonNull(factoryEqpIds) && factoryEqpIds.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        // 分页数据
        IPage<BpmDeviceMaintanenceDO> page;
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = deviceMaintanenceMapper.selectAdminWebPage(pageReqVO, pageReqVO.getWrapResult(), treeIds, factoryEqpIds);
        } else {
            page = deviceMaintanenceMapper.selectWebPage(pageReqVO, pageReqVO.getWrapResult(), treeIds, factoryEqpIds, userId);
        }
        PageResult<BpmDeviceMaintanenceRespVO> myPage = getMyPage(userId, page, pageReqVO);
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


    public PageResult<BpmDeviceMaintanenceRespVO> getMyPage(Long userId,
                                                            IPage<BpmDeviceMaintanenceDO> page, BpmDeviceMaintanencePageReqVO pageReqVO) {

        PageResult<BpmDeviceMaintanenceRespVO> deviceMaintanencePage;

        deviceMaintanencePage =
                BpmDeviceMaintanenceConvert.INSTANCE.convertPage2(page);

        //基础条件先填充
        deviceMaintanencePage.getList().forEach(this::fillModule);
        deviceMaintanencePage.getList().forEach(t -> bpmUtilService.fillDefinitionId(t));

        //填充: canApprove, canReject,canDelegate,canSaveForm 信息
        deviceMaintanencePage.getList().forEach(t -> bpmUtilService.fillTaskUsers(t, t.getProcessInstanceId(), userId));

        //填充: 提单人 信息
        //deviceMaintanencePage.getList().forEach(t -> bpmUtilService.fillIssueUser(t, userId));

        //填充：FlowData 字段信息
        //deviceMaintanencePage.getList().parallelStream().forEach(this::fillFlowData);


        //填充: 提单人 信息
        deviceMaintanencePage.getList().forEach(t -> bpmUtilService.fillIssueUser(t, userId));

        //填充：FlowData 字段信息
        deviceMaintanencePage.getList().forEach(this::fillFlowData);

        deviceMaintanencePage.getList().forEach(this::fillTodayData);

        // 填充排期时间
        deviceMaintanencePage.getList().forEach(this::fillScheduleTime);

        deviceMaintanencePage.getList().forEach(this::fillRelation);

        return deviceMaintanencePage;
    }


    /**
     * 填充关联工单信息
     *
     * @param vo
     */
    public void fillRelation(BpmDeviceMaintanenceRespVO vo) {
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

    /**
     * 填充是否当天数据
     *
     * @param data
     */
    public void fillTodayData(BpmDeviceMaintanenceRespVO data) {
        // 设置是否当天数据
        if (Objects.nonNull(data.getCreateTime())) {
            LocalDateTime todayStart = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
            LocalDateTime todayEnd = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
            data.setTodayData(LocalDateTimeUtil.isIn(data.getCreateTime(), todayStart, todayEnd));
        }
    }

    /**
     * 填充计划时间
     *
     * @param data
     */
    public void fillScheduleTime(BpmDeviceMaintanenceRespVO data) {
        MaintanencePlanDO maintanencePlanDO = maintanencePlanMapper.selectByMaintanenceId(data.getId());
        if (Objects.nonNull(maintanencePlanDO)) {
            data.setScheduleTime(DateUtil.format(maintanencePlanDO.getScheduleTime(), FORMAT_YEAR_MONTH_DAY));
        }
    }

    public void fillModule(BpmDeviceMaintanenceRespVO pageReqVO) {
        try {
            BpmDeviceMaintanenceModuleRelationDO req = new BpmDeviceMaintanenceModuleRelationDO();
            req.setDeviceMaintanenceId(pageReqVO.getId());
            BpmDeviceMaintanenceModuleRelationPageReqVO p = new BpmDeviceMaintanenceModuleRelationPageReqVO();
            p.setDeviceMaintanenceId(pageReqVO.getId());
            PageResult<BpmDeviceMaintanenceModuleRelationDO> list = bpmDeviceMaintanenceModuleRelationMapper.selectPage(p);
            pageReqVO.setEqps(BpmDeviceMaintanenceModuleRelationConvert.INSTANCE.convertList(list.getList()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public List<BpmDeviceMaintanenceDO> getDeviceMaintanenceList(BpmDeviceMaintanenceExportReqVO exportReqVO) {
        return deviceMaintanenceMapper.selectList(exportReqVO);
    }

    private void validateMaintanenceExists(Long id) {
        if (deviceMaintanenceMapper.selectById(id) == null) {
            throw ServiceExceptionUtil.exception(DEVICE_REPAIR_NOT_EXISTS);
        }
    }

    @Override
    public void updateMaintanenceResult(Long id, Integer result) {
        validateMaintanenceExists(id);
        deviceMaintanenceMapper.updateById(new BpmDeviceMaintanenceDO().setId(id).setResult(result));
    }


    private Set<Long> treeIds(Long processTreeId) {
        List<BpmProcessTreeDO> childTreeNodes =
                bpmProcessTreeMapper.selectParent(processTreeId);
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
    public List<BpmDeviceMaintanenceCountVO> getWebDeviceMaintanenceMyListCount(Long userId, Long processTreeId, Boolean displayFlag) {
        List<BpmDeviceMaintanenceCountVO> counts = new ArrayList<>();

        Set<Long> treeIds = treeIds(processTreeId);
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 判断角色中有无管理员
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        Arrays.asList(BpmPmsWrapperEnum.values()).forEach(v -> {
            BpmDeviceMaintanenceCountVO count = new BpmDeviceMaintanenceCountVO();
            List<BpmDeviceMaintanenceDO> all;
            // 如果是管理员 查全部
            if (isAdmin) {
                all = deviceMaintanenceMapper.selectAdminWebMyAll(v.getId(), treeIds, displayFlag);
            } else {
                all = deviceMaintanenceMapper.selectWebMyAll(v.getId(), treeIds, displayFlag);
            }
            count.setId(v.getId());
            count.setDesc(v.getDesc());
            count.setCount((Convert.toLong(all.size())));

            counts.add(count);
        });

        return counts;
    }

    @Override
    public void updateFormVariable(String processInstanceId, Map<String, Object> newVariables) {
        List<BpmDeviceMaintanenceDO> maintanenceDOList =
                deviceMaintanenceMapper.selectByInstance(processInstanceId);
        maintanenceDOList.forEach(bpmDeviceMaintanenceDO -> {
            Map<String, Object> processInstanceVariables = null;
            try {
                processInstanceVariables =
                        JsonUtils.parseObject(bpmDeviceMaintanenceDO.getFormData(), HashMap.class);
            } catch (Exception e) {

            }
            if (processInstanceVariables == null) {
                processInstanceVariables =
                        new HashMap<>();
            }
            processInstanceVariables.putAll(newVariables);

//            bpmDeviceMaintanenceDO.setFormData(JsonUtils.toJsonString(newVariables));
//            deviceMaintanenceMapper.updateById(bpmDeviceMaintanenceDO);
            deviceMaintanenceMapper.update(new LambdaUpdateWrapper<BpmDeviceMaintanenceDO>()
                    .eq(BpmDeviceMaintanenceDO::getId,bpmDeviceMaintanenceDO.getId())
                    .set(BpmDeviceMaintanenceDO::getFormData,JsonUtils.toJsonString(newVariables)));
        });
    }

    @Resource
    @Lazy
    private BpmVariableService bpmVariableService;

    @Override
    public void updateFinishResult(BpmProcessInstanceResultEvent event) {
//        bpmVariableService.makeParams(event.getId());

        List<BpmDeviceMaintanenceDO> maintanenceDOList = deviceMaintanenceMapper.selectByInstance(event.getId());
        maintanenceDOList.forEach(bpmDeviceMaintanenceDO -> {
//            bpmDeviceMaintanenceDO.setResult(event.getResult());
            //拒绝的工单也要设置为已完成
//            if (BpmProcessInstanceResultEnum.APPROVE.getResult().equals(event.getResult())) {
//            bpmDeviceMaintanenceDO.setWrapResult(BpmPmsWrapperEnum.已完成.getId());
//            bpmDeviceMaintanenceDO.setEndTime(LocalDateTime.now());
//            }
//            deviceMaintanenceMapper.updateById(bpmDeviceMaintanenceDO);
            deviceMaintanenceMapper.update(new LambdaUpdateWrapper<BpmDeviceMaintanenceDO>()
                    .eq(BpmDeviceMaintanenceDO::getId,bpmDeviceMaintanenceDO.getId())
                    .set(BpmDeviceMaintanenceDO::getWrapResult,已完成.getId())
                    .set(BpmDeviceMaintanenceDO::getEndTime,LocalDateTime.now())
                    .set(BpmDeviceMaintanenceDO::getResult,event.getResult()));

        });
    }


    @Override
    public void updateTakeWrapResult(String taskId,String processInstanceId) {
        List<BpmDeviceMaintanenceDO> deviceMaintanenceDOList = deviceMaintanenceMapper.selectByInstance(processInstanceId);
        deviceMaintanenceDOList.forEach(deviceMaintanenceDO->{
            if (已接单.getId().equals(deviceMaintanenceDO.getWrapResult())){
                return;
            }
            TaskQuery taskQuery = taskService.createTaskQuery().taskId(taskId);
            List<? extends Task> tasks = taskQuery.list();
            Set<String> jiedanKeys = bpmUtilService.getJiedanKeys();
            tasks.forEach(task -> {
                if (jiedanKeys.contains(task.getName())) {
//                    deviceMaintanenceDO.setWrapResult(已接单.getId());
//                    deviceMaintanenceMapper.updateById(deviceMaintanenceDO);
                    deviceMaintanenceMapper.update(new LambdaUpdateWrapper<BpmDeviceMaintanenceDO>()
                            .eq(BpmDeviceMaintanenceDO::getId,deviceMaintanenceDO.getId())
                            .set(BpmDeviceMaintanenceDO::getWrapResult,已接单.getId()));
                }
            });
            // 更改设备状态
            changeStatusByPosition(processInstanceId,START);
        });
    }


    @Override
    public void backTakeWrapResult(String processInstanceId) {
        List<BpmDeviceMaintanenceDO> deviceMaintanenceDOList = deviceMaintanenceMapper.selectByInstance(processInstanceId);
        if (deviceMaintanenceDOList == null || deviceMaintanenceDOList.size() == 0) {
            return;
        }
        deviceMaintanenceDOList.forEach(deviceMaintanenceDO -> {
//            deviceMaintanenceDO.setWrapResult(未接单.getId());
//            deviceMaintanenceMapper.updateById(deviceMaintanenceDO);
            deviceMaintanenceMapper.update(new LambdaUpdateWrapper<BpmDeviceMaintanenceDO>()
                    .eq(BpmDeviceMaintanenceDO::getId,deviceMaintanenceDO.getId())
                    .set(BpmDeviceMaintanenceDO::getWrapResult,未接单.getId()));
        });
    }


    @Override
    public void assignTakeWrapResult(TaskEntity entity) {
        List<BpmDeviceMaintanenceDO> deviceMaintanenceDOList = deviceMaintanenceMapper.selectByInstance(entity.getProcessInstanceId());
        if (deviceMaintanenceDOList == null || deviceMaintanenceDOList.size() == 0) {
            return;
        }
        // 如果将要指派的任务 不是接单的节点 就是在处理中 wrapResult为1
        if (!bpmUtilService.getJiedanKeys().contains(entity.getName())) {
            deviceMaintanenceDOList.forEach(deviceMaintanenceDO -> {
//                deviceMaintanenceDO.setWrapResult(已接单.getId());
//                deviceMaintanenceMapper.updateById(deviceMaintanenceDO);
                deviceMaintanenceMapper.update(new LambdaUpdateWrapper<BpmDeviceMaintanenceDO>()
                        .eq(BpmDeviceMaintanenceDO::getId,deviceMaintanenceDO.getId())
                        .set(BpmDeviceMaintanenceDO::getWrapResult,已接单.getId()));
            });
        }
    }

    @Override
    public void getDeviceMaintanenceListExport(HttpServletResponse response,
                                               BpmDeviceMaintanenceExportReqVO exportReqVO) throws IOException {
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
        IPage<BpmDeviceMaintanenceDO> page;
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        BpmDeviceMaintanencePageReqVO convert = BpmDeviceMaintanenceConvert.INSTANCE.convert(exportReqVO);
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = deviceMaintanenceMapper.selectAdminWebPage(convert, convert.getWrapResult(), treeIds, factoryEqpIds);
        } else {
            page = deviceMaintanenceMapper.selectWebPage(convert, convert.getWrapResult(), treeIds, factoryEqpIds, userId);
        }
        List<BpmTaskExcelVo> excelVos =
                new CopyOnWriteArrayList<>(BpmUtilServiceConvert.INSTANCE.convertMaintanenceList(page.getRecords()));
        String uuid = UUID.randomUUID().toString();
        try {
            bpmUtilService.exportTask(PROCESS_KEY, BpmPmsLedgerEnum.maintanence, response, uuid, excelVos);
        } finally {
            try {
                FileUtils.deleteDirectory(new File("ledger-export/" + uuid));
            } catch (Exception e) {

            }
            try {
                FileUtils.delete(new File("ledger-export/" + uuid +
                        ".zip"));
            } catch (Exception e) {

            }
        }
    }

    @Override
    public List<BpmDeviceMaintanenceCountVO> getAppDeviceMaintanenceMyCount(Long userId, BpmDeviceIdReqVo pageVO) {
        List<BpmDeviceMaintanenceCountVO> counts = new ArrayList<>();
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
            BpmDeviceMaintanenceCountVO count = new BpmDeviceMaintanenceCountVO();
            Long all;
            if (Objects.nonNull(factoryEqpIds) && factoryEqpIds.isEmpty()) {
                all = 0L;
            } else {
                // 如果是管理员 查全部
                if (isAdmin) {
                    all = deviceMaintanenceMapper.selectAdminAppMyAllNew(pageVO.getEqpId(), v.getId(), factoryEqpIds);
                } else {
                    // 已完成标识
                    boolean completeFlag = 已完成.getId().equals(v.getId());
                    all = deviceMaintanenceMapper.selectAppMyAllNew(pageVO.getEqpId(), v.getId(), completeFlag, factoryEqpIds);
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
        List<BpmDeviceMaintanenceDO> list = deviceMaintanenceMapper.selectByInstance(processInstanceId);
        Map<String, Set<Long>> directorsKeysMap = bpmUtilService.getDirectorsKeys();
        Set<String> directorsKeys = directorsKeysMap.keySet();
        Set<Long> directorIds = new HashSet<>();
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : list) {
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
//                bpmDeviceMaintanenceDO.setDirector(StrUtil.isNotBlank(join) ? join : "暂无");
                deviceMaintanenceMapper.update(new LambdaUpdateWrapper<BpmDeviceMaintanenceDO>()
                        .eq(BpmDeviceMaintanenceDO::getId,bpmDeviceMaintanenceDO.getId())
                        .set(BpmDeviceMaintanenceDO::getDirector,StrUtil.isNotBlank(join) ? join : "暂无"));
            }
//            deviceMaintanenceMapper.updateById(bpmDeviceMaintanenceDO);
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
        List<BpmDeviceMaintanenceDO> list = deviceMaintanenceMapper.selectByInstance(processInstanceId);
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : list) {
            BpmDeviceMaintanenceModuleRelationDO eqpRelation = bpmDeviceMaintanenceModuleRelationMapper
                    .selectByRelationId(bpmDeviceMaintanenceDO.getId());
            List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(processInstanceId);
            List<TaskTimeConsumeDO> insertList = new ArrayList<>();
            for (BpmTaskRespVO task : tasks) {
                if (BpmProcessInstanceDeleteReasonEnum.isTaskDoneUser(task.getReason())
                        && Objects.nonNull(task.getEndTime())) {
                    TaskTimeConsumeDO taskTimeConsumeDO = new TaskTimeConsumeDO();
                    taskTimeConsumeDO.setEqpId(eqpRelation.getEqpId());
                    taskTimeConsumeDO.setRelationId(bpmDeviceMaintanenceDO.getId());
                    taskTimeConsumeDO.setType("保养");
                    taskTimeConsumeDO.setProcessInstanceId(bpmDeviceMaintanenceDO.getProcessInstanceId());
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
            taskTimeConsumeMapper.deleteByInstanceId(bpmDeviceMaintanenceDO.getProcessInstanceId());
            taskTimeConsumeMapper.insertBatch(insertList);
        }
    }

    @Override
    public Boolean updateDisplay(List<Long> ids, Boolean displayFlag) {
        LambdaUpdateWrapper<BpmDeviceMaintanenceDO> updateWrapper = new LambdaUpdateWrapper<>();
        if (CollUtil.isNotEmpty(ids)) {
            updateWrapper.in(BpmDeviceMaintanenceDO::getId, ids);
            updateWrapper.set(BpmDeviceMaintanenceDO::getDisplayFlag, displayFlag);
            deviceMaintanenceMapper.update(updateWrapper);
        }
        List<BpmDeviceMaintanenceDO> list = deviceMaintanenceMapper.selectBatchIds(ids);
        list.forEach(o->{
            Map<String, Object> param = new HashMap<>();
            param.put("displayFlag",o.getDisplayFlag());
            bpmUtilService.mqSecondProcess(o.getProcessInstanceId(),CHANGEDISPLAY.getType(),param);
        });
        return true;
    }

    @Override
    @TenantIgnore
    public List<TaskTimeConsumeDO> getTaskTime(Long id) {
        LambdaQueryWrapperX<TaskTimeConsumeDO> wrapper = new LambdaQueryWrapperX<>();
        wrapper.eq(TaskTimeConsumeDO::getRelationId, id);
        wrapper.eq(TaskTimeConsumeDO::getType, "保养");

        wrapper.orderByDesc(TaskTimeConsumeDO::getId);
        return taskTimeConsumeMapper.selectList(wrapper);
    }


    @Override
    @TenantIgnore
    @Transactional
    public Boolean updateTime(List<TaskTimeConsumeDO> list) {
        if (CollUtil.isNotEmpty(list)) {
            String processInstanceId = list.get(0).getProcessInstanceId();
            Long relationId = list.get(0).getRelationId();

            // 修改bpm_device_maintanence
            BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO = deviceMaintanenceMapper.selectById(relationId);
            bpmDeviceMaintanenceDO.setCreateTime(list.get(0).getCreateTime());
            bpmDeviceMaintanenceDO.setEndTime(list.get(list.size() - 1).getEndTime());
            bpmDeviceMaintanenceDO.setUpdateTimeFlag(true);
            deviceMaintanenceMapper.updateById(bpmDeviceMaintanenceDO);

            // 修改bpm_device_check_module_relation
            BpmDeviceMaintanenceModuleRelationDO moduleRelationDO = bpmDeviceMaintanenceModuleRelationMapper.selectByRelationId(relationId);
            moduleRelationDO.setCreateTime(list.get(0).getCreateTime());
            bpmDeviceMaintanenceModuleRelationMapper.updateById(moduleRelationDO);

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
                    deviceMaintanenceMapper.updateActHiTaskInst(processInstanceId, task.getTaskName(), task.getCreateTime(),
                            task.getEndTime(), between.toMillis());
                }
            }

            // 修改plan表
            updatePlanStatus(processInstanceId, bpmDeviceMaintanenceDO.getEndTime());



            // 修改表单值 保养节点
            if (list.size() > 1){
                updateVariable(list.get(1).getCreateTime(),list.get(1).getEndTime(),bpmDeviceMaintanenceDO);
            }
            bpmUtilService.mqSecondProcess(processInstanceId, MqTypeEnum.TIMECOST2.getType());
        }
        return true;
    }

    /**
     * 修改表单值
     *
     * @param createTime
     * @param endTime
     * @param bpmDeviceMaintanenceDO
     */
    private void updateVariable(LocalDateTime createTime, LocalDateTime endTime, BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO) {
        // 修改表单值
        try {
            Map<String, Object> variables = JsonUtils.parseObject(bpmDeviceMaintanenceDO.getFormData(), HashMap.class);
            if (CollUtil.isNotEmpty(variables)) {
                if (variables.containsKey("pmsWorkStartTime")) {
                    variables.put("pmsWorkStartTime", TimeUtils.Formate(createTime));
                }
                if (variables.containsKey("pmsWorkEndTime")) {
                    variables.put("pmsWorkEndTime", TimeUtils.Formate(endTime));
                }
                if (variables.containsKey("pmsWorkTotalTime")) {
                    variables.put("pmsWorkTotalTime", toTime2(
                            endTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
                                    - createTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()));
                }
                bpmDeviceMaintanenceDO.setFormData(JsonUtils.toJsonString(variables));
                deviceMaintanenceMapper.updateById(bpmDeviceMaintanenceDO);
            }
            BpmProcessInstanceExtDO processInstance = bpmProcessInstanceExtMapper.selectByProcessInstanceId(bpmDeviceMaintanenceDO.getProcessInstanceId());
            if (Objects.nonNull(processInstance)) {
                Map<String, Object> variables1 = processInstance.getFormVariables();
                if (CollUtil.isNotEmpty(variables1)) {
                    if (variables1.containsKey("pmsWorkStartTime")) {
                        variables1.put("pmsWorkStartTime", TimeUtils.Formate(createTime));
                    }
                    if (variables1.containsKey("pmsJiedanTime")) {
                        variables1.put("pmsJiedanTime", TimeUtils.Formate(createTime));
                    }
                    if (variables1.containsKey("pmsWorkEndTime")) {
                        variables1.put("pmsWorkEndTime", TimeUtils.Formate(endTime));
                    }
                    if (variables1.containsKey("pmsWorkTotalTime")) {
                        variables1.put("pmsWorkTotalTime", toTime2(
                                endTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
                                        - createTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()));
                    }
                }
                processInstance.setFormVariables(variables1);
                bpmProcessInstanceExtMapper.updateByProcessInstanceId(processInstance);
            }
        } catch (Exception e) {

        }
    }

    /**
     * 修改plan表
     *
     * @param processInstanceId
     * @param endTime
     */
    private void updatePlanStatus(String processInstanceId, LocalDateTime endTime) {
        // 修改 plan表
        List<MaintanencePlanDO> maintanencePlanDOS = maintanencePlanMapper.selectByProcessInstanceId(processInstanceId);
        for (MaintanencePlanDO maintanencePlanDO : maintanencePlanDOS) {
            maintanencePlanDO.setActualCompleteTime(endTime);
            if (maintanencePlanDO.getScheduleTime() == null) {
                maintanencePlanDO.setStatus(完成.getId());
                maintanencePlanMapper.updateById(maintanencePlanDO);

            } else {

                // 保养按时完成范围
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
                // 范围内 按时完成 否则超期
                if (LocalDateTimeUtil.isIn(endTime,
                        toDayStart(maintanencePlanDO.getScheduleTime().minusDays(minusDays)),
                        toDayEnd(maintanencePlanDO.getScheduleTime().plusDays(plusDays)))) {
                    maintanencePlanDO.setStatus(完成.getId());
                } else {
                    maintanencePlanDO.setStatus(超期完成.getId());
                }
                maintanencePlanMapper.updateById(maintanencePlanDO);
            }
        }

    }

    private String toTime2(Long millis) {
        String hms = String.format("%02d:%02d:%02d", TimeUnit.MILLISECONDS.toHours(millis), TimeUnit.MILLISECONDS.toMinutes(millis) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(millis)), TimeUnit.MILLISECONDS.toSeconds(millis) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millis)));
        return hms;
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
    public void changeStatusByPosition(String processInstanceId,String position) {
        List<BpmDeviceMaintanenceDO> list = deviceMaintanenceMapper.selectByInstance(processInstanceId);
        list.forEach(o->{
            BpmDeviceMaintanenceModuleRelationDO relation = bpmDeviceMaintanenceModuleRelationMapper.selectByRelationId(o.getId());
            EqpDO eqpDO = eqpMapper.selectById(relation.getEqpId());
            if (Objects.isNull(eqpDO)){
                return;
            }
            if ("end".equals(position)){
                // 有其他的进行中的维修工单 结束
                BpmDeviceRepairDO find = deviceRepairMapper.selectLastLimitOne(eqpDO.getId());
                if (Objects.nonNull(find)){
                    statusApi.changeStatusByLogic(relation.getEqpId(),"System_Repair");
                    return;
                }
            }
            // 保养下状态流转所有配置
            List<EqpStatusConfig> allStatusConfig = bpmUtilService.getAllStatusConfig();
            // 保留保养的状态流转配置
            allStatusConfig.removeIf(config->!Objects.equals("保养",config.getType()));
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
        List<BpmDeviceMaintanenceDO> list = deviceMaintanenceMapper.selectByInstance(processInstanceId);
        list.forEach(o->{
            BpmDeviceMaintanenceModuleRelationDO relation = bpmDeviceMaintanenceModuleRelationMapper.selectByRelationId(o.getId());
            statusApi.changeStatusByLogic(relation.getEqpId(),logic);
        });
    }

    @Override
    public PageResult<BpmMaintanenceSimpleRespVO> getPageOuter(BpmDeviceMaintanencePageReqVO pageVO) {
        // TODO 鉴权当前用户拥有设备权限

        Page<BpmDeviceMaintanenceDO> page = deviceMaintanenceMapper.getPageByEqpId(pageVO);
        EqpDO eqpDO = eqpMapper.selectById(pageVO.getEqpId());
        List<BpmMaintanenceSimpleRespVO> list = new ArrayList<>();
        for (BpmDeviceMaintanenceDO record : page.getRecords()) {
            BpmMaintanenceSimpleRespVO res = buildSimpleRespVo(record, eqpDO.getEqpName());
            list.add(res);
        }
        PageResult<BpmMaintanenceSimpleRespVO> result = new PageResult<>();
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
    private BpmMaintanenceSimpleRespVO buildSimpleRespVo(BpmDeviceMaintanenceDO record,String eqpName){
        BpmMaintanenceSimpleRespVO res = new BpmMaintanenceSimpleRespVO();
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
