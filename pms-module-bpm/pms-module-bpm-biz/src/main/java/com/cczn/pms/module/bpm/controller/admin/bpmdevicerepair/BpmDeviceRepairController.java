package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.bpm.api.formdata.FormColumnConfig;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.UpdateDisplayVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.*;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceIdReqVo;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRejectReqVO;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.convert.bpmdevicerepair.BpmDeviceRepairConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmFormDO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence.BpmDeviceMaintanenceMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.cczn.pms.module.bpm.dal.mysql.definition.BpmFormMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum;
import com.cczn.pms.module.bpm.enums.definition.MqTypeEnum;
import com.cczn.pms.module.bpm.job.RepairNoticeUpperJob;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.bpm.service.task.BpmTaskService;
import com.cczn.pms.module.system.dal.dataobject.dict.DictDataDO;
import com.cczn.pms.module.system.dal.mysql.dict.DictDataMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.cczn.pms.module.system.enums.GlobalConstants.MQ_QUEUE;
import static com.datical.liquibase.ext.command.init.InitProjectCommandStep$FileTypeEnum.json;

@Tag(name = "管理后台 - BPM 机器维修工作流")
@RestController
@RequestMapping("/bpm/device-repair")
@Validated
public class BpmDeviceRepairController {

    @Resource
    private BpmDeviceRepairService deviceRepairService;

    @Resource
    private BpmDeviceCheckMapper bpmDeviceCheckMapper;

    @Resource
    private BpmDeviceMaintanenceMapper bpmDeviceMaintanenceMapper;

