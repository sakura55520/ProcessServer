package com.cczn.pms.module.bpm.service.bpmutilservice;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.module.bpm.api.formdata.FormColumnConfig;
import com.cczn.pms.module.bpm.api.status.EqpStatusConfig;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.RepairVO;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceUtilBaseRespVo;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmTaskExcelVo;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmTaskRespExcel;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.convert.task.BpmTaskConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.*;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmProcessDefinitionExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.devicecheckformextra.DeviceCheckFormExtraDO;
import com.cczn.pms.module.bpm.dal.dataobject.devicemaintanenceformextra.DeviceMaintanenceFormExtraDO;
import com.cczn.pms.module.bpm.dal.dataobject.devicerepairformextra.DeviceRepairFormExtraDO;
import com.cczn.pms.module.bpm.dal.dataobject.otherprocess.OtherProcessDO;
import com.cczn.pms.module.bpm.dal.dataobject.otherprocessformextra.OtherProcessFormExtraDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmProcessInstanceExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmTaskExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindassignrule.TreeNodeBindAssignRuleDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence.BpmDeviceMaintanenceMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.checkdetail.CheckDetailMapper;
import com.cczn.pms.module.bpm.dal.mysql.devicecheckformextra.DeviceCheckFormExtraMapper;
import com.cczn.pms.module.bpm.dal.mysql.devicemaintanenceformextra.DeviceMaintanenceFormExtraMapper;
import com.cczn.pms.module.bpm.dal.mysql.devicerepairformextra.DeviceRepairFormExtraMapper;
import com.cczn.pms.module.bpm.dal.mysql.otherprocess.OtherProcessMapper;
import com.cczn.pms.module.bpm.dal.mysql.otherprocessformextra.OtherProcessFormExtraMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmProcessInstanceExtMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmTaskExtMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindmodulerelation.TreeNodeBindModuleRelationMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsLedgerEnum;
import com.cczn.pms.module.bpm.enums.definition.MqTypeEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceDeleteReasonEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceResultEnum;
import com.cczn.pms.module.bpm.parser.DataRes;
import com.cczn.pms.module.bpm.parser.Parse;
import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckServiceImpl;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceServiceImpl;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairServiceImpl;
import com.cczn.pms.module.bpm.service.definition.BpmBindTaskAssignRuleService;
import com.cczn.pms.module.bpm.service.definition.BpmProcessDefinitionService;
import com.cczn.pms.module.bpm.service.definition.dto.TaskUserDto;
import com.cczn.pms.module.bpm.service.devicecheckformextra.DeviceCheckFormExtraService;
import com.cczn.pms.module.bpm.service.devicerepairformextra.DeviceRepairFormExtraService;
import com.cczn.pms.module.bpm.service.otherprocess.OtherProcessServiceImpl;
import com.cczn.pms.module.bpm.service.task.BpmProcessInstanceService;
import com.cczn.pms.module.bpm.service.task.BpmTaskService;
import com.cczn.pms.module.notification.api.send.NotificationSendApi;
import com.cczn.pms.module.system.api.dict.DictDataApi;
import com.cczn.pms.module.system.api.dict.dto.DictDataRespDTO;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleRepairSimpleVO;
import com.cczn.pms.module.system.controller.admin.user.vo.user.UserSimpleRespVO;
import com.cczn.pms.module.system.convert.user.UserConvert;
import com.cczn.pms.module.system.dal.dataobject.dict.DictDataDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.dataobject.repairlife.RepairLifeDO;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import com.cczn.pms.module.system.dal.mysql.repairlife.RepairLifeMapper;
import com.cczn.pms.module.system.dal.mysql.user.AdminUserMapper;
import com.cczn.pms.module.system.service.dict.DictDataService;
import com.cczn.pms.module.system.service.user.AdminUserService;
import com.fasterxml.jackson.core.type.TypeReference;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.runtime.ProcessInstance;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.dao.DeadlockLoserDataAccessException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.retry.support.RetrySynchronizationManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.zeroturnaround.zip.ZipUtil;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.framework.excel.core.util.ExcelUtils.write2;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.MODEL_MODULE_RELATION_NOT_EXISTS;
import static com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum.*;
import static com.cczn.pms.module.system.enums.GlobalConstants.MQ_QUEUE;
import static com.cczn.pms.module.system.enums.GlobalConstants.out_repair_key;

