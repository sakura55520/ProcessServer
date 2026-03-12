package com.cczn.pms.module.bpm.service.bpmdevicerepair;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.aliyuncs.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.date.TimeUtils;
import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.tenant.core.aop.TenantIgnore;
import com.cczn.pms.module.bpm.api.extra.BpmApiImpl;
import com.cczn.pms.module.bpm.api.extra.dto.BpmRepairDTO;
import com.cczn.pms.module.bpm.api.status.EqpStatusConfig;
import com.cczn.pms.module.bpm.api.task.BpmProcessInstanceApi;
import com.cczn.pms.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo.BpmDeviceRepairModuleRelationPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo.BpmDeviceRepairModuleRelationRespVO;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceIdReqVo;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmTaskExcelVo;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.TreeNodeBindModuleRelationExportReqVO;
import com.cczn.pms.module.bpm.convert.bpmdevicerepair.BpmDeviceRepairConvert;
import com.cczn.pms.module.bpm.convert.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationConvert;
import com.cczn.pms.module.bpm.convert.bpmutilservice.BpmUtilServiceConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.dataobject.devicerepairformextra.DeviceRepairFormExtraDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmProcessInstanceExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmTaskExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence.BpmDeviceMaintanenceMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
import com.cczn.pms.module.bpm.dal.mysql.devicerepairformextra.DeviceRepairFormExtraMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmProcessInstanceExtMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmTaskExtMapper;
import com.cczn.pms.module.bpm.dal.mysql.tasktimeconsume.TaskTimeConsumeMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindmodulerelation.TreeNodeBindModuleRelationMapper;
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
import com.cczn.pms.module.bpm.service.task.BpmTaskServiceImpl;
import com.cczn.pms.module.system.api.status.StatusApi;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpExportReqVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleRepairSimpleVO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairReqVo;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleDO;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleMenuDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.dataobject.repairlife.RepairLifeDO;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.permission.RoleMenuMapper;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import com.cczn.pms.module.system.dal.mysql.repairlife.RepairLifeMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusDefinitionMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusModelMapper;
import com.cczn.pms.module.system.dal.mysql.user.AdminUserMapper;
import com.cczn.pms.module.system.enums.GlobalConstants;
import com.cczn.pms.module.system.enums.permission.RoleCodeEnum;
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
import org.springframework.util.Assert;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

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
public class BpmDeviceRepairServiceImpl implements BpmDeviceRepairService {
    /**
     * device repair 对应的流程定义 KEY
     */
    public static final String PROCESS_KEY = "process_repair_type";

    @Resource
    private BpmDeviceRepairMapper deviceRepairMapper;

    @Resource
    private TaskService taskService;

    @Resource
    private BpmDeviceRepairModuleRelationMapper bpmDeviceRepairModuleRelationMapper;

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
    private AdminUserService userService;

    @Resource
    private BpmTaskServiceImpl bpmTaskService;

    @Resource
    private AdminUserMapper adminUserMapper;

    @Resource
    private BpmUtilServiceImpl bpmUtilService;


    @Resource
    private RoleService roleService;


    @Resource
    private FactoryServiceImpl factoryService;

    @Resource
    private DeviceRepairFormExtraMapper deviceRepairFormExtraMapper;


    @Resource
    private BpmApiImpl bpmApi;

    @Resource
    private RepairMapper repairMapper;

    @Resource
    private TaskTimeConsumeMapper taskTimeConsumeMapper;

    @Resource
    private BpmDeviceCheckMapper bpmDeviceCheckMapper;

    @Resource
    private BpmDeviceMaintanenceMapper bpmDeviceMaintanenceMapper;


    @Resource
    private RepairLifeMapper repairLifeMapper;


    @Resource
    private EqpStatusModelMapper statusModelMapper;

    @Resource
    private EqpStatusDefinitionMapper eqpStatusDefinitionMapper;

    @Resource
    private StatusApi statusApi;

    @Resource
    private BpmTaskExtMapper bpmTaskExtMapper;


    @Resource
    private RoleMenuMapper roleMenuMapper;

    @Resource
    private BpmProcessInstanceExtMapper bpmProcessInstanceExtMapper;

    @Resource
    private TreeNodeBindModuleRelationMapper treeNodeBindModuleRelationMapper;

    public static final String START = "start";

    public static final String END = "end";


    private void fillAppRepair(Long userId, BpmDeviceRepairCreateReqVO createReqVO) {
        BpmProcessTreeDO treeDO = bpmProcessTreeMapper.selectByName(PROCESS_KEY, createReqVO.getType());
        if (treeDO == null) {
            throw exception(PROCESS_TREE_NOT_EXISTS);
        }
        createReqVO.setType(createReqVO.getType());
        createReqVO.setProcessTreeId(treeDO.getId());
        createReqVO.setReason("");
        createReqVO.setUserId(userId);
    }