    @PostMapping("/create")
    @Operation(summary = "客户端 创建BPM 机器维修工作流")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:create')")
    public CommonResult<Long> createDeviceRepair(@Valid @RequestBody BpmDeviceRepairCreateReqVO createReqVO) {
        return success(deviceRepairService.createDeviceRepair(getLoginUserId(), createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新BPM 机器维修工作流")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:update')")
    public CommonResult<Boolean> updateDeviceRepair(@Valid @RequestBody BpmDeviceRepairUpdateReqVO updateReqVO) {
        deviceRepairService.updateDeviceRepair(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除BPM 机器维修工作流")
    @Parameter(
            name = "id",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:delete')")
    public CommonResult<Boolean> deleteDeviceRepair(@Valid @RequestBody BpmDeviceRepairBatchDeleteVO vo) {
        for (Long id : vo.getIdList()) {
            deviceRepairService.deleteDeviceRepair(id,vo.getBatchFlag());
        }
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得BPM 机器维修工作流")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<BpmDeviceRepairRespVO> getDeviceRepair(@RequestParam("id") Long id) {
        BpmDeviceRepairDO deviceRepair = deviceRepairService.getDeviceRepair(id);
        return success(BpmDeviceRepairConvert.INSTANCE.convert(deviceRepair));
    }


    @GetMapping("/list")
    @Operation(summary = "获得BPM 机器维修工作流列表")
    @Parameter(
            name = "ids",
            description = "编号列表",
            required = true,
            example = "1024,2048"
    )
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<BpmDeviceRepairRespVO>> getDeviceRepairList(@RequestParam("ids") Collection<Long> ids) {
        List<BpmDeviceRepairDO> list = deviceRepairService.getDeviceRepairList(ids);
        return success(BpmDeviceRepairConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得BPM 机器维修工作流分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceRepairRespVO>> getDeviceRepairPage(@Valid BpmDeviceRepairPageReqVO pageVO) {
        PageResult<BpmDeviceRepairRespVO> pageResult = deviceRepairService.getDeviceRepairPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/ledger-page")
    @Operation(summary = "获得BPM 机器维修台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceRepairRespVO>> getDeviceRepairLedgerPage(@Valid BpmDeviceRepairPageReqVO pageVO) {
        PageResult<BpmDeviceRepairRespVO> pageResult =
                deviceRepairService.getDeviceRepairLedgerPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/ledger-page-new")
    @Operation(summary = "获得BPM 机器维修台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<BpmDeviceRepairTableRespVO> getDeviceRepairLedgerPageNew(@Valid BpmDeviceRepairPageReqVO pageVO) {
        BpmDeviceRepairTableRespVO pageResult =
                deviceRepairService.getDeviceRepairLedgerPageNew(pageVO);
        return success(pageResult);
    }
    @GetMapping("/app-my-page")
    @Operation(summary = "获得BPM 机器维修台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceRepairRespVO>> getAppDeviceRepairMyPage(@Valid BpmDeviceRepairPageReqVO pageVO) {
        PageResult<BpmDeviceRepairRespVO> pageResult =
                deviceRepairService.getAppDeviceRepairMyPage(getLoginUserId(), pageVO);
        deviceRepairService.fillRepairUser(pageResult.getList());
        return success(pageResult);
    }


    @GetMapping("/app-my-count")
    @Operation(summary = "获得BPM 机器维修台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<BpmDeviceRepairCountVO>> getAppDeviceRepairMyCount(@Valid BpmDeviceIdReqVo pageVO) {
        List<BpmDeviceRepairCountVO> countResult =
                deviceRepairService.getAppDeviceRepairMyCount(getLoginUserId(), pageVO);
        return success(countResult);
    }

    @GetMapping("/web-my-page")
    @Operation(summary = "获得BPM 机器维修台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceRepairRespVO>> getWebDeviceRepairMyPage(@Valid BpmDeviceRepairPageReqVO pageVO) {
        PageResult<BpmDeviceRepairRespVO> pageResult =
                deviceRepairService.getWebDeviceRepairMyPage(getLoginUserId(),
                        pageVO);
        return success(pageResult);
    }


    @GetMapping("/web-my-list-count")
    @Operation(summary = "获得BPM 机器维修台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<BpmDeviceRepairCountVO>> getWebDeviceRepairMyListCount(
            @Param("processTreeId") Long processTreeId,
            @RequestParam(value = "displayFlag",required = false) Boolean displayFlag) {
        List<BpmDeviceRepairCountVO> countResult =
                deviceRepairService.getWebDeviceRepairMyListCount(getLoginUserId(), processTreeId,displayFlag);
        return success(countResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出BPM 机器维修工作流 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceRepairExcel(@Valid BpmDeviceRepairExportReqVO exportReqVO,
                                        HttpServletResponse response) throws IOException {
//        List<BpmDeviceRepairDO> list = deviceRepairService.getDeviceRepairList(exportReqVO);
//        // 导出 Excel
//        List<BpmDeviceRepairExcelVO> datas = BpmDeviceRepairConvert.INSTANCE.convertList02(list);
//        ExcelUtils.write(response, "BPM 机器维修工作流.xls", "数据", BpmDeviceRepairExcelVO.class, datas);
        deviceRepairService.getDeviceRepairListExport(response,
                exportReqVO);
    }

    @GetMapping("/export-excel-ledge")
    @Operation(summary = "导出BPM 机器维修工作流 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceRepairExcelLedge(@Valid BpmDeviceRepairExportReqVO exportReqVO,
                                             HttpServletResponse response) throws IOException {
        deviceRepairService.getDeviceRepairListExport(response,
                exportReqVO);
    }

    @GetMapping("/completed-repair")
    @Operation(summary = "根据分组树查询完成的设备维修工单")
    public CommonResult<List<BpmDeviceRepairEqpIdVO>> completedRepair(@RequestParam Long treeId, @RequestParam Long eqpId) {
        return success(deviceRepairService.completedRepair(treeId, eqpId));
    }


    @Resource
    BpmDeviceRepairMapper deviceRepairMapper;

    @Resource
    @Lazy
    BpmUtilServiceImpl bpmUtilService;

    @GetMapping("/data")
    @Operation(summary = "清洗数据")
    public void cleanData() {
        List<BpmDeviceRepairDO> bpmDeviceRepairDOS = deviceRepairMapper.selectList();
        // 表单数据清洗
        for (BpmDeviceRepairDO bpmDeviceRepairDO : bpmDeviceRepairDOS) {
            bpmUtilService.updateFormExt(bpmDeviceRepairDO.getProcessInstanceId());
        }

    }
    @GetMapping("/director")
    @Operation(summary = "清洗数据")
    public void director() {
        List<BpmDeviceRepairDO> bpmDeviceRepairDOS = deviceRepairMapper.selectList().stream()
                .filter(o-> Objects.equals(BpmPmsWrapperEnum.已完成.getId(), o.getWrapResult())).collect(Collectors.toList());
        // 表单数据清洗
        for (BpmDeviceRepairDO bpmDeviceRepairDO : bpmDeviceRepairDOS) {
            deviceRepairService.updateDirectorByInstanceId(bpmDeviceRepairDO.getProcessInstanceId());
        }

    }


    @Resource
    private BpmTaskService bpmTaskService;

    @GetMapping("/endTime")
    @Operation(summary = "清洗数据")
    public void endTime() {
        List<BpmDeviceRepairDO> bpmDeviceRepairDOS = deviceRepairMapper.selectList().stream()
                .filter(o-> Objects.equals(BpmPmsWrapperEnum.已完成.getId(), o.getWrapResult())).collect(Collectors.toList());
        // 表单数据清洗
        for (BpmDeviceRepairDO bpmDeviceRepairDO : bpmDeviceRepairDOS) {
            List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(bpmDeviceRepairDO.getProcessInstanceId());
            if (CollUtil.isNotEmpty(tasks)){
                bpmDeviceRepairDO.setEndTime(tasks.get(0).getEndTime());
            }
        }
        deviceRepairMapper.updateBatch(bpmDeviceRepairDOS);
    }

    @GetMapping("/taskTime")
    @Operation(summary = "节点耗时")
    public void taskTime() {
        List<BpmDeviceRepairDO> bpmDeviceRepairDOS = deviceRepairMapper.selectList().stream()
                .filter(o-> Objects.equals(BpmPmsWrapperEnum.已完成.getId(), o.getWrapResult())).collect(Collectors.toList());
        // 表单数据清洗
        for (BpmDeviceRepairDO bpmDeviceRepairDO : bpmDeviceRepairDOS) {
            deviceRepairService.insertTaskTimeCost(bpmDeviceRepairDO.getProcessInstanceId());
        }
    }

    @GetMapping("/life")
    @Operation(summary = "备件寿命")
    public CommonResult<PageResult<RepairLifeRespVO>> repairLife(@RequestParam("eqpId") Long eqpId,
                           @RequestParam(value = "pageNo",defaultValue = "1") Integer pageNo,
                           @RequestParam(value = "pageSize",defaultValue = "10") Integer pageSize) {

        PageResult<RepairLifeRespVO> result = deviceRepairService.repairLife(eqpId,pageNo,pageSize);
        return success(result);
    }


    @Resource
    private RabbitTemplate rabbitTemplate;
    @GetMapping("/mqtest")
    @Operation(summary = "mqtest")
    public CommonResult<PageResult<RepairLifeRespVO>> mqtest(){
        HashMap<String, Object> map = new HashMap<>();
        map.put("type", "111");
        map.put("ids", Arrays.asList(1,2,3));
        rabbitTemplate.convertAndSend(MQ_QUEUE,map);
        return success(null);
    }

    @Resource
    BpmFormMapper bpmFormMapper;

    @Resource
    DictDataMapper dictDataMapper;

    @GetMapping("/testPy")
    @Operation(summary = "调用py")
    public CommonResult<PageResult<RepairLifeRespVO>> testPy(){
        List<BpmFormDO> forms = bpmFormMapper.selectList(new LambdaQueryWrapperX<BpmFormDO>()
                .like(BpmFormDO::getName, "TPM")
                .select(BpmFormDO::getId,BpmFormDO::getConf));
        ArrayList<DictDataDO> dictDataDOS = new ArrayList<>();
        for (BpmFormDO form : forms) {
            try {
                String pyPath = "D:\\main.py";
//                String formJson = "D:\\"+form.getId()+".json";
                String formId = form.getId()+"";
                ProcessBuilder pb = new ProcessBuilder("python",pyPath,formId);
                pb.redirectErrorStream(true);
                Process process = pb.start();
                // 写入数据到Python的stdin
                // 向Python脚本的标准输入写入JSON字符串
                // 写入数据到Python的stdin
                OutputStream outputStream = process.getOutputStream();
                outputStream.write(form.getConf().getBytes());
                outputStream.flush();
                outputStream.close();

                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;

                while ((line = reader.readLine()) != null) {
                    String replace = StrUtil.replace(line, "'", "\"");
                    System.out.println(replace);
                    try {
                        JSON parse = JSONUtil.parse(replace);
                        Map<String,FormColumnConfig> map = parse.toBean(new cn.hutool.core.lang.TypeReference<Map<String,FormColumnConfig>>() {
                        });
                        for (Map.Entry<String, FormColumnConfig> stringFormColumnConfigEntry : map.entrySet()) {
                            DictDataDO dictDataDO = new DictDataDO();
                            dictDataDO.setDictType("check_form_column_config");
                            dictDataDO.setLabel(stringFormColumnConfigEntry.getKey());
                            dictDataDO.setValue(JSONUtil.toJsonStr(stringFormColumnConfigEntry.getValue()));
                            dictDataDO.setSort(1);
                            dictDataDO.setRemark("");
                            dictDataDO.setColorType("");
                            dictDataDO.setCssClass("");
                            dictDataDO.setStatus(0);
                            dictDataDOS.add(dictDataDO);
                        }
                    }catch (Exception e){

                    }
                }

                int exitCode = process.waitFor();
                System.out.println("Exited with error code " + exitCode);
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        }
        dictDataMapper.insertBatch(dictDataDOS);
        return null;
    }

    @GetMapping("/relation-check-maintanence")
    @Operation(summary = "获得关联的维修、点检单")
    public CommonResult<List<ProcessInstanceIdVO>> getRelationCheckMaintanence(@RequestParam(required = false) Long eqpId) {
        List<ProcessInstanceIdVO> res = new ArrayList<>();
        if (Objects.isNull(eqpId)){
            return success(res);
        }
        List<BpmDeviceCheckDO> checkDOList = bpmDeviceCheckMapper.getByEqpId(eqpId);
        List<BpmDeviceMaintanenceDO> maintanenceDOList = bpmDeviceMaintanenceMapper.getByEqpId(eqpId);
        for (BpmDeviceCheckDO bpmDeviceCheckDO : checkDOList) {
            ProcessInstanceIdVO processInstanceIdVO = new ProcessInstanceIdVO();
            BeanUtil.copyProperties(bpmDeviceCheckDO,processInstanceIdVO);
            res.add(processInstanceIdVO);
        }
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : maintanenceDOList) {
            ProcessInstanceIdVO processInstanceIdVO = new ProcessInstanceIdVO();
            BeanUtil.copyProperties(bpmDeviceMaintanenceDO,processInstanceIdVO);
            res.add(processInstanceIdVO);
        }
        return success(res);
    }


    @GetMapping("/time/cost")
    @Operation(summary = "节点耗时按天拆分")
    public void timeCost() {
        List<BpmDeviceRepairDO> bpmDeviceRepairDOS = deviceRepairMapper.selectList(
                new LambdaQueryWrapperX<BpmDeviceRepairDO>()
                        .orderByDesc(BpmDeviceRepairDO::getCreateTime)
                        .eq(BpmDeviceRepairDO::getWrapResult,10)
                        .or()
                        .eq(BpmDeviceRepairDO::getWrapResult,1));
        for (BpmDeviceRepairDO bpmDeviceRepairDO : bpmDeviceRepairDOS) {
            bpmUtilService.mqSecondProcess(bpmDeviceRepairDO.getProcessInstanceId(), MqTypeEnum.TIMECOST2.getType());
        }
    }

    @GetMapping("/testPy2")
    @Operation(summary = "调用py2")
    public CommonResult<PageResult<RepairLifeRespVO>> testPy2(){
        List<BpmFormDO> forms = bpmFormMapper.selectList(new LambdaQueryWrapperX<BpmFormDO>()
                .like(BpmFormDO::getName, "开炉")
                .select(BpmFormDO::getId,BpmFormDO::getConf));
        ArrayList<DictDataDO> dictDataDOS = new ArrayList<>();
        for (BpmFormDO form : forms) {
            try {
                String pyPath = "D:\\main_open_stove.py";
//                String formJson = "D:\\"+form.getId()+".json";
                String formId = form.getId()+"";
                ProcessBuilder pb = new ProcessBuilder("python",pyPath,formId);
                pb.redirectErrorStream(true);
                Process process = pb.start();
                // 写入数据到Python的stdin
                // 向Python脚本的标准输入写入JSON字符串
                // 写入数据到Python的stdin
                OutputStream outputStream = process.getOutputStream();
                outputStream.write(form.getConf().getBytes());
                outputStream.flush();
                outputStream.close();

                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;

                while ((line = reader.readLine()) != null) {
                    String replace = StrUtil.replace(line, "'", "\"");
                    System.out.println(replace);
                    try {
                        JSON parse = JSONUtil.parse(replace);
                        Map<String,FormColumnConfig> map = parse.toBean(new cn.hutool.core.lang.TypeReference<Map<String,FormColumnConfig>>() {
                        });
                        for (Map.Entry<String, FormColumnConfig> stringFormColumnConfigEntry : map.entrySet()) {
                            DictDataDO dictDataDO = new DictDataDO();
                            dictDataDO.setDictType("check_form_column_config");
                            dictDataDO.setLabel(stringFormColumnConfigEntry.getKey());
                            dictDataDO.setValue(JSONUtil.toJsonStr(stringFormColumnConfigEntry.getValue()));
                            dictDataDO.setSort(1);
                            dictDataDO.setRemark("");
                            dictDataDO.setColorType("");
                            dictDataDO.setCssClass("");
                            dictDataDO.setStatus(0);
                            dictDataDOS.add(dictDataDO);
                        }
                    }catch (Exception e){

                    }
                }

                int exitCode = process.waitFor();
                System.out.println("Exited with error code " + exitCode);
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        }
        dictDataMapper.insertBatch(dictDataDOS);
        return null;
    }

    @PostMapping("/display")
    @Operation(summary = "是否展示修改")
    public CommonResult<Boolean> updateDisplay(@Valid @RequestBody UpdateDisplayVO vo) {
        return success(deviceRepairService.updateDisplay(vo.getIds(),vo.getDisplayFlag()));
    }

    @GetMapping("/dataTrans")
    @Operation(summary = "json数据存table")
    public CommonResult<Boolean> dataTrans() {
        return success(deviceRepairService.dataTrans());
    }


    @GetMapping("/ledger-page-outer")
    @Operation(summary = "获得对外设备点检记录")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmRepairSimpleRespVO>> getPageOuter(@Valid BpmDeviceRepairPageReqVO pageVO) {
        PageResult<BpmRepairSimpleRespVO> pageResult = deviceRepairService.getPageOuter(pageVO);
        return success(pageResult);
    }

    @GetMapping("/valid")
    @Operation(summary = "点检、保养异常时调用 检查是否已经生成了对应点检保养工单的维修单")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<Boolean> valid(@RequestParam String processInstanceId) {
        return success(deviceRepairService.getByRelationId(processInstanceId));
    }

    @GetMapping("/autoData")
    @Operation(summary = "维修单自动填充数据")
    public CommonResult<AutoDataDto> autoData(@RequestParam String processInstanceId) {
        return success(deviceRepairService.autoData(processInstanceId));
    }

    @GetMapping("/getTaskTime")
    @Operation(summary = "获取节点时间")
    public CommonResult<List<TaskTimeConsumeDO>> getTaskTime(@RequestParam("id") Long id) {
        return success(deviceRepairService.getTaskTime(id));
    }
    @PostMapping("/updateTime")
    @Operation(summary = "更新工单时间")
    public CommonResult<Boolean> updateTime(@RequestBody List<TaskTimeConsumeDO> list) {
        return success(deviceRepairService.updateTime(list));
    }

    @GetMapping("/getErrorTypeList")
    @Operation(summary = "获取维修-故障类型集合")
    public CommonResult<List<String>> getErrorTypeList() {
        return success(deviceRepairService.getErrorTypeList());
    }
}