/**
 * BPM 机器点检工作流 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class BpmUtilServiceImpl implements BpmUtilService {

    @Resource
    private NotificationSendApi notificationSendApi;

    @Resource
    private BpmProcessInstanceExtMapper bpmProcessInstanceExtMapper;

    @Resource
    private BpmProcessDefinitionService bpmProcessDefinitionService;

    @Resource
    private BpmProcessInstanceService processInstanceService;


    @Resource
    private BpmBindTaskAssignRuleService bpmTaskAssignRuleService;


    @Resource
    private AdminUserService userService;

    @Resource
    private BpmTaskService bpmTaskService;

//    @Resource
//    private BpmModelModuleRelationMapper bpmModelModuleRelationMapper;

    @Resource
    private TreeNodeBindModuleRelationMapper treeNodeBindModuleRelationMapper;

    @Resource
    private AdminUserMapper adminUserMapper;

    @Resource
    private DictDataService dictDataService;

    @Resource
    private DictDataApi dictDataApi;

    @Resource
    private DeviceRepairFormExtraMapper deviceRepairFormExtraMapper;

    @Resource
    private DeviceRepairFormExtraService deviceRepairFormExtraService;

    @Resource
    @Lazy
    private BpmDeviceRepairMapper deviceRepairMapper;

    @Resource
    @Lazy
    private BpmDeviceCheckMapper deviceCheckMapper;

    @Resource
    private DeviceCheckFormExtraMapper deviceCheckFormExtraMapper;

    @Resource
    private DeviceCheckFormExtraService deviceCheckFormExtraService;

    @Resource
    @Lazy
    private BpmDeviceCheckModuleRelationMapper bpmDeviceCheckModuleRelationMapper;

    @Resource
    private CheckDetailMapper checkDetailMapper;

    @Resource
    private RabbitTemplate rabbitTemplate;

    @Resource
    private BpmDeviceMaintanenceMapper deviceMaintanenceMapper;

    @Resource
    private BpmDeviceMaintanenceModuleRelationMapper bpmDeviceMaintanenceModuleRelationMapper;

    @Resource
    private DeviceMaintanenceFormExtraMapper deviceMaintanenceFormExtraMapper;

    @Resource
    private RepairLifeMapper repairLifeMapper;

    @Resource
    private BpmDeviceRepairModuleRelationMapper repairModuleRelationMapper;


    @Resource
    private RepairMapper repairMapper;

    @Value("${secondProcess:true}")
    private Boolean secondProcess;

    @Resource
    private BpmTaskExtMapper bpmTaskExtMapper;

    @Resource
    private OtherProcessFormExtraMapper otherProcessFormExtraMapper;

    @Resource
    private OtherProcessMapper otherProcessMapper;

    @Resource
    private RedissonClient redissonClient;

    // 确保通过代理调用
    @Autowired
    @Lazy
    private BpmUtilServiceImpl selfProxy;

    @Override
    public List<FormColumnConfig> getAllAlias(String processKey) {
        List<DictDataRespDTO> columns = new ArrayList<>();
        switch (processKey) {
            case BpmDeviceRepairServiceImpl.PROCESS_KEY:
                columns = dictDataApi.getEnabledDictDataListByType(
                        "repair_form_column_config");
                break;
            case BpmDeviceCheckServiceImpl.PROCESS_KEY:
                columns = dictDataApi.getEnabledDictDataListByType(
                        "check_form_column_config");
                break;
            case BpmDeviceMaintanenceServiceImpl.PROCESS_KEY:
                columns = dictDataApi.getEnabledDictDataListByType(
                        "maintanence_form_column_config");
                break;
            case OtherProcessServiceImpl.PROCESS_KEY:
                columns = dictDataApi.getEnabledDictDataListByType(
                        "other_form_column_config");
                break;
        }


        List<FormColumnConfig> aliases = new ArrayList<>();
        columns.forEach(dict -> {
            try {
                JSON parse = JSONUtil.parse(dict.getValue());
                FormColumnConfig options = parse.toBean(new cn.hutool.core.lang.TypeReference<FormColumnConfig>() {
                });
                // 不为空 去除首尾空白
                if (StrUtil.isNotBlank(options.getRowNum())) {
                    options.setRowNum(options.getRowNum().trim());
                } else {
                    options.setRowNum(null);
                }
                aliases.add(options);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        return aliases;
    }

    @Override
    public List<EqpStatusConfig> getAllStatusConfig() {
        List<DictDataRespDTO> columns = dictDataApi.getEnabledDictDataListByType("eqp_status_config");

        List<EqpStatusConfig> configs = new ArrayList<>();
        columns.forEach(dict -> {
            try {
                JSON parse = JSONUtil.parse(dict.getValue());
                EqpStatusConfig config = parse.toBean(new cn.hutool.core.lang.TypeReference<EqpStatusConfig>() {
                });
                // 有任一配置值为空 跳过
                if (StrUtil.isBlank(config.getLogicName())
                        || StrUtil.isBlank(config.getPosition())){
                    return;
                }
                configs.add(config);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        return configs;
    }


    @Override
    public void exportInstanceToZip(String processKey, HttpServletResponse response, String uuid,
                                    BpmPmsLedgerEnum ledgerEnum,
                                    List<BpmTaskExcelVo> excelVos, List<BpmTaskRespVO> tasks) throws IOException {
        mkdirp("ledger-export/" + uuid);
        mkdirp("ledger-export/" + uuid + "/data/");
        write2("ledger-export/" + uuid + "/" + ledgerEnum.name() + ".xlsx",
                ledgerEnum.name(),
                BpmTaskExcelVo.class,
                excelVos, "工单详情", BpmTaskRespExcel.class,
                BpmTaskConvert.INSTANCE.convertToExcel(tasks));

        List<FormColumnConfig> allConfig = getAllAlias(processKey);
        Map<String, String> columnTypes = new HashMap<>();
        Map<String, ExportFormWidget> columnWidget = new HashMap<>();
        excelVos.forEach(excelVo -> {
            parseFormData(excelVo.getFormConf(),
                    columnTypes, columnWidget);

            Map<String, List<DataRes>> data = Parse.parseExport(allConfig,
                    parseData(excelVo.getFormData()), columnWidget);

            StringBuffer sb = new StringBuffer();
            data.forEach((k, listV) -> {
                for (DataRes v : listV) {
                    sb.append(k);
                    sb.append(":");
                    sb.append(JsonUtils.toJsonString(v.getData()));
                    sb.append("\n");
                }
            });
            try {
                File config =
                        new File("ledger-export/" + uuid + "/" + "data/" + ledgerEnum + excelVo.getId() + ".txt");

                PrintWriter writer = new PrintWriter(config);
                writer.print(sb.toString());
                writer.close();
            } catch (Exception e) {
                log.error("write {} error", "ledger-export/" + uuid + "/" +
                        "data/" + ledgerEnum + excelVo.getId() + ".txt", e);
            }

        });

        {
            writeToZipFile("ledger-export/" + uuid, "ledger-export/" + uuid + ".zip");
        }
        {
            File zipFile = new File("ledger-export" + "/" + uuid +
                    ".zip");

            response.setContentType("application/zip");
            response.addHeader("Content-Disposition",
                    "attachment; filename=" + ledgerEnum + ".zip");
            response.setContentLength((int) zipFile.length());

            try {
                FileInputStream fileInputStream = new FileInputStream(zipFile);
                OutputStream responseOutputStream = response.getOutputStream();
                int bytes;
                while ((bytes = fileInputStream.read()) != -1) {
                    responseOutputStream.write(bytes);
                }
            } catch (IOException e) {
                log.error("Exception:", e);
            }
        }
    }

    @Override
    @DataPermission(enable = false)
    public void fillUser(List<BpmTaskExcelVo> vos) {
        Set<Long> userIds =
                vos.stream().map(BpmTaskExcelVo::getUserId).collect(Collectors.toSet());
        List<AdminUserDO> users = userService.getUserList(userIds);
        vos.forEach(vo -> {
            users.forEach(user -> {
                if (user.getId().equals(vo.getUserId())) {
                    vo.setUserName(user.getNickname());
                }
            });
        });
    }

    public void fillDataAndConf(List<BpmTaskExcelVo> vos, List<BpmProcessInstanceExtDO> bpmProcessInstanceExtDOS, List<BpmProcessDefinitionExtDO> extDOS) {
        vos.forEach(vo -> {
            bpmProcessInstanceExtDOS.forEach(bpmProcessInstanceExtDO -> {
                if (StringUtil.equals(bpmProcessInstanceExtDO.getProcessInstanceId(), vo.getProcessInstanceId())) {
                    vo.setFormData(JsonUtils.toJsonString(bpmProcessInstanceExtDO.getFormVariables()));
                    extDOS.forEach(extDO -> {
                        if (StringUtil.equals(extDO.getProcessDefinitionId(),
                                bpmProcessInstanceExtDO.getProcessDefinitionId())) {
                            vo.setFormConf(extDO.getFormConf());
                        }
                    });
                }
            });
        });
    }


    public static void mkdirp(String dir) {
        File f = new File(dir);
        f.mkdirs();
    }


    public static void writeToZipFile(String path, String outPath) {

        log.info("Writing file {} to zip file", path);

        ZipUtil.pack(new File(path), new File(outPath));

    }


    @Override
    @DataPermission(enable = false)
    public void exportTask(String processKey, BpmPmsLedgerEnum ledgerEnumType, HttpServletResponse response, String uuid,
                           List<BpmTaskExcelVo> excelVos) throws IOException {
        fillUser(excelVos);
        Set<String> processInstanceIds =
                excelVos.stream().map(BpmTaskExcelVo::getProcessInstanceId).collect(Collectors.toSet());

        List<BpmProcessInstanceExtDO> bpmProcessInstanceExtDOS =
                bpmProcessInstanceExtMapper.selectByProcessInstanceIds(processInstanceIds);

        Set<String> processDefinitionIds =
                bpmProcessInstanceExtDOS.stream().map(BpmProcessInstanceExtDO::getProcessDefinitionId).collect(Collectors.toSet());

        List<BpmProcessDefinitionExtDO> extDOS =
                bpmProcessDefinitionService.getDefinitionByDefinitionIds(processDefinitionIds);

        fillDataAndConf(excelVos, bpmProcessInstanceExtDOS, extDOS);

        List<BpmTaskRespVO> tasks = new CopyOnWriteArrayList<>();
        processInstanceIds.parallelStream().forEach(task -> {
            try {
                List<BpmTaskRespVO> task1 =
                        bpmTaskService.getTaskListByProcessInstanceId(task);
                tasks.addAll(task1);
            } catch (Exception e) {
                log.error("流程：{}出错", task, e);
            }

        });
        exportInstanceToZip(processKey, response, uuid, ledgerEnumType, excelVos,
                tasks);
    }

    //    @Override
    @DataPermission(enable = false)
    public static void parseFormData(
            String formJson,
            Map<String, String> types,
            Map<String, ExportFormWidget> columnWidget) {
        try {
            ExportFormRoot root = JsonUtils.parseObject(formJson,
                    ExportFormRoot.class);

            scanRoot(root, types, columnWidget);
        } catch (Exception e) {
            log.error("解析表单结构失败 {}", e);
        }
    }

    public static Map<String, Object> parseData(String formData) {
        try {
            Map<String, Object> data = JsonUtils.parseObject(formData,
                    HashMap.class);
            return data;
        } catch (Exception e) {
            log.error("解析表单结构失败 {}", e);
        }
        return new HashMap<>();

    }

    public static void main(String[] args) {
        Map<String, Object> data = JsonUtils.parseObject("{\"pictureupload21186\":[{\"url\":\"http://10.10.16.81:84/admin-api/infra/file/4/get/null-4287bf4e-8d8d-49fb-8018-594288dac033\",\"response\":{\"data\":\"http://10.10.16.81:84/admin-api/infra/file/4/get/null-4287bf4e-8d8d-49fb-8018-594288dac033\"}}],\"pictureupload73997\":[{\"url\":\"http://10.10.16.81:84/admin-api/infra/file/4/get/null-7107f782-f46c-4c70-a76b-7c1d4d72c86c\",\"response\":{\"data\":\"http://10.10.16.81:84/admin-api/infra/file/4/get/null-7107f782-f46c-4c70-a76b-7c1d4d72c86c\"}}],\"radio104185\":1,\"EQP\":{\"label\":\"烧结炉D04\",\"value\":1150},\"pmsEqpNames\":\"烧结炉D04\",\"pmsInstanceId\":\"9dd863d4-b40e-11ee-b25b-0242e27c38d2\"}",
                new TypeReference<Map<String, Object>>() {
                });
        System.out.println(data);
    }

    private static void scanRoot(
            ExportFormRoot root, Map<String, String> types, Map<String, ExportFormWidget> columnWidget) {
        if (root == null) {
            return;
        }
        if (root.getWidgetList() != null) {
            root.widgetList.forEach(exportFormWidget -> {
                scanWidget(exportFormWidget, types, columnWidget);
            });
        }
    }

    private static void scanCol(
            ExportFormCol root, Map<String, String> types, Map<String, ExportFormWidget> columnWidget) {
        if (root.getWidgetList() != null) {
            root.getWidgetList().forEach(exportFormWidget -> scanWidget(
                    exportFormWidget, types, columnWidget));
        }
    }

    private static void scanRow(
            ExportFormRow root, Map<String, String> types, Map<String, ExportFormWidget> columnWidget) {
        if (root.getCols() != null) {
            root.getCols().forEach(exportFormCol -> scanCol(
                    exportFormCol, types, columnWidget));
        }
    }


    private static void scanTab(
            ExportFormTab root, Map<String, String> types, Map<String, ExportFormWidget> columnWidget) {
        if (root.getWidgetList() != null) {
            root.getWidgetList().forEach(exportFormWidget -> scanWidget(
                    exportFormWidget, types, columnWidget));
        }
    }

    private static void scanWidget(
            ExportFormWidget root, Map<String, String> types, Map<String, ExportFormWidget> columnWidget) {

        if (!StringUtils.isEmpty(root.getType()) && root.getOptions() != null) {
            types.put(root.getOptions().getName(), root.getType());
            columnWidget.put(root.getOptions().getName(), root);
        }

        if (root.getRows() != null) {
            root.getRows().forEach(exportFormRow -> scanRow(exportFormRow, types, columnWidget));
        }
        if (root.getCols() != null) {
            root.getCols().forEach(exportFormCol -> scanCol(exportFormCol, types, columnWidget));
        }
        if (root.getTabs() != null) {
            root.getTabs().forEach(exportFormTab -> scanTab(exportFormTab, types, columnWidget));
        }
        if (root.getWidgetList() != null) {
            root.getWidgetList().forEach(exportFormWidget -> scanWidget(
                    exportFormWidget, types, columnWidget));
        }
    }

    @Override
    @DataPermission(enable = false)
    public void newNotificationMessage(String processInstanceId,
                                       List<BpmDeviceRepairModuleRelationDO> eqps,
                                       Integer taskStatus,boolean sendFlag) {
        try {

            List<BpmTaskRespVO> tasks =
                    bpmTaskService.getTaskListByProcessInstanceId(processInstanceId);
            tasks =
                    tasks.stream().filter(v -> BpmProcessInstanceResultEnum.PROCESS.getResult().equals(v.getResult())).collect(Collectors.toList());

            ProcessInstance instance = processInstanceService.getProcessInstance(processInstanceId);

            BpmProcessInstanceExtDO instanceExtDO =
                    bpmProcessInstanceExtMapper.selectByProcessInstanceId(processInstanceId);

            List<TreeNodeBindAssignRuleDO> taskAssignRuleDO =
                    bpmTaskAssignRuleService.getTaskAssignRuleListByProcessDefinitionId(instanceExtDO.getTreeNodeBindId(), instance.getProcessDefinitionId(), tasks.get(0).getDefinitionKey());

            Set<Long> userIds =
                    tasks.stream().map(t -> t.getAssigneeUser().getId()).collect(Collectors.toSet());

            Map<String, Object> params = new HashMap<>();
            if (eqps != null) {
                params.put("eqps",
                        eqps.stream().map(BpmDeviceRepairModuleRelationDO::getEqpName).collect(Collectors.toSet()));
            }
            params.put("userIds", userIds);
            notificationSendApi.send(taskAssignRuleDO.get(0).getNotificationKey(), params,sendFlag);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    @DataPermission(enable = false)
    public Set<Long> getUserIds(String processInstanceId) {
        HistoricProcessInstance definition = processInstanceService.getHistoricProcessInstance(processInstanceId);

        BpmProcessInstanceExtDO instanceExtDO =
                bpmProcessInstanceExtMapper.selectByProcessInstanceId(processInstanceId);

        List<TaskUserDto> tasks =
                bpmTaskAssignRuleService.getUserIds(instanceExtDO.getTreeNodeBindId(),
                        definition.getProcessDefinitionId(),processInstanceId);
        Set<Long> userIds = new HashSet<>();
        tasks.forEach(task -> {
            userIds.addAll(task.getUserIds());
        });
        return userIds;
    }

    @Override
    @DataPermission(enable = false)
    public String getFlowKey(Long eqpId, Long processTreeId) {
        TreeNodeBindModuleRelationDO r = treeNodeBindModuleRelationMapper.selectOne(eqpId, processTreeId);

//        BpmModelModuleRelationDO r = bpmModelModuleRelationMapper.selectOne(eqpId, processTreeId);
        if (r == null || r.getId() == null) {
            throw exception(MODEL_MODULE_RELATION_NOT_EXISTS);
        }
        return r.getFlowKey();
    }

    @Override
    @DataPermission(enable = false)
    public void fillIssueUser(BpmDeviceUtilBaseRespVo vo, Long userId) {
        try {
            AdminUserDO user = adminUserMapper.simpleSelect(userId);
            if (user == null) {
                user = new AdminUserDO();
            }
            vo.setIssueUser(UserConvert.INSTANCE.convert04(user));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    @DataPermission(enable = false)
    public void fillTaskUsers(BpmDeviceUtilBaseRespVo vo, String processInstanceId, Long userId) {
        Set<String> jiedanKeys = getJiedanKeys();
        Map<String, Set<Long>> directorsKeysMap = getDirectorsKeys();
        Set<String> directorsKeys = directorsKeysMap.keySet();
        Set<Long> directorIds = new HashSet<>();
        HistoricProcessInstance definition = processInstanceService.getHistoricProcessInstance(processInstanceId);
        BpmProcessInstanceExtDO instanceExtDO =
                bpmProcessInstanceExtMapper.selectByProcessInstanceId(processInstanceId);

        AtomicBoolean finished = new AtomicBoolean(false);
        vo.setCanApprove(false);
        vo.setCanReject(false);
        vo.setCanSaveForm(false);
        vo.setCanDelegate(false);

        String withdrawReason = "";
        try {
            List<BpmTaskRespVO> _tasks =
                    bpmTaskService.getTaskListByProcessInstanceId(processInstanceId);
            // 拒绝或撤回工单 添加原因
            if (Objects.equals(vo.getResult(),BpmProcessInstanceResultEnum.REJECT.getResult())
                    || Objects.equals(vo.getResult(),BpmProcessInstanceResultEnum.CANCEL.getResult())){
                if (CollUtil.isNotEmpty(_tasks)){
                    withdrawReason = _tasks.get(0).getReason();
                }
            }
            // 过滤出处理中的跟委派的  两种类型不会同时出现 (获取到的为当前节点对应负责的人)
            List<BpmTaskRespVO> tasks = _tasks.stream().filter(v ->
                            BpmProcessInstanceResultEnum.PROCESS.getResult().equals(v.getResult()) ||
                                    BpmProcessInstanceResultEnum.DELEGATE.getResult().equals(v.getResult()))
                    .collect(Collectors.toList());

            AtomicReference<Boolean> canApprove = new AtomicReference<>(false);
            // 过滤重复任务数据（处理中的任务，例如接单，有多人的情况 一人转给另一人 另一个会重复 列表当前审批任务会展示两个接单）
            HashMap<String, BpmTaskRespVO> taskName_o = new HashMap<>();
            for (BpmTaskRespVO task : tasks) {
                // 如果任务名不存在 放进去
                if (!taskName_o.containsKey(task.getName())) {
                    taskName_o.put(task.getName(), task);
                } else {// 如果存在重复任务
                    // 如果当前任务是属于自己的任务 替换
                    if (userId.equals(task.getAssigneeUser().getId())) {
                        taskName_o.put(task.getName(), task);
                    }
                }
            }
            // 到此处正常情况下集合就一个
            tasks = new ArrayList<>(taskName_o.values());
            tasks.forEach(task -> {
                if (Objects.equals(userId, task.getAssigneeUser().getId())) {
                    canApprove.set(true);
                }
            });

            if (tasks.isEmpty()) {
                finished.set(true);
            }
            // 点检保养责任人为接单人  维修责任人为接单人和他的班长  去重
            if (已接单.getId().equals(vo.getWrapResult()) || 已完成.getId().equals(vo.getWrapResult())) {
                try {
                    Long acceptUserId = null;
                    for (BpmTaskRespVO task : _tasks) {
                        // 多个接单人 只有一个接单人reason isNotTaskDoUser方法返回值为false
                        if (jiedanKeys.contains(task.getName()) && BpmProcessInstanceDeleteReasonEnum.isTaskDoneUser(task.getReason())) {
                            acceptUserId = task.getAssigneeUser().getId();
                        }
                        // 责任人来源节点
                        if (directorsKeys.contains(task.getName()) && BpmProcessInstanceDeleteReasonEnum.isTaskDoneUser(task.getReason())) {
                            Long id = task.getAssigneeUser().getId();
                            if (Objects.nonNull(id)) {
                                // 添加责任人
                                directorsKeysMap.get(task.getName()).add(id);
                            }
                        }
                    }
                    if (acceptUserId != null) {
                        AdminUserDO user = adminUserMapper.simpleSelect(acceptUserId);
                        if (user != null) {
                            vo.setAcceptUser(UserConvert.INSTANCE.convert04(user));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            // 默认值
            vo.setDirectors("暂无");
            for (Map.Entry<String, Set<Long>> stringListEntry : directorsKeysMap.entrySet()) {
                if (!stringListEntry.getValue().isEmpty()) {
                    directorIds = stringListEntry.getValue();
                }
            }
            if (!directorIds.isEmpty()) {
                //获取用户名数组
                List<String> usernames = adminUserMapper.selectBatchIds(directorIds).stream().map(AdminUserDO::getNickname).collect(Collectors.toList());
                String join = StrUtil.join("/", usernames);
                vo.setDirectors(StrUtil.isNotBlank(join) ? join : "暂无");
            }
            vo.setCanApprove(canApprove.get());
            vo.setCanReject(canApprove.get());
            vo.setCanSaveForm(canApprove.get());
            vo.setTasks(tasks);
            vo.setWithdrawReason(withdrawReason);
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (finished.get()) {
            vo.setCanDelegate(false);
            vo.setAlterUsers(new ArrayList<>());
            return;
        }

        try {
            Set<Long> userIds = new HashSet<>();

            List<TaskUserDto> taskUserDtos =
                    bpmTaskAssignRuleService.getUserIds(instanceExtDO.getTreeNodeBindId(), definition.getProcessDefinitionId(),instanceExtDO.getProcessInstanceId());

            taskUserDtos.forEach(task -> {
                if (jiedanKeys.contains(task.getRule().getTaskDefinitionName())) {
                    userIds.addAll(task.getUserIds());
                }
            });

            if (!userIds.isEmpty() && 未接单.getId().equals(vo.getWrapResult())) {
                vo.setCanDelegate(true);
                List<UserSimpleRespVO> userSimpleRespVOList = userIds.stream().map(allocUserId -> UserConvert.INSTANCE.convert04(adminUserMapper.simpleSelect(allocUserId))).filter(Objects::nonNull).collect(Collectors.toList());
                vo.setAlterUsers(userSimpleRespVOList);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    @DataPermission(enable = false)
    public void fillDefinitionId(BpmDeviceUtilBaseRespVo vo) {
        try {
            vo.setProcessDefinitionId(vo.getProcessDefinitionId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    @DataPermission(enable = false)
    public Set<String> getJiedanKeys() {
        List<DictDataDO> dictDataDOS =
                dictDataService.getEnabledDictDataListByType(
                        "bpm_jiedan_keys");
        Set<String> jiedanKeys = new HashSet<>();
        if (dictDataDOS != null) {
            jiedanKeys =
                    dictDataDOS.stream().map(DictDataDO::getValue).collect(Collectors.toSet());
        }
        return jiedanKeys;
    }

    public static LocalDateTime getMonth(LocalDateTime localDateTime) {
        return LocalDateTime.of(localDateTime.getYear(),
                localDateTime.getMonth(), 1, 0, 0);
    }

    public static LocalDateTime getDay(LocalDateTime localDateTime) {
        return LocalDateTime.of(localDateTime.getYear(),
                localDateTime.getMonth(), localDateTime.getDayOfMonth(), 0, 0);
    }

    @Override
    public Map<String, String> getRepairTableKey() {
        List<DictDataDO> dictDataDOS =
                dictDataService.getEnabledDictDataListByType(
                        "repair_form_column_config");
        Map<String, String> collect = new HashMap<>();
        if (dictDataDOS != null) {
            collect = dictDataDOS.stream().collect(Collectors.toMap(DictDataDO::getLabel, DictDataDO::getLabel, (o1, o2) -> o1));
        }
        return collect;
    }

    @Override
    @DataPermission(enable = false)
    public Map<String, Set<Long>> getDirectorsKeys() {
        List<DictDataDO> dictDataDOS =
                dictDataService.getEnabledDictDataListByType(
                        "bpm_director_keys");
        Map<String, Set<Long>> jiedanKeys = new LinkedHashMap<>();
        if (dictDataDOS != null) {
            dictDataDOS.sort(Comparator.comparingLong(DictDataDO::getSort));
            for (DictDataDO dictDataDO : dictDataDOS) {
                jiedanKeys.put(dictDataDO.getValue(), new HashSet<>());
            }
        }
        return jiedanKeys;
    }

    /**
     * 获取维修表单清洗数据
     *
     * @param repairDOId
     * @return
     */
    @Override
    public void setRepairTableData(BpmDeviceUtilBaseRespVo vo, Long repairDOId, Map<String, String> column_mapKeyValJson) {
        Map<String, Object> result = getTableData(repairDOId, column_mapKeyValJson);
        vo.setTableData(result);
    }


    public Map<String, Object> getTableData(Long repairDOId, Map<String, String> column_mapKeyValJson){
        // 清洗数据字段
        Set<String> columnList = column_mapKeyValJson.keySet();
        // 查维修单的清洗数据
        List<DeviceRepairFormExtraDO> dataList = deviceRepairFormExtraMapper
                .selectDataByRepairDOIdAndColumnList(repairDOId);
        Map<String, Object> result = new HashMap<>();
        for (DeviceRepairFormExtraDO data : dataList) {
            Object o = deviceRepairFormExtraService.toValue(data);
            // 清洗数据中是在字典中配置的 添加
            if (columnList.contains(data.getMappedKeyVal())) {
                result.put(data.getMappedKeyVal(), o);
            }
        }
        for (String column : columnList) {
            // 如果查到的数据缺少该字段 填充null
            if (!result.containsKey(column)) {
                result.put(column, null);
            }
        }
        return result;
    }

    @Override
    public void updateFormExt(String instanceId) {
        RLock lock = redissonClient.getLock("FORM_EXT_LOCK:" + instanceId);
        // 尝试加锁
        if (lock.tryLock()) {
            try {
                List<DeviceRepairFormExtraDO> repairList = new ArrayList<>();
                List<DeviceCheckFormExtraDO> checkList = new ArrayList<>();
                List<DeviceMaintanenceFormExtraDO> maintanenceList = new ArrayList<>();
                List<OtherProcessFormExtraDO> otherList = new ArrayList<>();
                try {
                    repairList = formatDataRepair(instanceId);
                    checkList = formatDataCheck(instanceId);
                    maintanenceList = formatDataMaintanence(instanceId);
                    otherList = formatDataOther(instanceId);
                    log.info("repairList size:{},checkList size：{},maintanenceList size:{}",
                            repairList.size(), checkList.size(), maintanenceList.size());
                } catch (Exception e) {
                    log.error("流程：{}数据清洗失败", instanceId, e);
                }
                try {
                    if (CollUtil.isNotEmpty(checkList)) {
                        List<Long> ids = checkList.stream().map(DeviceCheckFormExtraDO::getId).collect(Collectors.toList());
                        mqSecondProcess(ids, MqTypeEnum.CHECK.getType());
                    } else if (CollUtil.isNotEmpty(repairList)) {
                        List<Long> ids = repairList.stream().map(DeviceRepairFormExtraDO::getId).collect(Collectors.toList());
                        mqSecondProcess(ids, MqTypeEnum.REPAIR.getType());
                    } else if (CollUtil.isNotEmpty(maintanenceList)) {
                        List<Long> ids = maintanenceList.stream().map(DeviceMaintanenceFormExtraDO::getId).collect(Collectors.toList());
                        mqSecondProcess(ids, MqTypeEnum.REPAIR.getType());
                    }
                } catch (Exception e) {
                    log.error("mq二次清洗发送失败", e);
                }
            } catch (Exception ex) {
                log.error("流程：{}数据清洗失败", instanceId, ex);
            } finally {
                lock.unlock();
            }
        }
    }

    public void mqSecondProcess(List<Long> ids, String type) {
        try {
            if (!secondProcess){
                return;
            }
            HashMap<String, Object> param = new HashMap<>();
            param.put("type", type);
            param.put("ids", ids);
            rabbitTemplate.convertAndSend(MQ_QUEUE, param);
        } catch (Exception e) {
            log.error("mq消息发送失败", e);
        }
    }

    public void mqSecondProcess(String processInstanceId, String type) {
        try {
            if (!secondProcess){
                return;
            }
            Map<String, Object> param = new HashMap<>();
            param.put("type", type);
            param.put("processInstanceId", processInstanceId);
            rabbitTemplate.convertAndSend(MQ_QUEUE, param);
        } catch (Exception e) {
            log.error("mq消息发送失败", e);
        }
    }

    public void mqSecondProcess(String processInstanceId, String type,Map<String,Object> params) {
        try {
            if (!secondProcess){
                return;
            }
            if (CollUtil.isEmpty(params)){
                params = new HashMap<>();
            }
            params.put("type", type);
            params.put("processInstanceId", processInstanceId);
            rabbitTemplate.convertAndSend(MQ_QUEUE, params);
        } catch (Exception e) {
            log.error("mq消息发送失败", e);
        }
    }

    public List<DeviceRepairFormExtraDO> formatDataRepair(String instanceId) {
        List<BpmDeviceRepairDO> repairDOs =
                deviceRepairMapper.selectByInstance(instanceId);
        if (CollUtil.isNotEmpty(repairDOs)) {
            BpmProcessInstanceExtDO instanceExtDO =
                    bpmProcessInstanceExtMapper.selectByProcessInstanceId(instanceId);
            BpmProcessDefinitionExtDO extDO =
                    bpmProcessDefinitionService.getProcessDefinitionExt(instanceExtDO.getProcessDefinitionId());


            Map<String, String> columnTypes = new HashMap<>();
            Map<String, ExportFormWidget> columnWidget = new HashMap<>();
            parseFormData(
                    extDO.getFormConf(), columnTypes, columnWidget);

            String processKey = BpmDeviceRepairServiceImpl.PROCESS_KEY;
            List<FormColumnConfig> allConfig = getAllAlias(processKey);
            // 过滤掉不是当前表的字段配置
            allConfig.removeIf(o -> Objects.isNull(o.getFormIds()) || !o.getFormIds().contains(extDO.getFormId()));
            Map<String, List<DataRes>> datas = Parse.parseExport(allConfig,
                    instanceExtDO.getFormVariables(), columnWidget);

            List<DeviceRepairFormExtraDO> rs = new ArrayList<>();
            repairDOs.forEach(repairDO -> {
                datas.forEach((data, listRes) -> {
                    for (DataRes res : listRes) {
                        DeviceRepairFormExtraDO r = new DeviceRepairFormExtraDO();
                        r.setRelationId(repairDO.getId());
                        r.setDisplayName(res.getColumnConfig().getNewName());
                        r.setDisplayValue(String.valueOf(res.getData()));
                        r.setKeyVal(res.getColumnConfig().getUniqueName());
                        r.setMappedKeyVal(res.getColumnConfig().getNewName());
                        r.setValType(res.getType().getType());
                        r.setCreateTime(repairDO.getCreateTime());
                        switch (res.getType()) {
                            case Date:
                                r.setDateVal((LocalDateTime) res.getData());
                                break;
                            case Json:
                                r.setJsonVal(JSONUtil.toJsonStr(res.getData()));
                                break;
                            case Long:
                                r.setIntVal(Long.parseLong(String.valueOf(res.getData())));
                                break;
                            case Double:
                                r.setFloatVal(Double.parseDouble(String.valueOf(res.getData())));
                                break;
                            case String:
                                r.setCharVal(String.valueOf(res.getData()));
                                break;
                            default:
                                r.setCharVal(String.valueOf(res.getData()));
                                break;
                        }
                        rs.add(r);
                        try {
                            // 存储备件记录
                            saveRepairLife(r, repairDO);
                        } catch (Exception e) {
                            log.error("维修：{}存储备件清单数据失败", instanceId);
                        }
                    }
                });
            });
            // 代理调用  否则注解不生效
            selfProxy.retryDeleteByRepairDOId(repairDOs.get(0).getId());
            selfProxy.retryRepairInsertBatch(rs);
            return rs;
        }
        return Collections.emptyList();
    }


    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void retryDeleteByRepairDOId(Long relationId){
        // 删除该条维修记录的清洗数据
        deviceRepairFormExtraMapper.deleteByRepairDOId(relationId);
    }

    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void retryRepairInsertBatch(List<DeviceRepairFormExtraDO> rs){
        deviceRepairFormExtraMapper.insertBatch(rs);
    }

    public void saveRepairLife(DeviceRepairFormExtraDO r, BpmDeviceRepairDO repairDO) {
        // 维修工单完成通过时，存储备件信息
        if (Objects.equals(r.getDisplayName(), out_repair_key)
                && Objects.equals(已完成.getId(), repairDO.getWrapResult())
                && Objects.equals(BpmProcessInstanceResultEnum.APPROVE.getResult(), repairDO.getResult())) {
            String json = r.getJsonVal();
            List<RepairVO.Item> repairs = JSONUtil.toList(json, RepairVO.Item.class);
            if (CollUtil.isNotEmpty(repairs)) {
                for (RepairVO.Item item : repairs) {
                    // 创建备件寿命信息
                    createRepairLifeDO(item, r.getRelationId());
                }
            }
        }
    }


    private void createRepairLifeDO(RepairVO.Item item, Long relationId) {
        // 存在实际出库 && 出库数量>0
        if (Objects.nonNull(item) && Objects.nonNull(item.getActualCnt()) && item.getActualCnt() > 0) {
            // repair层级 内容为倒数第一为物料编码  倒数第二为物料所在仓库id
            List<Object> repair = item.getRepair();
            if (Objects.nonNull(repair) && repair.size() >= 2) {
                String repairNumber = Convert.toStr(repair.get(repair.size() - 1));
                // 备件编码获取信息
                List<RepairDO> repairDOS = repairMapper.selectByRepairNumber(repairNumber);
                if (CollUtil.isEmpty(repairDOS)) {
                    return;
                }
                RepairDO repairInfo = repairDOS.get(0);
                // 设备信息
                BpmDeviceRepairModuleRelationDO relation = repairModuleRelationMapper.selectByRelationId(relationId);
                List<EqpModuleRepairSimpleVO> components = new ArrayList<>();
                if (CollUtil.isNotEmpty(item.getComponents())) {
                    for (String componentJson : item.getComponents()) {
                        JSON parse = JSONUtil.parse(componentJson);
                        EqpModuleRepairSimpleVO component = parse.toBean(new cn.hutool.core.lang.TypeReference<EqpModuleRepairSimpleVO>() {
                        });
                        if (Objects.nonNull(component)) {
                            components.add(component);
                        }
                    }
                }
                // 有组件信息 新增或更新
                if (CollUtil.isNotEmpty(components)) {
                    for (EqpModuleRepairSimpleVO component : components) {
                        RepairLifeDO repairLifeDO = new RepairLifeDO();
                        repairLifeDO.setManualFlag(false);
                        repairLifeDO.setComponent(component.getModuleName());
                        repairLifeDO.setKeyRepair(component.getKeyRepair());
                        repairLifeDO.setEqpName(relation.getEqpName());
                        repairLifeDO.setEqpId(relation.getEqpId());
                        repairLifeDO.setRepairNumber(repairNumber);
                        repairLifeDO.setRepairId(repairInfo.getId());
                        repairLifeDO.setRepairName(repairInfo.getRepairName());
                        LocalDateTime overTime = LocalDateTime.now();
                        if (Objects.nonNull(repairInfo.getLifeMonitor()) && Objects.nonNull(repairInfo.getLifeMonitorUnit())) {
                            LocalDateTime now = LocalDateTime.now();
                            switch (repairInfo.getLifeMonitorUnit()) {
                                case "天":
                                    overTime = now.plusDays(Convert.toLong(repairInfo.getLifeMonitor()));
                                    break;
                                case "月":
                                    overTime = now.plusMonths(Convert.toLong(repairInfo.getLifeMonitor()));
                                    break;
                                case "年":
                                    overTime = now.plusYears(Convert.toLong(repairInfo.getLifeMonitor()));
                                    break;
                            }
                            // 当前时间跟过期时间间隔时长
                            Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), overTime);
                            // 剩余天数
                            int days = (int) between.toDays();
                            repairLifeDO.setLife(days);
                        }
                        RepairLifeDO find = repairLifeMapper.selectOneByModuleAndKeyRepair(repairLifeDO.getEqpId(),
                                repairLifeDO.getComponent(), repairLifeDO.getKeyRepair(), null);
                        if (Objects.nonNull(find)) {
                            repairLifeDO.setId(find.getId());
                        }
                        repairLifeMapper.saveOrUpdateBatch(Collections.singletonList(repairLifeDO));
                    }
                } else {
                    RepairLifeDO repairLifeDO = new RepairLifeDO();
                    repairLifeDO.setManualFlag(false);
                    repairLifeDO.setEqpName(relation.getEqpName());
                    repairLifeDO.setEqpId(relation.getEqpId());
                    repairLifeDO.setRepairNumber(repairNumber);
                    repairLifeDO.setRepairId(repairInfo.getId());
                    repairLifeDO.setRepairName(repairInfo.getRepairName());
                    LocalDateTime overTime = LocalDateTime.now();
                    if (Objects.nonNull(repairInfo.getLifeMonitor()) && Objects.nonNull(repairInfo.getLifeMonitorUnit())) {
                        LocalDateTime now = LocalDateTime.now();
                        switch (repairInfo.getLifeMonitorUnit()) {
                            case "天":
                                overTime = now.plusDays(Convert.toLong(repairInfo.getLifeMonitor()));
                                break;
                            case "月":
                                overTime = now.plusMonths(Convert.toLong(repairInfo.getLifeMonitor()));
                                break;
                            case "年":
                                overTime = now.plusYears(Convert.toLong(repairInfo.getLifeMonitor()));
                                break;
                        }
                        // 当前时间跟过期时间间隔时长
                        Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), overTime);
                        // 剩余天数
                        int days = (int) between.toDays();
                        repairLifeDO.setLife(days);
                    }
                    repairLifeMapper.insert(repairLifeDO);
                }
            }
        }
    }

    public List<DeviceCheckFormExtraDO> formatDataCheck(String instanceId) {
        List<BpmDeviceCheckDO> checkDOs =
                deviceCheckMapper.selectByInstance(instanceId);
        List<DeviceCheckFormExtraDO> checkRs = new ArrayList<>();
        if (CollUtil.isNotEmpty(checkDOs)) {
            for (BpmDeviceCheckDO checkDO : checkDOs) {
                // 已完成的 && 通过的
                if (Objects.equals(已完成.getId(), checkDO.getWrapResult())
                        && Objects.equals(BpmProcessInstanceResultEnum.APPROVE.getResult(), checkDO.getResult())) {
                    BpmProcessInstanceExtDO instanceExtDO =
                            bpmProcessInstanceExtMapper.selectByProcessInstanceId(instanceId);
                    BpmProcessDefinitionExtDO extDO =
                            bpmProcessDefinitionService.getProcessDefinitionExt(instanceExtDO.getProcessDefinitionId());

                    Map<String, String> columnTypes = new HashMap<>();
                    Map<String, ExportFormWidget> columnWidget = new HashMap<>();
                    parseFormData(
                            extDO.getFormConf(), columnTypes, columnWidget);

                    String processKey = BpmDeviceCheckServiceImpl.PROCESS_KEY;
                    List<FormColumnConfig> allConfig = getAllAlias(processKey);
                    // 过滤掉不是当前表的字段配置
                    allConfig.removeIf(o -> Objects.isNull(o.getFormIds()) || !o.getFormIds().contains(extDO.getFormId()));
                    Map<String, List<DataRes>> datas = Parse.parseExport(allConfig,
                            instanceExtDO.getFormVariables(), columnWidget);
                    BpmDeviceCheckModuleRelationDO checkRelationDO = bpmDeviceCheckModuleRelationMapper
                            .selectByRelationId(checkDO.getId());
                    datas.forEach((data, listRes) -> {
                        for (DataRes res : listRes) {
                            DeviceCheckFormExtraDO r = new DeviceCheckFormExtraDO();
                            r.setEqpId(checkRelationDO.getEqpId());
                            r.setRelationId(checkDO.getId());
                            r.setDisplayName(res.getColumnConfig().getNewName());
                            r.setDisplayValue(String.valueOf(res.getData()));
                            r.setKeyVal(res.getColumnConfig().getUniqueName());
                            r.setMappedKeyVal(res.getColumnConfig().getNewName());
                            r.setValType(res.getType().getType());
                            r.setCreateTime(checkDO.getCreateTime());
                            r.setCheckType(checkRelationDO.getCheckType());
                            Integer rowNum = NumberUtil.isNumber(res.getColumnConfig().getRowNum()) ?
                                    Convert.toInt(res.getColumnConfig().getRowNum()) : null;
                            r.setRowNum(rowNum);
                            switch (res.getType()) {
                                case Date:
                                    r.setDateVal((LocalDateTime) res.getData());
                                    break;
                                case Json:
                                    r.setJsonVal(JSONUtil.toJsonStr(res.getData()));
                                    break;
                                case Long:
                                    r.setIntVal(Long.parseLong(String.valueOf(res.getData())));
                                    break;
                                case Double:
                                    r.setFloatVal(Double.parseDouble(String.valueOf(res.getData())));
                                    break;
                                case String:
                                    r.setCharVal(String.valueOf(res.getData()));
                                    break;
                                default:
                                    r.setCharVal(String.valueOf(res.getData()));
                                    break;
                            }
                            checkRs.add(r);
                        }
                    });
                }
            }
            // 删除该条维修记录的清洗数据
            // 代理调用  否则注解不生效
            selfProxy.retryDeleteByCheckDOId(checkDOs.get(0).getId());
            selfProxy.retryCheckInsertBatch(checkRs);
            return checkRs;
        }
        return Collections.emptyList();
    }


    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void retryDeleteByCheckDOId(Long relationId){
        // 删除该条维修记录的清洗数据
        deviceCheckFormExtraMapper.deleteByCheckDOId(relationId);
    }


    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void retryCheckInsertBatch(List<DeviceCheckFormExtraDO> checkRs){
        deviceCheckFormExtraMapper.insertBatch(checkRs);
    }

    public List<DeviceMaintanenceFormExtraDO> formatDataMaintanence(String instanceId) {
        List<BpmDeviceMaintanenceDO> maintanenceDOS =
                deviceMaintanenceMapper.selectByInstance(instanceId);
        List<DeviceMaintanenceFormExtraDO> maintanenceRs = new ArrayList<>();
        if (CollUtil.isNotEmpty(maintanenceDOS)) {
            for (BpmDeviceMaintanenceDO maintanenceDO : maintanenceDOS) {
                // 已完成的 && 通过的
                if (Objects.equals(已完成.getId(), maintanenceDO.getWrapResult())
                        && Objects.equals(BpmProcessInstanceResultEnum.APPROVE.getResult(), maintanenceDO.getResult())) {
                    BpmProcessInstanceExtDO instanceExtDO =
                            bpmProcessInstanceExtMapper.selectByProcessInstanceId(instanceId);
                    BpmProcessDefinitionExtDO extDO =
                            bpmProcessDefinitionService.getProcessDefinitionExt(instanceExtDO.getProcessDefinitionId());

                    Map<String, String> columnTypes = new HashMap<>();
                    Map<String, ExportFormWidget> columnWidget = new HashMap<>();
                    parseFormData(
                            extDO.getFormConf(), columnTypes, columnWidget);

                    String processKey = BpmDeviceMaintanenceServiceImpl.PROCESS_KEY;
                    List<FormColumnConfig> allConfig = getAllAlias(processKey);
                    // 过滤掉不是当前表的字段配置
                    allConfig.removeIf(o -> Objects.isNull(o.getFormIds()) || !o.getFormIds().contains(extDO.getFormId()));
                    Map<String, List<DataRes>> datas = Parse.parseExport(allConfig,
                            instanceExtDO.getFormVariables(), columnWidget);
                    BpmDeviceMaintanenceModuleRelationDO maintanenceRelationDO = bpmDeviceMaintanenceModuleRelationMapper
                            .selectByRelationId(maintanenceDO.getId());

                    datas.forEach((data, listRes) -> {
                        for (DataRes res : listRes) {
                            DeviceMaintanenceFormExtraDO r = new DeviceMaintanenceFormExtraDO();
                            r.setEqpId(maintanenceRelationDO.getEqpId());
                            r.setRelationId(maintanenceDO.getId());
                            r.setDisplayName(res.getColumnConfig().getNewName());
                            r.setDisplayValue(String.valueOf(res.getData()));
                            r.setKeyVal(res.getColumnConfig().getUniqueName());
                            r.setMappedKeyVal(res.getColumnConfig().getNewName());
                            r.setValType(res.getType().getType());
                            r.setCreateTime(maintanenceDO.getCreateTime());
                            Integer rowNum = NumberUtil.isNumber(res.getColumnConfig().getRowNum()) ?
                                    Convert.toInt(res.getColumnConfig().getRowNum()) : null;
                            r.setRowNum(rowNum);
                            switch (res.getType()) {
                                case Date:
                                    r.setDateVal((LocalDateTime) res.getData());
                                    break;
                                case Json:
                                    r.setJsonVal(JSONUtil.toJsonStr(res.getData()));
                                    break;
                                case Long:
                                    r.setIntVal(Long.parseLong(String.valueOf(res.getData())));
                                    break;
                                case Double:
                                    r.setFloatVal(Double.parseDouble(String.valueOf(res.getData())));
                                    break;
                                case String:
                                    r.setCharVal(String.valueOf(res.getData()));
                                    break;
                                default:
                                    r.setCharVal(String.valueOf(res.getData()));
                                    break;
                            }
                            maintanenceRs.add(r);
                        }
                    });
                }
            }
            // 删除该条保养记录的清洗数据
            // 代理调用  否则注解不生效
            selfProxy.retryDeleteByMaintanenceDOId(maintanenceDOS.get(0).getId());
            selfProxy.retryMaintanenceInsertBatch(maintanenceRs);
            return maintanenceRs;
        }
        return Collections.emptyList();
    }

    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void retryDeleteByMaintanenceDOId(Long relationId){
        // 删除该条维修记录的清洗数据
        deviceMaintanenceFormExtraMapper.deleteByMaintanenceDOId(relationId);
    }


    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void retryMaintanenceInsertBatch(List<DeviceMaintanenceFormExtraDO> maintanenceRs){
        deviceMaintanenceFormExtraMapper.insertBatch(maintanenceRs);
    }

    /**
     * 获取工作时长
     * @param processInstanceId
     * @return
     */
    public String getWorkPeriod(String processInstanceId){
        // 获取维修节点
        List<BpmTaskExtDO> taskList = bpmTaskExtMapper.selectByProcessInstanceId(processInstanceId);
        // 接单key
        Set<String> jiedanKeys = getJiedanKeys();
        BpmTaskExtDO find = null;
        for (BpmTaskExtDO bpmTaskExtDO : taskList) {
            // 跳过接单节点 获取节点节点后的第一个节点
            if (jiedanKeys.contains(bpmTaskExtDO.getName())){
                continue;
            }
            find = bpmTaskExtDO;
            break;
        }
        if (Objects.nonNull(find) && Objects.nonNull(find.getCreateTime()) && Objects.nonNull(find.getEndTime())){
            long hours = ChronoUnit.HOURS.between(find.getCreateTime(), find.getEndTime());
            long minutesOfHour = ChronoUnit.MINUTES.between(find.getCreateTime(), find.getEndTime()) % 60;
            long secondsOfMinute = ChronoUnit.SECONDS.between(find.getCreateTime(), find.getEndTime()) % 60;
            // 转换为字符串
            return String.format("%02d:%02d:%02d", hours, minutesOfHour, secondsOfMinute);
        }
        return null;
    }

    public List<OtherProcessFormExtraDO> formatDataOther(String instanceId) {
        List<OtherProcessDO> otherDOs =
                otherProcessMapper.selectByInstance(instanceId);
        if (CollUtil.isNotEmpty(otherDOs)) {
            BpmProcessInstanceExtDO instanceExtDO =
                    bpmProcessInstanceExtMapper.selectByProcessInstanceId(instanceId);
            BpmProcessDefinitionExtDO extDO =
                    bpmProcessDefinitionService.getProcessDefinitionExt(instanceExtDO.getProcessDefinitionId());


            Map<String, String> columnTypes = new HashMap<>();
            Map<String, ExportFormWidget> columnWidget = new HashMap<>();
            parseFormData(
                    extDO.getFormConf(), columnTypes, columnWidget);

            String processKey = OtherProcessServiceImpl.PROCESS_KEY;
            List<FormColumnConfig> allConfig = getAllAlias(processKey);
            // 过滤掉不是当前表的字段配置
            allConfig.removeIf(o -> Objects.isNull(o.getFormIds()) || !o.getFormIds().contains(extDO.getFormId()));
            Map<String, List<DataRes>> datas = Parse.parseExport(allConfig,
                    instanceExtDO.getFormVariables(), columnWidget);

            List<OtherProcessFormExtraDO> rs = new ArrayList<>();
            otherDOs.forEach(otherDO -> {
                datas.forEach((data, listRes) -> {
                    for (DataRes res : listRes) {
                        OtherProcessFormExtraDO r = new OtherProcessFormExtraDO();
                        r.setRelationId(otherDO.getId());
                        r.setDisplayName(res.getColumnConfig().getNewName());
                        r.setDisplayValue(String.valueOf(res.getData()));
                        r.setKeyVal(res.getColumnConfig().getUniqueName());
                        r.setMappedKeyVal(res.getColumnConfig().getNewName());
                        r.setValType(res.getType().getType());
                        r.setCreateTime(otherDO.getCreateTime());
                        switch (res.getType()) {
                            case Date:
                                r.setDateVal((LocalDateTime) res.getData());
                                break;
                            case Json:
                                r.setJsonVal(JSONUtil.toJsonStr(res.getData()));
                                break;
                            case Long:
                                r.setIntVal(Long.parseLong(String.valueOf(res.getData())));
                                break;
                            case Double:
                                r.setFloatVal(Double.parseDouble(String.valueOf(res.getData())));
                                break;
                            case String:
                                r.setCharVal(String.valueOf(res.getData()));
                                break;
                            default:
                                r.setCharVal(String.valueOf(res.getData()));
                                break;
                        }
                        rs.add(r);
                    }
                });
            });
            // 删除该条记录的清洗数据
            // 代理调用  否则注解不生效
            selfProxy.retryDeleteByOtherDOId(otherDOs.get(0).getId());
            selfProxy.retryOtherInsertBatch(rs);
            return rs;
        }
        return Collections.emptyList();
    }


    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void retryDeleteByOtherDOId(Long relationId){
        // 删除该条维修记录的清洗数据
        otherProcessFormExtraMapper.deleteByOtherDOId(relationId);
    }


    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void retryOtherInsertBatch(List<OtherProcessFormExtraDO> rs){
        otherProcessFormExtraMapper.insertBatch(rs);
    }
}