    private Map<String, Object> addVariables(List<BpmDeviceRepairModuleRelationDO> relations, String instanceId, Long userId) {
        Map<String, Object> processInstanceVariables = new HashMap<>();
        List<String> eqpNames =
                relations.stream().map(BpmDeviceRepairModuleRelationDO::getEqpName).collect(Collectors.toList());
        String pmsEqpNames = String.join(",", eqpNames);
        AdminUserDO user = userService.getUser(userId);
        if (Objects.nonNull(user)) {
            processInstanceVariables.put("pmsRepairUser", user.getNickname());
        }

        processInstanceVariables.put("pmsEqpNames", pmsEqpNames);
        processInstanceVariables.put("pmsInstanceId", instanceId);
        processInstanceVariables.put("pmsRepairTime", TimeUtils.Formate(LocalDateTime.now()));
        if (!relations.isEmpty()) {
            processInstanceVariables.put("EQP", relations.get(0).getEqpId());
        }
        return processInstanceVariables;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    @DataPermission(enable = false) // 避免获取不到用户信息
    public Long createDeviceRepair(Long userId, BpmDeviceRepairCreateReqVO createReqVO) {
        fillAppRepair(userId, createReqVO);
        // 获取 BPM 表单body
        Map<String, Object> processInstanceVariables = JsonUtils.parseObject(createReqVO.getFormData(), HashMap.class);
        if (!processInstanceVariables.containsKey("EQP")) {
            throw exception(PROCESS_MODEL_MODULE_RELATION_NOT_EXISTS);
        }

        Object object = processInstanceVariables.get("EQP");
        Long _eqpId = Long.valueOf(object.toString());

        if (StrUtil.isBlank(createReqVO.getFlowKey())) {
            throw exception(PROCESS_NOT_EXISTS);
        }
        createReqVO.setEqpIds(Collections.singletonList(_eqpId));

        if (createReqVO.getEqpIds().size() == 1 && StringUtils.isEmpty(createReqVO.getReason())) {
            EqpDO eqp = eqpMapper.selectOne("id", _eqpId);

            if (eqp == null) {
                throw exception(BPM_EQP_NOT_EXIST);
            }

            createReqVO.setReason(eqp.getEqpName() + "的" + createReqVO.getType() + "单");
        }
        // 当前流程关联设备
        List<Long> eqpList = treeNodeBindModuleRelationMapper.selectList(new TreeNodeBindModuleRelationExportReqVO()
                .setTreeNodeBindId(createReqVO.getTreeNodeBindId()).setFlowKey(createReqVO.getFlowKey()))
                .stream().map(TreeNodeBindModuleRelationDO::getEqpId).collect(Collectors.toList());
        if (!eqpList.contains(_eqpId)){
            throw exception(PROCESS_NOT_CONTAIN_EQP);
        }
        // 插入 OA 请假单
        BpmDeviceRepairDO deviceRepair =
                BpmDeviceRepairConvert.INSTANCE.convert(createReqVO).setUserId(userId).setResult(BpmProcessInstanceResultEnum.PROCESS.getResult()).setBpmProcessTreeId(createReqVO.getProcessTreeId()).setRelationProcessInstanceId(null);
        deviceRepair.setWrapResult(未接单.getId());
        deviceRepair.setCreator(String.valueOf(userId));
        deviceRepair.setUpdater(String.valueOf(userId));
        deviceRepairMapper.insert(deviceRepair);

        List<BpmDeviceRepairModuleRelationDO> relations = new ArrayList<>();
        createReqVO.getEqpIds().forEach(eqpId -> {
            EqpDO eqp = eqpMapper.selectOne("id", eqpId);
            BpmDeviceRepairModuleRelationDO relation = new BpmDeviceRepairModuleRelationDO();
            relation.setDeviceRepairId(deviceRepair.getId());
            relation.setEqpId(eqpId);
            relation.setEqpName(eqp.getEqpName());
            relations.add(relation);
        });

        bpmDeviceRepairModuleRelationMapper.insertBatch(relations);

//        String flowKey =
//                bpmUtilService.getFlowKey(createReqVO.getEqpIds().get(0),
//                        createReqVO.getProcessTreeId());

        // 发起 BPM 流程
        //Map<String, Object> processInstanceVariables = JsonUtils.parseObject(createReqVO.getFormData(), HashMap.class);

        String processInstanceId = processInstanceApi.createProcessInstance(userId,
                createReqVO.getTreeNodeBindId(), createReqVO.getProcessTreeId(),
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(createReqVO.getFlowKey()).setVariables(processInstanceVariables).setBusinessKey(String.valueOf(deviceRepair.getId())));

        Set<Long> userIds = bpmUtilService.getUserIds(processInstanceId);

        processInstanceUserRelationService.createMany(processInstanceId, userIds);

        Map<String, Object> addVariables = addVariables(relations, processInstanceId, userId);
        processInstanceVariables.putAll(addVariables);

        processInstanceService.addProcessInstanceFormVariables(processInstanceId, processInstanceVariables);

        // 将工作流的编号，更新到 单中
        deviceRepair.setProcessInstanceId(processInstanceId).setFormData(JsonUtils.toJsonString(processInstanceVariables));

        // 如果传了关联的点检保养工单 赋值维修工单id
        if (StrUtil.isNotBlank(createReqVO.getRelationProcessInstanceId())) {
            List<BpmDeviceCheckDO> checkDOS = bpmDeviceCheckMapper.selectByInstance(createReqVO.getRelationProcessInstanceId());
            if (CollUtil.isNotEmpty(checkDOS)) {
                for (BpmDeviceCheckDO checkDO : checkDOS) {
                    checkDO.setRelationProcessInstanceId(processInstanceId);
                    bpmDeviceCheckMapper.updateById(checkDO);
                    deviceRepair.setRelationProcessInstanceId(checkDO.getProcessInstanceId());
                }
            }
            List<BpmDeviceMaintanenceDO> maintanenceDOS = bpmDeviceMaintanenceMapper.selectByInstance(createReqVO.getRelationProcessInstanceId());
            if (CollUtil.isNotEmpty(maintanenceDOS)) {
                for (BpmDeviceMaintanenceDO maintanenceDO : maintanenceDOS) {
                    maintanenceDO.setRelationProcessInstanceId(processInstanceId);
                    bpmDeviceMaintanenceMapper.updateById(maintanenceDO);
                    deviceRepair.setRelationProcessInstanceId(maintanenceDO.getProcessInstanceId());
                }
            }
        }
        deviceRepairMapper.updateById(deviceRepair);
        bpmUtilService.newNotificationMessage(processInstanceId,
                BpmDeviceRepairModuleRelationConvert.INSTANCE.convertList03(relations),
                未接单.getId(),false);

        // 创建时清洗数据
        bpmUtilService.updateFormExt(processInstanceId);
        return deviceRepair.getId();
    }


    @Override
    public void updateDeviceRepair(BpmDeviceRepairUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceRepairExists(updateReqVO.getId());
        // 更新
        BpmDeviceRepairDO updateObj = BpmDeviceRepairConvert.INSTANCE.convert(updateReqVO);
        deviceRepairMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceRepair(Long id, Boolean batchFlag) {
        if (!batchFlag) {
            // 校验存在
            validateDeviceRepairExists(id);
        }
        BpmDeviceRepairDO find = deviceRepairMapper.selectById(id);
        // 删除
        deviceRepairMapper.deleteById(id);
        deviceRepairFormExtraMapper.deleteByRepairDOId(id);
        taskTimeConsumeMapper.deleteByTypeAndId("维修", id);
        // 删除报表数据
        if (Objects.nonNull(find)) {
            // 更新设备状态
            changeStatusByPosition(find.getProcessInstanceId(), END);
            bpmUtilService.mqSecondProcess(find.getProcessInstanceId(), MqTypeEnum.DELETE.getType());
        }
    }

    private void validateDeviceRepairExists(Long id) {
        if (deviceRepairMapper.selectById(id) == null) {
            throw exception(DEVICE_REPAIR_NOT_EXISTS);
        }
    }

    @Override
    public BpmDeviceRepairDO getDeviceRepair(Long id) {
        return deviceRepairMapper.selectById(id);
    }


    @Override
    public List<BpmDeviceRepairDO> getDeviceRepairList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return deviceRepairMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<BpmDeviceRepairRespVO> getDeviceRepairPage(BpmDeviceRepairPageReqVO pageReqVO) {
        PageResult<BpmDeviceRepairRespVO> deviceRepairPage = BpmDeviceRepairConvert.INSTANCE.convertPage(deviceRepairMapper.selectPage(pageReqVO));
        deviceRepairPage.getList().forEach(this::fillModule);
        return deviceRepairPage;
    }

    @Override
    public PageResult<BpmDeviceRepairRespVO> getDeviceRepairLedgerPage(BpmDeviceRepairPageReqVO pageReqVO) {
        PageResult<BpmDeviceRepairRespVO> deviceRepairPage = BpmDeviceRepairConvert.INSTANCE.convertPage(deviceRepairMapper.selectEqpPage(pageReqVO));
        deviceRepairPage.getList().forEach(this::fillModule);
        deviceRepairPage.getList().forEach(this::fillFlowData);
        // <清洗字段，映射json>
        Map<String, String> column_mapKeyValJson = bpmUtilService.getRepairTableKey();
        // 填充动态表单数据
        deviceRepairPage.getList().forEach(t -> bpmUtilService.setRepairTableData(t, t.getId(), column_mapKeyValJson));

        return deviceRepairPage;
    }

    @Override
    public BpmDeviceRepairTableRespVO getDeviceRepairLedgerPageNew(BpmDeviceRepairPageReqVO pageVO) {
        PageResult<BpmDeviceRepairRespVO> deviceRepairPage = BpmDeviceRepairConvert.INSTANCE.convertPage(deviceRepairMapper.selectEqpPage(pageVO));
        deviceRepairPage.getList().forEach(this::fillModule);
        deviceRepairPage.getList().forEach(this::fillFlowData);
        // <清洗字段，映射json>
        Map<String, String> column_mapKeyValJson = bpmUtilService.getRepairTableKey();
        // 填充动态表单数据
        deviceRepairPage.getList().forEach(t -> bpmUtilService.setRepairTableData(t, t.getId(), column_mapKeyValJson));
        return dataToTableDataMap(deviceRepairPage);
    }

    private void fillFlowData(BpmDeviceRepairRespVO data) {
        if (data.getFlowData() == null) {
            data.setFlowData(new HashMap<>());
        }
        data.getFlowData().putAll(bpmVariableService.makeParams(data.getProcessInstanceId()));
    }

    private BpmDeviceRepairTableRespVO dataToTableDataMap(PageResult<BpmDeviceRepairRespVO> deviceRepairPage) {
        BpmDeviceRepairTableRespVO result = new BpmDeviceRepairTableRespVO();
        List<Map<String, String>> tableDatas = new ArrayList<>();
        deviceRepairPage.getList().forEach(vo -> {
            Map<String, String> record = new LinkedHashMap<>();
            record.put("processInstanceId", vo.getProcessInstanceId());
            List<BpmDeviceRepairTableRespVO.FieldVO> tableFields = new ArrayList<>();
            // 列表要展示的列数据来源
            BpmDeviceRepairTableRespVO.PropertyVO propertyVO = BpmDeviceRepairConvert.INSTANCE.convert01(vo);
            record.put("createTime", TimeUtils.Formate(propertyVO.getCreateTime()));
            BpmDeviceRepairTableRespVO.FieldVO timeLabel = new BpmDeviceRepairTableRespVO.FieldVO("createTime", "维修时间");
            tableFields.add(timeLabel);
            // 类型
            record.put("type", propertyVO.getType());
            BpmDeviceRepairTableRespVO.FieldVO typeLabel = new BpmDeviceRepairTableRespVO.FieldVO("type", "类型");
            tableFields.add(typeLabel);
            // 结果
            record.put("wrapResult", BpmPmsWrapperEnum.getName(propertyVO.getWrapResult()));
            BpmDeviceRepairTableRespVO.FieldVO wrapResultLabel = new BpmDeviceRepairTableRespVO.FieldVO("wrapResult", "维修结果");
            tableFields.add(wrapResultLabel);
            String eqpName = "";
            List<BpmDeviceRepairModuleRelationRespVO> eqps1 = propertyVO.getEqps();
            if (CollUtil.isNotEmpty(eqps1)) {
                eqpName = eqps1.get(0).getEqpName();
            }
            // 设备
            record.put("eqpName", eqpName);
            BpmDeviceRepairTableRespVO.FieldVO eqpNameLabel = new BpmDeviceRepairTableRespVO.FieldVO("eqpName", "维修设备");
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
            BpmDeviceRepairTableRespVO.FieldVO totalTimeLabel = new BpmDeviceRepairTableRespVO.FieldVO("totalTime", "维修时长");
            tableFields.add(totalTimeLabel);
            record.put("person", person);
            BpmDeviceRepairTableRespVO.FieldVO personLabel = new BpmDeviceRepairTableRespVO.FieldVO("person", "维修人员");
            tableFields.add(personLabel);

            for (Map.Entry<String, Object> stringObjectEntry : vo.getTableData().entrySet()) {
                record.put(stringObjectEntry.getKey(), JSONUtil.toJsonStr(stringObjectEntry.getValue()));
                BpmDeviceRepairTableRespVO.FieldVO tempLabel = new BpmDeviceRepairTableRespVO.FieldVO(stringObjectEntry.getKey(), stringObjectEntry.getKey());
                tableFields.add(tempLabel);
            }
            result.setTableFields(tableFields);
            tableDatas.add(record);
        });
        result.setTableDatas(tableDatas);
        result.setTotal(deviceRepairPage.getTotal());
        return result;
    }

    public void fillRepairUser(List<BpmDeviceRepairRespVO> data) {
        //<用户id，用户名>
        Map<Long, String> userId_name = new HashMap<>();
        for (BpmDeviceRepairRespVO bpmDeviceRepairRespVO : data) {
            if (Objects.nonNull(bpmDeviceRepairRespVO.getUserId())) {
                Long repairUserId = bpmDeviceRepairRespVO.getUserId();
                if (userId_name.containsKey(repairUserId)) {
                    bpmDeviceRepairRespVO.setPmsRepairUser(userId_name.get(repairUserId));
                } else {
                    AdminUserDO user = userService.getUser(repairUserId);
                    if (Objects.nonNull(user)) {
                        bpmDeviceRepairRespVO.setPmsRepairUser(user.getNickname());
                        userId_name.put(repairUserId, user.getNickname());
                    }
                }
            }
        }
    }

    /**
     * 填充是否当天数据
     *
     * @param data
     */
    public void fillTodayData(BpmDeviceRepairRespVO data) {
        // 设置是否当天数据
        if (Objects.nonNull(data.getCreateTime())) {
            LocalDateTime todayStart = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
            LocalDateTime todayEnd = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
            data.setTodayData(LocalDateTimeUtil.isIn(data.getCreateTime(), todayStart, todayEnd));
        }
    }

    @Override
    public PageResult<BpmDeviceRepairRespVO> getAppDeviceRepairMyPage(Long userId, BpmDeviceRepairPageReqVO pageReqVO) {
// 根据用户id获取到拥有的角色 转为set数组
        // 根据用户id获取到拥有的角色
        List<RoleDO> rolesFind = roleService.getRolesByUserId(userId);
        // 表单保存权限
        RoleMenuDO roleMenuDO = roleMenuMapper.canUpdateForm(convertSet(rolesFind, RoleDO::getId));
        boolean canUpdateForm = Objects.nonNull(roleMenuDO);
        // 分页数据
        IPage<BpmDeviceRepairDO> page;

        List<Long> factoryTreeIds = null;
        // 获取某节点下的所有节点
        if (Objects.nonNull(pageReqVO.getFactoryTreeId())) {
            factoryTreeIds = factoryService.getFactoryTree(pageReqVO.getFactoryTreeId());
        }
        // 节点下的所有eqpIds
        List<Long> factoryEqpIds = getFactoryEqpIds(factoryTreeIds);
        // 传入工厂节点 && 没有任何设备  直接返回
        if (Objects.nonNull(factoryEqpIds) && factoryEqpIds.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(convertSet(rolesFind, RoleDO::getCode));
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = deviceRepairMapper.selectAdminAppPage(pageReqVO, pageReqVO.getWrapResult(), factoryEqpIds);
        } else {
            // 已完成标识
            boolean completeFlag = 已完成.getId().equals(pageReqVO.getWrapResult());
            page = deviceRepairMapper.selectAppPage(pageReqVO, pageReqVO.getWrapResult(), completeFlag,
                    factoryEqpIds);
        }
        PageResult<BpmDeviceRepairRespVO> myPage = getMyPage(userId, page, pageReqVO);
        // 允许修改表单标识
        boolean canUpdateFormFlag = isAdmin || canUpdateForm;
        myPage.getList().forEach(o -> o.setAdminFlag(canUpdateFormFlag));
        // 是否能撤回
        myPage.getList().forEach(o -> o.setCanWithdraw(Objects.equals(o.getUserId(),userId)));
        return myPage;
    }

    @Override
    public PageResult<BpmDeviceRepairRespVO> getWebDeviceRepairMyPage(Long userId, BpmDeviceRepairPageReqVO pageReqVO) {
        Set<Long> treeIds = treeIds(pageReqVO.getBpmProcessTreeId());
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 工厂下的所有eqpIds
        List<Long> factoryEqpIds = getFactoryEqpIds(pageReqVO.getFactoryTreeIds());
        if (Objects.nonNull(factoryEqpIds) && factoryEqpIds.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        // 根据条件获取数据清洗表对应记录 获取主表id
        List<Long> ids = getIdByReasonAndType(pageReqVO.getErrorReason(), pageReqVO.getErrorType());
        // 非空代表传递了查询条件
        if (Objects.nonNull(ids)){
            // 数组为空代表没查到对应的记录 直接返回
            if (ids.isEmpty()){
                return new PageResult<>(Collections.emptyList(), 0L);
            }else {// 不为空代表有符合条件的主表id
                pageReqVO.setRepairIds(ids);
            }
        }
        // 分页数据
        IPage<BpmDeviceRepairDO> page;
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = deviceRepairMapper.selectAdminWebPage(pageReqVO, pageReqVO.getWrapResult(), treeIds, factoryEqpIds);
        } else {
            page = deviceRepairMapper.selectWebPage(pageReqVO, pageReqVO.getWrapResult(), treeIds, factoryEqpIds, userId);
        }
        PageResult<BpmDeviceRepairRespVO> myPage = getMyPage(userId, page, pageReqVO);
        // 根据用户id获取到拥有的角色
        List<RoleDO> rolesFind = roleService.getRolesByUserId(userId);
        // 表单保存权限
        RoleMenuDO roleMenuDO = roleMenuMapper.canUpdateForm(convertSet(rolesFind, RoleDO::getId));
        boolean canUpdateForm = Objects.nonNull(roleMenuDO);
        // 允许修改表单标识
        boolean canUpdateFormFlag = isAdmin || canUpdateForm;
        myPage.getList().forEach(o -> o.setAdminFlag(canUpdateFormFlag));
        // 是否能撤回
        myPage.getList().forEach(o -> o.setCanWithdraw(Objects.equals(o.getUserId(),userId)));
        return myPage;

    }

    /**
     * 根据条件获取数据清洗表对应记录 获取主表id
     * @param errorReason
     * @param errorType
     * @return
     */
    private List<Long> getIdByReasonAndType(String errorReason, String errorType) {
        if (StrUtil.isBlank(errorReason) && StrUtil.isBlank(errorType)){
            return null;
        }
        // 去重主表id
        Set<Long> ids = new HashSet<>();

        // 都不为空 获取两个查到id的交集
        if (StrUtil.isNotBlank(errorReason) && StrUtil.isNotBlank(errorType)){
            LambdaQueryWrapper<DeviceRepairFormExtraDO> reasonWrapper = new LambdaQueryWrapper<>();
            reasonWrapper.eq(DeviceRepairFormExtraDO::getDisplayName, "设备故障原因")
                    .like(DeviceRepairFormExtraDO::getDisplayValue,errorReason)
                    .select(DeviceRepairFormExtraDO::getRelationId);
            List<Long> reasonIds = deviceRepairFormExtraMapper.selectList(reasonWrapper).stream()
                    .map(DeviceRepairFormExtraDO::getRelationId).collect(Collectors.toList());

            LambdaQueryWrapper<DeviceRepairFormExtraDO> typeWrapper = new LambdaQueryWrapper<>();
            typeWrapper.eq(DeviceRepairFormExtraDO::getDisplayName, "故障类型")
                    .like(DeviceRepairFormExtraDO::getDisplayValue,errorType)
                    .select(DeviceRepairFormExtraDO::getRelationId);
            List<Long> typeIds = deviceRepairFormExtraMapper.selectList(typeWrapper).stream()
                    .map(DeviceRepairFormExtraDO::getRelationId).collect(Collectors.toList());
            // 两个集合的交集
            List<Long> retains = reasonIds.stream().filter(typeIds::contains).collect(Collectors.toList());
            ids.addAll(retains);

        }else if (StrUtil.isNotBlank(errorReason)){// 原因不为空 获取原因对应的主表ids
            LambdaQueryWrapper<DeviceRepairFormExtraDO> reasonWrapper = new LambdaQueryWrapper<>();
            reasonWrapper.eq(DeviceRepairFormExtraDO::getDisplayName, "设备故障原因")
                    .like(DeviceRepairFormExtraDO::getDisplayValue,errorReason)
                    .select(DeviceRepairFormExtraDO::getRelationId);
            List<Long> reasonIds = deviceRepairFormExtraMapper.selectList(reasonWrapper).stream()
                    .map(DeviceRepairFormExtraDO::getRelationId).collect(Collectors.toList());
            ids.addAll(reasonIds);
        }else if (StrUtil.isNotBlank(errorType)){// 类型不为空 获取类型对应的主表ids
            LambdaQueryWrapper<DeviceRepairFormExtraDO> typeWrapper = new LambdaQueryWrapper<>();
            typeWrapper.eq(DeviceRepairFormExtraDO::getDisplayName, "故障类型")
                    .like(DeviceRepairFormExtraDO::getDisplayValue,errorType)
                    .select(DeviceRepairFormExtraDO::getRelationId);
            List<Long> typeIds = deviceRepairFormExtraMapper.selectList(typeWrapper).stream()
                    .map(DeviceRepairFormExtraDO::getRelationId).collect(Collectors.toList());
            ids.addAll(typeIds);
        }

        return new ArrayList<>(ids);
    }



    public PageResult<BpmDeviceRepairRespVO> getMyPage(Long userId,
                                                       IPage<BpmDeviceRepairDO> page, BpmDeviceRepairPageReqVO pageReqVO) {

        PageResult<BpmDeviceRepairRespVO> deviceRepairPage;

        deviceRepairPage =
                BpmDeviceRepairConvert.INSTANCE.convertPage2(page);

        //基础条件先填充
        deviceRepairPage.getList().forEach(this::fillModule);
        deviceRepairPage.getList().forEach(t -> bpmUtilService.fillDefinitionId(t));

        deviceRepairPage.getList().forEach(t -> bpmUtilService.fillTaskUsers(t, t.getProcessInstanceId(), userId));

        deviceRepairPage.getList().forEach(t -> bpmUtilService.fillIssueUser(t, userId));

        deviceRepairPage.getList().forEach(this::fillFlowData);

        deviceRepairPage.getList().forEach(this::fillTodayData);

        // <清洗字段，映射json>
        Map<String, String> column_mapKeyValJson = bpmUtilService.getRepairTableKey();

        // 填充动态表单数据
        deviceRepairPage.getList().forEach(t -> bpmUtilService.setRepairTableData(t, t.getId(), column_mapKeyValJson));

        deviceRepairPage.getList().forEach(this::fillDesc);

        deviceRepairPage.getList().forEach(this::fillErrorType);

        deviceRepairPage.getList().forEach(this::fillRelation);

        deviceRepairPage.getList().forEach(this::fillErrorReason);

        return deviceRepairPage;
    }

    public void fillModule(BpmDeviceRepairRespVO pageReqVO) {
        try {
            BpmDeviceRepairModuleRelationDO req = new BpmDeviceRepairModuleRelationDO();
            req.setDeviceRepairId(pageReqVO.getId());
            BpmDeviceRepairModuleRelationPageReqVO p = new BpmDeviceRepairModuleRelationPageReqVO();
            p.setDeviceRepairId(pageReqVO.getId());
            PageResult<BpmDeviceRepairModuleRelationDO> list = bpmDeviceRepairModuleRelationMapper.selectPage(p);
            pageReqVO.setEqps(BpmDeviceRepairModuleRelationConvert.INSTANCE.convertList(list.getList()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void fillDesc(BpmDeviceRepairRespVO vo) {
        if (Objects.nonNull(vo.getTableData())) {
            Map<String, Object> tableData = vo.getTableData();
            // 填充故障现象描述
            Object value = tableData.get("故障现象描述");
            if (Objects.isNull(value)) {
                vo.setDesc(null);
            } else {
                vo.setDesc(StrUtil.toString(value));
            }
        }
    }

    public void fillErrorType(BpmDeviceRepairRespVO vo) {
        if (Objects.nonNull(vo.getTableData())) {
            Map<String, Object> tableData = vo.getTableData();
            // 填充故障类型
            Object value = tableData.get("故障类型");
            if (Objects.isNull(value)) {
                vo.setErrorType(null);
            } else {
                vo.setErrorType(StrUtil.toString(value));
            }
        }
    }

    public void fillErrorReason(BpmDeviceRepairRespVO vo) {
        if (Objects.nonNull(vo.getTableData())) {
            Map<String, Object> tableData = vo.getTableData();
            // 填充故障类型
            Object value = tableData.get("设备故障原因");
            if (Objects.isNull(value)) {
                vo.setErrorReason(null);
            } else {
                vo.setErrorReason(StrUtil.toString(value));
            }
        }
    }

    /**
     * 填充关联工单信息
     *
     * @param vo
     */
    public void fillRelation(BpmDeviceRepairRespVO vo) {
        String relationProcessInstanceId = vo.getRelationProcessInstanceId();
        if (StrUtil.isNotBlank(relationProcessInstanceId)) {
            List<BpmDeviceCheckDO> checkList = bpmDeviceCheckMapper.selectByInstance(relationProcessInstanceId);
            for (BpmDeviceCheckDO bpmDeviceCheckDO : checkList) {
                ProcessInstanceIdVO processInstanceIdVO = new ProcessInstanceIdVO();
                BeanUtil.copyProperties(bpmDeviceCheckDO, processInstanceIdVO);
                vo.setRelation(processInstanceIdVO);
            }
            List<BpmDeviceMaintanenceDO> mainList = bpmDeviceMaintanenceMapper.selectByInstance(relationProcessInstanceId);
            for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : mainList) {
                ProcessInstanceIdVO processInstanceIdVO = new ProcessInstanceIdVO();
                BeanUtil.copyProperties(bpmDeviceMaintanenceDO, processInstanceIdVO);
                vo.setRelation(processInstanceIdVO);
            }
        }
    }

    @Override
    public List<BpmDeviceRepairDO> getDeviceRepairList(BpmDeviceRepairExportReqVO exportReqVO) {
        return deviceRepairMapper.selectList(exportReqVO);
    }

    @Override
    public void getDeviceRepairListExport(HttpServletResponse response,
                                          BpmDeviceRepairExportReqVO exportReqVO) throws IOException {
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
        IPage<BpmDeviceRepairDO> page;
        BpmDeviceRepairPageReqVO convert = BpmDeviceRepairConvert.INSTANCE.convert(exportReqVO);
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = deviceRepairMapper.selectAdminWebPage(convert, convert.getWrapResult(), treeIds, factoryEqpIds);
        } else {
            page = deviceRepairMapper.selectWebPage(convert, convert.getWrapResult(), treeIds, factoryEqpIds, userId);
        }
        List<BpmTaskExcelVo> excelVos =
                new CopyOnWriteArrayList<>(BpmUtilServiceConvert.INSTANCE.convertRepairList(page.getRecords()));
        String uuid = UUID.randomUUID().toString();
        try {
            bpmUtilService.exportTask(PROCESS_KEY, BpmPmsLedgerEnum.repair, response, uuid, excelVos);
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

    private void validateRepairExists(Long id) {
        if (deviceRepairMapper.selectById(id) == null) {
            throw ServiceExceptionUtil.exception(DEVICE_REPAIR_NOT_EXISTS);
        }
    }

    @Override
    public void updateRepairResult(Long id, Integer result) {
        validateRepairExists(id);
        deviceRepairMapper.updateById(new BpmDeviceRepairDO().setId(id).setResult(result));
    }

    @Override
    public List<BpmDeviceRepairCountVO> getAppDeviceRepairMyCount(Long userId, BpmDeviceIdReqVo pageVO) {
        List<BpmDeviceRepairCountVO> counts = new ArrayList<>();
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
            BpmDeviceRepairCountVO count = new BpmDeviceRepairCountVO();
            Long all;
            // 传入工厂节点 && 没有任何设备
            if (Objects.nonNull(factoryEqpIds) && factoryEqpIds.isEmpty()) {
                all = 0L;
            } else {
                // 如果是管理员 查全部
                if (isAdmin) {
                    all = deviceRepairMapper.selectAdminAppMyAllNew(pageVO.getEqpId(), v.getId(), factoryEqpIds);
                } else {
                    // 已完成标识
                    boolean completeFlag = 已完成.getId().equals(v.getId());
                    all = deviceRepairMapper.selectAppMyAllNew(pageVO.getEqpId(), v.getId(), completeFlag, factoryEqpIds);
                }
            }
            count.setId(v.getId());
            count.setDesc(v.getDesc());
            count.setCount(all);
            counts.add(count);
        });

        return counts;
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
    public List<BpmDeviceRepairCountVO> getWebDeviceRepairMyListCount(Long userId, Long processTreeId,Boolean displayFlag) {
        List<BpmDeviceRepairCountVO> counts = new ArrayList<>();

        Set<Long> treeIds = treeIds(processTreeId);
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 判断角色中有无管理员
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);

        Arrays.asList(BpmPmsWrapperEnum.values()).forEach(v -> {
            BpmDeviceRepairCountVO count = new BpmDeviceRepairCountVO();
            List<BpmDeviceRepairDO> all;
            // 如果是管理员 查全部
            if (isAdmin) {
                all = deviceRepairMapper.selectAdminWebMyAll(v.getId(), treeIds,displayFlag);
            } else {
                all = deviceRepairMapper.selectWebMyAll(v.getId(), treeIds,displayFlag);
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

        List<BpmDeviceRepairDO> repairDOList = deviceRepairMapper.selectByInstance(event.getId());
        repairDOList.forEach(bpmDeviceRepairDO -> {
//            bpmDeviceRepairDO.setResult(event.getResult());
            //拒绝的工单也要设置为已完成
//            if (BpmProcessInstanceResultEnum.APPROVE.getResult().equals(event.getResult())) {
//            bpmDeviceRepairDO.setWrapResult(BpmPmsWrapperEnum.已完成.getId());
//            bpmDeviceRepairDO.setEndTime(LocalDateTime.now());
//            }
//            deviceRepairMapper.updateById(bpmDeviceRepairDO);
            deviceRepairMapper.update(new LambdaUpdateWrapper<BpmDeviceRepairDO>()
                    .eq(BpmDeviceRepairDO::getId,bpmDeviceRepairDO.getId())
                    .set(BpmDeviceRepairDO::getWrapResult,BpmPmsWrapperEnum.已完成.getId())
                    .set( BpmDeviceRepairDO::getEndTime,LocalDateTime.now())
                    .set(BpmDeviceRepairDO::getResult,event.getResult()));
        });
    }

    @Override
    public void updateFormVariable(String processInstanceId, Map<String, Object> newVariables) {
        List<BpmDeviceRepairDO> repairDOList =
                deviceRepairMapper.selectByInstance(processInstanceId);
        repairDOList.forEach(bpmDeviceRepairDO -> {
            Map<String, Object> processInstanceVariables = null;
            try {
                processInstanceVariables =
                        JsonUtils.parseObject(bpmDeviceRepairDO.getFormData(), HashMap.class);
            } catch (Exception e) {

            }
            if (processInstanceVariables == null) {
                processInstanceVariables =
                        new HashMap<>();
            }
            processInstanceVariables.putAll(newVariables);

//            bpmDeviceRepairDO.setFormData(JsonUtils.toJsonString(newVariables));
//            deviceRepairMapper.updateById(bpmDeviceRepairDO);
            deviceRepairMapper.update(new LambdaUpdateWrapper<BpmDeviceRepairDO>()
                    .eq(BpmDeviceRepairDO::getId,bpmDeviceRepairDO.getId())
                    .set(BpmDeviceRepairDO::getFormData,JsonUtils.toJsonString(newVariables)));
        });
    }


    @Override
    public void updateTakeWrapResult(String taskId,String processInstanceId) {
        List<BpmDeviceRepairDO> deviceRepairDOList = deviceRepairMapper.selectByInstance(processInstanceId);
        deviceRepairDOList.forEach(deviceRepairDO->{
            if (已接单.getId().equals(deviceRepairDO.getWrapResult())){
                return;
            }
            TaskQuery taskQuery = taskService.createTaskQuery().taskId(taskId);
            List<? extends Task> tasks = taskQuery.list();
            Set<String> jiedanKeys = bpmUtilService.getJiedanKeys();
            tasks.forEach(task -> {
                if (jiedanKeys.contains(task.getName())) {
//                    deviceRepairDO.setWrapResult(已接单.getId());
//                    deviceRepairMapper.updateById(deviceRepairDO);
                    deviceRepairMapper.update(new LambdaUpdateWrapper<BpmDeviceRepairDO>()
                            .eq(BpmDeviceRepairDO::getId,deviceRepairDO.getId())
                            .set(BpmDeviceRepairDO::getWrapResult,已接单.getId()));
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
        List<BpmDeviceRepairDO> deviceRepairDOList = deviceRepairMapper.selectByInstance(processInstanceId);
        if (deviceRepairDOList == null || deviceRepairDOList.size() == 0) {
            return;
        }
        deviceRepairDOList.forEach(deviceRepairDO -> {
//            deviceRepairDO.setWrapResult(未接单.getId());
//            deviceRepairMapper.updateById(deviceRepairDO);
            deviceRepairMapper.update(new LambdaUpdateWrapper<BpmDeviceRepairDO>()
                    .eq(BpmDeviceRepairDO::getId,deviceRepairDO.getId())
                    .set(BpmDeviceRepairDO::getWrapResult,未接单.getId()));
        });
    }

    @Override
    public void assignTakeWrapResult(TaskEntity entity) {
        List<BpmDeviceRepairDO> deviceRepairDOList = deviceRepairMapper.selectByInstance(entity.getProcessInstanceId());
        if (deviceRepairDOList == null || deviceRepairDOList.size() == 0) {
            return;
        }
        // 如果将要指派的任务 不是接单的节点 就是在处理中 wrapResult为1
        if (!bpmUtilService.getJiedanKeys().contains(entity.getName())) {
            deviceRepairDOList.forEach(deviceRepairDO -> {
//                deviceRepairDO.setWrapResult(已接单.getId());
//                deviceRepairMapper.updateById(deviceRepairDO);
                deviceRepairMapper.update(new LambdaUpdateWrapper<BpmDeviceRepairDO>()
                        .eq(BpmDeviceRepairDO::getId,deviceRepairDO.getId())
                        .set(BpmDeviceRepairDO::getWrapResult,已接单.getId()));
            });
        }

    }

    @Override
    public List<BpmDeviceRepairEqpIdVO> completedRepair(Long treeId, Long eqpId) {
        if (Objects.isNull(treeId)) {
            throw exception(PROCESS_TREE_NOT_EXISTS);
        }
        if (Objects.isNull(eqpId)) {
            throw exception(BPM_EQP_NOT_EXIST);
        }
        return deviceRepairMapper.selectCompletedList(treeId, 已完成.getId(), eqpId);
    }

    @Override
    public PageResult<RepairLifeRespVO> repairLife(Long eqpId, Integer pageNo, Integer pageSize) {
        List<RepairLifeRespVO> list = new ArrayList<>();
        //  <维修单记录id，出库物料json>
        Map<Long, String> bpmDeviceRepairId_outRepairJson = bpmApi.getOutRepairsJson(GlobalConstants.out_repair_key);
        // 如果有出库物料的数据
        if (Objects.nonNull(bpmDeviceRepairId_outRepairJson)) {
            // 工单id+备件编码 集合
            List<RepairVO.Id_Repair> id_repairs = new ArrayList<>();
            for (Map.Entry<Long, String> longStringEntry : bpmDeviceRepairId_outRepairJson.entrySet()) {
                // 解析后的数据存入数组
                id_repairs.addAll(getIdRepair(longStringEntry.getKey(), longStringEntry.getValue()));
            }
            // 循环所有维修的备件
            for (RepairVO.Id_Repair id_repair : id_repairs) {
                if (Objects.equals(eqpId, id_repair.getBpmRepairDTO().getEqpId())) {
                    // 备件详细信息
                    RepairDO repair = repairMapper.selectByRepairReqpVo(
                            new RepairReqVo().setRepairNumber(id_repair.getRepairNumber()));
                    // 工单信息
                    BpmRepairDTO bpmRepairDTO = id_repair.getBpmRepairDTO();
                    // 如果比较的参数有任一不存在 跳过
                    if (Objects.isNull(repair) || Objects.isNull(repair.getLifeMonitor()) || StrUtil.isBlank(repair.getLifeMonitorUnit())) {
                        continue;
                    }
                    String period = repair.getLifeMonitor();
                    String unit = repair.getLifeMonitorUnit();
                    // 维修时间
                    LocalDateTime manufactureDate = bpmRepairDTO.getEndTime();
                    switch (unit) {
                        case "天":
                            manufactureDate = manufactureDate.plusDays(Convert.toLong(period));
                            break;
                        case "月":
                            manufactureDate = manufactureDate.plusMonths(Convert.toLong(period));
                            break;
                        case "年":
                            manufactureDate = manufactureDate.plusYears(Convert.toLong(period));
                            break;
                    }
                    // 当前时间跟过期时间间隔时长
                    Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), manufactureDate);
                    // 剩余天数
                    int days = (int) between.toDays();
                    list.add(new RepairLifeRespVO(
                            bpmRepairDTO.getProcessInstanceId(),
                            repair.getRepairName(),
                            days,
                            bpmRepairDTO.getReason(),
                            TimeUtils.Formate(bpmRepairDTO.getCreateTime())));
                }
            }
        }
        List<RepairLifeRespVO> collect = list.stream().sorted(Comparator.comparing(RepairLifeRespVO::getLife))
                .skip((pageNo - 1L) * pageSize).limit(pageSize).collect(Collectors.toList());
        return new PageResult<RepairLifeRespVO>().setTotal(Convert.toLong(list.size())).setList(collect);
    }

    /**
     * 解析出库物料json
     *
     * @param bpmRepairId
     * @param json
     * @return
     */
    private List<RepairVO.Id_Repair> getIdRepair(Long bpmRepairId, String json) {
        /**
         * 物料编码表json结构
         * [
         *         {
         *             "repair": [
         *                 1,
         *                 11,// 仓库id
         *                 "aaaddd"// 物料编码
         *             ],
         *             "acnt": "12",// 计划库存
         *             "realCnt": "22"// 实际出库库存
         *         },
         *         {
         *             "repair": [
         *                 1,
         *                 11,
         *                 "ddddwwww"
         *             ],
         *             "acnt": "33",
         *             "realCnt": "44"
         *         }
         *     ]
         */
        List<RepairVO.Id_Repair> id_repairs_temp = new ArrayList<>();
        try {
            // repairs层级
            List<RepairVO.Item> repairs = JSONUtil.toList(json, RepairVO.Item.class);
            if (CollUtil.isNotEmpty(repairs)) {
                for (RepairVO.Item item : repairs) {
                    // 存在实际出库 && 出库数量>0
                    if (Objects.nonNull(item) && Objects.nonNull(item.getActualCnt()) && item.getActualCnt() > 0) {
                        // repair层级 内容为倒数第一为物料编码  倒数第二为物料所在仓库id
                        List<Object> repair = item.getRepair();
                        if (Objects.nonNull(repair) && repair.size() >= 2) {
                            BpmRepairDTO dto = bpmApi.getBpmRepairDTOById(bpmRepairId);
                            // 如果工单信息存在 && 工单已结束
                            if (Objects.nonNull(dto) && Objects.nonNull(dto.getEndTime())) {
                                RepairVO.Id_Repair obj = new RepairVO.Id_Repair(
                                        bpmRepairId,
                                        item.getActualCnt(),
                                        Convert.toStr(repair.get(repair.size() - 1)),
                                        Convert.toLong(repair.get(repair.size() - 2)),
                                        dto);
                                id_repairs_temp.add(obj);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("------------维修工单id：{}, 出库物料列表json解析失败------------", bpmRepairId);
        }
        log.info("------------维修工单id：{}, 解析json:{}------------", bpmRepairId, id_repairs_temp);
        return id_repairs_temp;
    }


    @Override
    @DataPermission(enable = false)
    public void updateDirectorByInstanceId(String processInstanceId) {
        List<BpmDeviceRepairDO> list = deviceRepairMapper.selectByInstance(processInstanceId);
        Map<String, Set<Long>> directorsKeysMap = bpmUtilService.getDirectorsKeys();
        Set<String> directorsKeys = directorsKeysMap.keySet();
        Set<Long> directorIds = new HashSet<>();
        for (BpmDeviceRepairDO bpmDeviceRepairDO : list) {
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
//                bpmDeviceRepairDO.setDirector(StrUtil.isNotBlank(join) ? join : "暂无");
                deviceRepairMapper.update(new LambdaUpdateWrapper<BpmDeviceRepairDO>()
                        .eq(BpmDeviceRepairDO::getId,bpmDeviceRepairDO.getId())
                        .set(BpmDeviceRepairDO::getDirector,StrUtil.isNotBlank(join) ? join : "暂无"));
            }
//            deviceRepairMapper.updateById(bpmDeviceRepairDO);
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
        List<BpmDeviceRepairDO> list = deviceRepairMapper.selectByInstance(processInstanceId);
        for (BpmDeviceRepairDO bpmDeviceRepairDO : list) {
            BpmDeviceRepairModuleRelationDO eqpRelation = bpmDeviceRepairModuleRelationMapper.selectByRelationId(bpmDeviceRepairDO.getId());
            List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(processInstanceId);
            List<TaskTimeConsumeDO> insertList = new ArrayList<>();
            for (BpmTaskRespVO task : tasks) {
                if (BpmProcessInstanceDeleteReasonEnum.isTaskDoneUser(task.getReason())
                        && Objects.nonNull(task.getEndTime())) {
                    TaskTimeConsumeDO taskTimeConsumeDO = new TaskTimeConsumeDO();
                    taskTimeConsumeDO.setEqpId(eqpRelation.getEqpId());
                    taskTimeConsumeDO.setRelationId(bpmDeviceRepairDO.getId());
                    taskTimeConsumeDO.setType("维修");
                    taskTimeConsumeDO.setProcessInstanceId(bpmDeviceRepairDO.getProcessInstanceId());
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
            taskTimeConsumeMapper.deleteByInstanceId(bpmDeviceRepairDO.getProcessInstanceId());
            taskTimeConsumeMapper.insertBatch(insertList);
        }
    }

    @Override
    public Boolean updateDisplay(List<Long> ids, Boolean displayFlag) {
        LambdaUpdateWrapper<BpmDeviceRepairDO> updateWrapper = new LambdaUpdateWrapper<>();
        if (CollUtil.isNotEmpty(ids)){
            updateWrapper.in(BpmDeviceRepairDO::getId,ids);
            updateWrapper.set(BpmDeviceRepairDO::getDisplayFlag,displayFlag);
            deviceRepairMapper.update(updateWrapper);
        }
        List<BpmDeviceRepairDO> list = deviceRepairMapper.selectBatchIds(ids);
        list.forEach(o->{
            Map<String, Object> param = new HashMap<>();
            param.put("displayFlag",o.getDisplayFlag());
            bpmUtilService.mqSecondProcess(o.getProcessInstanceId(),CHANGEDISPLAY.getType(),param);
        });
        return true;
    }

    @Override
    public Boolean dataTrans() {
        Map<Long, String> bpmDeviceRepairId_outRepairJson = bpmApi.getOutRepairsJson(GlobalConstants.out_repair_key);
        if (Objects.nonNull(bpmDeviceRepairId_outRepairJson)){
            for (Map.Entry<Long, String> longStringEntry : bpmDeviceRepairId_outRepairJson.entrySet()) {
                saveRepairLife(longStringEntry.getValue(),longStringEntry.getKey());
            }
        }
        return true;
    }

    private void saveRepairLife(String json, Long relationId) {
        BpmDeviceRepairDO repairDO = deviceRepairMapper.selectById(relationId);
        if (Objects.isNull(repairDO) || Objects.isNull(repairDO.getEndTime())){
            return;
        }
        List<RepairVO.Item> repairs = JSONUtil.toList(json, RepairVO.Item.class);
        if (CollUtil.isNotEmpty(repairs)) {
            for (RepairVO.Item item : repairs) {
                // 创建备件寿命信息
                createRepairLifeDO(item,relationId,repairDO.getEndTime());
            }
        }
    }


    private void createRepairLifeDO(RepairVO.Item item,Long relationId,LocalDateTime date){
        // 存在实际出库 && 出库数量>0
        if (Objects.nonNull(item) && Objects.nonNull(item.getActualCnt()) && item.getActualCnt() > 0) {
            // repair层级 内容为倒数第一为物料编码  倒数第二为物料所在仓库id
            List<Object> repair = item.getRepair();
            if (Objects.nonNull(repair) && repair.size() >= 2) {
                String repairNumber = Convert.toStr(repair.get(repair.size() - 1));
                List<RepairDO> repairDOS = repairMapper.selectByRepairNumber(repairNumber);
                if (repairDOS.isEmpty()){
                    return;
                }
                // 设备信息
                BpmDeviceRepairModuleRelationDO relation = bpmDeviceRepairModuleRelationMapper.selectByRelationId(relationId);
                if (Objects.isNull(relation)){
                    return;
                }
                List<EqpModuleRepairSimpleVO> components = new ArrayList<>();
                if (CollUtil.isNotEmpty(item.getComponents())){
                    for (String componentJson : item.getComponents()) {
                        JSON parse = JSONUtil.parse(componentJson);
                        EqpModuleRepairSimpleVO component = parse.toBean(new cn.hutool.core.lang.TypeReference<EqpModuleRepairSimpleVO>() {});
                        if (Objects.nonNull(component)){
                            components.add(component);
                        }
                    }
                }
                // 如果没有该备件
                if (CollUtil.isNotEmpty(components)){
                    for (EqpModuleRepairSimpleVO component : components) {
                        RepairLifeDO repairLifeDO = new RepairLifeDO();
                        repairLifeDO.setManualFlag(false);
                        repairLifeDO.setComponent(component.getModuleName());
                        repairLifeDO.setKeyRepair(component.getKeyRepair());
                        repairLifeDO.setEqpName(relation.getEqpName());
                        repairLifeDO.setEqpId(relation.getEqpId());
                        repairLifeDO.setRepairNumber(repairNumber);
                        RepairDO repairInfo = repairDOS.get(0);
                        repairLifeDO.setRepairId(repairInfo.getId());
                        repairLifeDO.setRepairName(repairInfo.getRepairName());
                        LocalDateTime overTime = LocalDateTime.now();
                        if (Objects.nonNull(repairInfo.getLifeMonitor()) && Objects.nonNull(repairInfo.getLifeMonitorUnit())){
                            switch (repairInfo.getLifeMonitorUnit()) {
                                case "天":
                                    overTime = date.plusDays(Convert.toLong(repairInfo.getLifeMonitor()));
                                    break;
                                case "月":
                                    overTime = date.plusMonths(Convert.toLong(repairInfo.getLifeMonitor()));
                                    break;
                                case "年":
                                    overTime = date.plusYears(Convert.toLong(repairInfo.getLifeMonitor()));
                                    break;
                            }
                            // 当前时间跟过期时间间隔时长
                            Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), overTime);
                            // 剩余天数
                            int days =(int) between.toDays();
                            repairLifeDO.setLife(days);
                        }
                        RepairLifeDO find = repairLifeMapper.selectOneByModuleAndKeyRepair(repairLifeDO.getEqpId(),
                                repairLifeDO.getComponent(), repairLifeDO.getKeyRepair(),null);
                        if (Objects.nonNull(find)){
                            repairLifeDO.setId(find.getId());
                        }
                        repairLifeMapper.saveOrUpdateBatch(Collections.singletonList(repairLifeDO));
                    }
                }else {
                    RepairLifeDO repairLifeDO = new RepairLifeDO();
                    repairLifeDO.setManualFlag(false);
                    repairLifeDO.setEqpName(relation.getEqpName());
                    repairLifeDO.setEqpId(relation.getEqpId());
                    repairLifeDO.setRepairNumber(repairNumber);
                    RepairDO repairInfo = repairDOS.get(0);
                    repairLifeDO.setRepairId(repairInfo.getId());
                    repairLifeDO.setRepairName(repairInfo.getRepairName());
                    LocalDateTime overTime = LocalDateTime.now();
                    if (Objects.nonNull(repairInfo.getLifeMonitor()) && Objects.nonNull(repairInfo.getLifeMonitorUnit())){
                        switch (repairInfo.getLifeMonitorUnit()) {
                            case "天":
                                overTime = date.plusDays(Convert.toLong(repairInfo.getLifeMonitor()));
                                break;
                            case "月":
                                overTime = date.plusMonths(Convert.toLong(repairInfo.getLifeMonitor()));
                                break;
                            case "年":
                                overTime = date.plusYears(Convert.toLong(repairInfo.getLifeMonitor()));
                                break;
                        }
                        // 当前时间跟过期时间间隔时长
                        Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), overTime);
                        // 剩余天数
                        int days =(int) between.toDays();
                        repairLifeDO.setLife(days);
                    }
                    repairLifeMapper.insert(repairLifeDO);
                }

            }
        }
    }

    @Override
    public void changeStatusByPosition(String processInstanceId,String position) {
        List<BpmDeviceRepairDO> list = deviceRepairMapper.selectByInstance(processInstanceId);
        list.forEach(o->{
            BpmDeviceRepairModuleRelationDO relation = bpmDeviceRepairModuleRelationMapper.selectByRelationId(o.getId());
            EqpDO eqpDO = eqpMapper.selectById(relation.getEqpId());
            if (Objects.isNull(eqpDO)){
                return;
            }
            // 如果是结束状态更新
            if ("end".equals(position)){
                // 有其他的进行中的维修工单 结束
                BpmDeviceRepairDO find = deviceRepairMapper.selectLastLimitOne(eqpDO.getId());
                if (Objects.nonNull(find)){
                    return;
                }
                // 有其他的进行中的保养工单 更新状态
                BpmDeviceMaintanenceDO findMaintanence = bpmDeviceMaintanenceMapper.selectLastLimitOne(eqpDO.getId());
                if (Objects.nonNull(findMaintanence)){
                    statusApi.changeStatusByLogic(relation.getEqpId(),"System_Maintenance");
                    return;
                }
            }
            // 保养下状态流转所有配置
            List<EqpStatusConfig> allStatusConfig = bpmUtilService.getAllStatusConfig();
            // 保留维修的状态流转配置
            allStatusConfig.removeIf(config->!Objects.equals("维修",config.getType()));
            for (EqpStatusConfig config : allStatusConfig) {
                // 如果设置了设备类型 && 不包含当前设备类型 跳过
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
        List<BpmDeviceRepairDO> list = deviceRepairMapper.selectByInstance(processInstanceId);
        list.forEach(o->{
            BpmDeviceRepairModuleRelationDO relation = bpmDeviceRepairModuleRelationMapper.selectByRelationId(o.getId());
            statusApi.changeStatusByLogic(relation.getEqpId(),logic);
        });
    }

    @Override
    public PageResult<BpmRepairSimpleRespVO> getPageOuter(BpmDeviceRepairPageReqVO pageVO) {
        // TODO 鉴权当前用户拥有设备权限

        Page<BpmDeviceRepairDO> page = deviceRepairMapper.getPageByEqpId(pageVO);
        EqpDO eqpDO = eqpMapper.selectById(pageVO.getEqpId());
        List<BpmRepairSimpleRespVO> list = new ArrayList<>();
        for (BpmDeviceRepairDO record : page.getRecords()) {
            BpmRepairSimpleRespVO res = buildSimpleRespVo(record, eqpDO.getEqpName());
            list.add(res);
        }
        PageResult<BpmRepairSimpleRespVO> result = new PageResult<>();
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
    private BpmRepairSimpleRespVO buildSimpleRespVo(BpmDeviceRepairDO record,String eqpName){
        BpmRepairSimpleRespVO res = new BpmRepairSimpleRespVO();
        res.setId(record.getId());
        res.setEqpName(eqpName);
        res.setDirector(record.getDirector());
        res.setCreateTime(record.getCreateTime());
        res.setType(record.getType());
        res.setTaskStatus(BpmPmsWrapperEnum.getName(record.getWrapResult()));
        res.setTaskResult(BpmProcessInstanceResultEnum.getName(record.getResult()));
        res.setProcessInstanceId(record.getProcessInstanceId());
        res.setWorkPeriod(bpmUtilService.getWorkPeriod(res.getProcessInstanceId()));

        // <清洗字段，映射json>
        Map<String, String> column_mapKeyValJson = bpmUtilService.getRepairTableKey();
        Map<String, Object> tableData = bpmUtilService.getTableData(res.getId(), column_mapKeyValJson);

        res.setBigRepair(Convert.toStr(tableData.get("是否大修")));
        res.setRepairContent(Convert.toStr(tableData.get("维修内容")));
        res.setErrorDescription(Convert.toStr(tableData.get("故障现象描述")));
        res.setErrorType(Convert.toStr(tableData.get("故障类型")));
        res.setAttendUser(Convert.toStr(tableData.get("参与人员")));
        res.setErrorReason(Convert.toStr(tableData.get("设备故障原因")));
        return res;
    }

    @Override
    public Boolean getByRelationId(String processInstanceId) {
        List<BpmDeviceRepairDO> list = deviceRepairMapper.selectList(new LambdaQueryWrapperX<BpmDeviceRepairDO>()
                .eq(BpmDeviceRepairDO::getRelationProcessInstanceId, processInstanceId));
        return CollUtil.isNotEmpty(list);
    }

    @Override
    public AutoDataDto autoData(String processInstanceId) {
        List<BpmDeviceRepairDO> list = deviceRepairMapper.selectByInstance(processInstanceId);
        Assert.notNull(list,"未找到对应的维修工单");
        BpmDeviceRepairDO repairDO = list.get(0);
        AutoDataDto res = new AutoDataDto();
        BpmDeviceRepairModuleRelationDO relation = bpmDeviceRepairModuleRelationMapper.selectByRelationId(repairDO.getId());
        EqpDO eqpDO = eqpMapper.selectById(relation.getEqpId());
        res.setEqpName(eqpDO.getEqpName());
        res.setDepartment(eqpDO.getDepartment());
        res.setProcess(eqpDO.getProcess());
        // 任务创建时间-》生产报修时间
        res.setToRepairTime(LocalDateTimeUtil.format(repairDO.getCreateTime(),"yyyy-MM-dd HH:mm:ss"));
        List<BpmTaskExtDO> taskList = bpmTaskExtMapper.selectByProcessInstanceId(processInstanceId);
        // 第一条维修记录的创建时间-》维修开始时间
        Optional<BpmTaskExtDO> start = taskList.stream().filter(o -> "维修".equals(o.getName())).min(Comparator.comparing(BaseDO::getCreateTime));
        start.ifPresent(o -> res.setStartRepairTime(LocalDateTimeUtil.format(o.getCreateTime(),"yyyy-MM-dd HH:mm:ss")));
        // 维修通过的最后一条创建时间
        Optional<BpmTaskExtDO> end = taskList.stream().filter(o -> "维修".equals(o.getName()))
                .filter(o -> Objects.equals(BpmProcessInstanceResultEnum.APPROVE.getResult(), o.getResult())).max(Comparator.comparing(BaseDO::getCreateTime));
        end.ifPresent(o->{
            res.setEndRepairTime(LocalDateTimeUtil.format(o.getEndTime(),"yyyy-MM-dd HH:mm:ss"));
            AdminUserDO weixiuUser = adminUserMapper.selectById(o.getAssigneeUserId());
            if (Objects.nonNull(weixiuUser)){
                res.setRepairUser(weixiuUser.getNickname());
            }
        });
        AdminUserDO adminUserDO = adminUserMapper.selectById(repairDO.getUserId());
        if (Objects.nonNull(adminUserDO)){
            res.setToRepairUser(adminUserDO.getNickname());
        }
        Optional<BpmTaskExtDO> jiedan = taskList.stream().filter(o -> "接单".equals(o.getName()))
                .filter(o -> Objects.equals(BpmProcessInstanceResultEnum.APPROVE.getResult(), o.getResult())).max(Comparator.comparing(BaseDO::getCreateTime));
        jiedan.ifPresent(o->{
            AdminUserDO jiedanUser = adminUserMapper.selectById(o.getAssigneeUserId());
            if (Objects.nonNull(jiedanUser)){
                res.setJiedanUser(jiedanUser.getNickname());
            }
        });

        Optional<BpmTaskExtDO> yanshou = taskList.stream().filter(o -> "制造验收".equals(o.getName()))
                .filter(o -> Objects.equals(BpmProcessInstanceResultEnum.APPROVE.getResult(), o.getResult())).max(Comparator.comparing(BaseDO::getCreateTime));
        yanshou.ifPresent(o->{
            AdminUserDO yanshouUser = adminUserMapper.selectById(o.getAssigneeUserId());
            if (Objects.nonNull(yanshouUser)){
                res.setAcceptanceUser(yanshouUser.getNickname());
            }
        });
        return res;
    }

    @Override
    @TenantIgnore
    public List<TaskTimeConsumeDO> getTaskTime(Long id) {
        LambdaQueryWrapperX<TaskTimeConsumeDO> wrapper = new LambdaQueryWrapperX<>();
        wrapper.eq(TaskTimeConsumeDO::getRelationId, id);
        wrapper.eq(TaskTimeConsumeDO::getType, "维修");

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

            // 修改bpm_device_repair
            BpmDeviceRepairDO bpmDeviceRepairDO = deviceRepairMapper.selectById(relationId);
            bpmDeviceRepairDO.setCreateTime(list.get(0).getCreateTime());
            bpmDeviceRepairDO.setEndTime(list.get(list.size() - 1).getEndTime());
            bpmDeviceRepairDO.setUpdateTimeFlag(true);
            deviceRepairMapper.updateById(bpmDeviceRepairDO);

            // 修改bpm_device_repair_module_relation
            BpmDeviceRepairModuleRelationDO moduleRelationDO = bpmDeviceRepairModuleRelationMapper.selectByRelationId(relationId);
            moduleRelationDO.setCreateTime(list.get(0).getCreateTime());
            bpmDeviceRepairModuleRelationMapper.updateById(moduleRelationDO);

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
                    deviceRepairMapper.updateActHiTaskInst(processInstanceId, task.getTaskName(), task.getCreateTime(),
                            task.getEndTime(), between.toMillis());
                }
            }


            // 修改表单值 保养节点
            if (list.size() > 1){
                updateVariable(list.get(1).getCreateTime(),list.get(1).getEndTime(),bpmDeviceRepairDO);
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
     * @param bpmDeviceRepairDO
     */
    private void updateVariable(LocalDateTime createTime, LocalDateTime endTime, BpmDeviceRepairDO bpmDeviceRepairDO) {
        // 修改表单值
        try {
            Map<String, Object> variables = JsonUtils.parseObject(bpmDeviceRepairDO.getFormData(), HashMap.class);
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
                bpmDeviceRepairDO.setFormData(JsonUtils.toJsonString(variables));
                deviceRepairMapper.updateById(bpmDeviceRepairDO);
            }
            BpmProcessInstanceExtDO processInstance = bpmProcessInstanceExtMapper.selectByProcessInstanceId(bpmDeviceRepairDO.getProcessInstanceId());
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

    @Override
    public List<String> getErrorTypeList() {
        return deviceRepairFormExtraMapper.selectList(new LambdaQueryWrapper<DeviceRepairFormExtraDO>()
                .select(DeviceRepairFormExtraDO::getDisplayName,DeviceRepairFormExtraDO::getDisplayValue)
                        .eq(DeviceRepairFormExtraDO::getDisplayName,"故障类型").groupBy(DeviceRepairFormExtraDO::getDisplayValue))
                .stream().map(DeviceRepairFormExtraDO::getDisplayValue).collect(Collectors.toList());
    }

    private String toTime2(Long millis) {
        String hms = String.format("%02d:%02d:%02d", TimeUnit.MILLISECONDS.toHours(millis), TimeUnit.MILLISECONDS.toMinutes(millis) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(millis)), TimeUnit.MILLISECONDS.toSeconds(millis) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millis)));
        return hms;
    }

}
