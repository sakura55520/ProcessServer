package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.bpm.api.formdata.FormColumnConfig;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.UpdateDisplayVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.RepairLifeRespVO;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceIdReqVo;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.convert.bpmdevicemaintanence.BpmDeviceMaintanenceConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmFormDO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence.BpmDeviceMaintanenceMapper;
import com.cczn.pms.module.bpm.dal.mysql.definition.BpmFormMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum;
import com.cczn.pms.module.bpm.enums.definition.MqTypeEnum;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.bpm.service.task.BpmTaskService;
import com.cczn.pms.module.system.dal.dataobject.dict.DictDataDO;
import com.cczn.pms.module.system.dal.mysql.dict.DictDataMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - BPM 机器保养工作流")
@RestController
@RequestMapping("/bpm/device-maintanence")
@Validated
public class BpmDeviceMaintanenceController {

    @Resource
    private BpmDeviceMaintanenceService deviceMaintanenceService;

    @Resource
    private BpmUtilServiceImpl bpmUtilService;

    @PostMapping("/create")
    @Operation(summary = "客户端 创建BPM 机器保养工作流")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:create')")
    public CommonResult<Long> createDeviceMaintanence(@Valid @RequestBody BpmDeviceMaintanenceCreateReqVO createReqVO) {
        return success(deviceMaintanenceService.createDeviceMaintanence(getLoginUserId(), createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新BPM 机器保养工作流")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:update')")
    public CommonResult<Boolean> updateDeviceMaintanence(@Valid @RequestBody BpmDeviceMaintanenceUpdateReqVO updateReqVO) {
        deviceMaintanenceService.updateDeviceMaintanence(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除BPM 机器保养工作流")
    @Parameter(
            name = "id",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:delete')")
    public CommonResult<Boolean> deleteDeviceMaintanence(@Valid @RequestBody BpmDeviceMaintanenceBatchDeleteVO vo) {
        for (Long id : vo.getIdList()) {
            deviceMaintanenceService.deleteDeviceMaintanence(id,vo.getBatchFlag());
        }
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得BPM 机器保养工作流")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<BpmDeviceMaintanenceRespVO> getDeviceMaintanence(@RequestParam("id") Long id) {
        BpmDeviceMaintanenceDO deviceMaintanence = deviceMaintanenceService.getDeviceMaintanence(id);
        return success(BpmDeviceMaintanenceConvert.INSTANCE.convert(deviceMaintanence));
    }


    @GetMapping("/list")
    @Operation(summary = "获得BPM 机器保养工作流列表")
    @Parameter(
            name = "ids",
            description = "编号列表",
            required = true,
            example = "1024,2048"
    )
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<BpmDeviceMaintanenceRespVO>> getDeviceMaintanenceList(@RequestParam("ids") Collection<Long> ids) {
        List<BpmDeviceMaintanenceDO> list = deviceMaintanenceService.getDeviceMaintanenceList(ids);
        return success(BpmDeviceMaintanenceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得BPM 机器保养工作流分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceMaintanenceRespVO>> getDeviceMaintanencePage(@Valid BpmDeviceMaintanencePageReqVO pageVO) {
        PageResult<BpmDeviceMaintanenceRespVO> pageResult = deviceMaintanenceService.getDeviceMaintanencePage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/ledger-page")
    @Operation(summary = "获得BPM 机器保养台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceMaintanenceRespVO>> getDeviceMaintanenceLedgerPage(@Valid BpmDeviceMaintanencePageReqVO pageVO) {
        PageResult<BpmDeviceMaintanenceRespVO> pageResult =
                deviceMaintanenceService.getDeviceMaintanenceLedgerPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/ledger-page-new")
    @Operation(summary = "获得BPM 机器保养台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<BpmDeviceMaintanenceTableRespVO> getDeviceMaintanenceLedgerPageNew(@Valid BpmDeviceMaintanencePageReqVO pageVO) {
        BpmDeviceMaintanenceTableRespVO pageResult =
                deviceMaintanenceService.getDeviceMaintanenceLedgerPageNew(pageVO);
        return success(pageResult);
    }

    @GetMapping("/app-my-page")
    @Operation(summary = "获得BPM 机器保养台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceMaintanenceRespVO>> getAppDeviceMaintanenceMyPage(@Valid BpmDeviceMaintanencePageReqVO pageVO) {
        PageResult<BpmDeviceMaintanenceRespVO> pageResult =
                deviceMaintanenceService.getAppDeviceMaintanenceMyPage(getLoginUserId(), pageVO);
        return success(pageResult);
    }


    @GetMapping("/app-my-count")
    @Operation(summary = "获得BPM 机器维修台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<BpmDeviceMaintanenceCountVO>> getAppDeviceRepairMyCount(@Valid BpmDeviceIdReqVo pageVO) {
        List<BpmDeviceMaintanenceCountVO> countResult =
                deviceMaintanenceService.getAppDeviceMaintanenceMyCount(getLoginUserId(),
                        pageVO);
        return success(countResult);
    }


    @GetMapping("/web-my-page")
    @Operation(summary = "获得BPM 机器保养台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceMaintanenceRespVO>> getWebDeviceMaintanenceMyPage(@Valid BpmDeviceMaintanencePageReqVO pageVO) {
        PageResult<BpmDeviceMaintanenceRespVO> pageResult =
                deviceMaintanenceService.getWebDeviceMaintanenceMyPage(getLoginUserId(),
                        pageVO);
        return success(pageResult);
    }

    @GetMapping("/web-my-list-count")
    @Operation(summary = "获得BPM 机器保养台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<BpmDeviceMaintanenceCountVO>> getWebDeviceMaintanenceMyListCount(
            @Param("processTreeId") Long processTreeId,
            @RequestParam(value = "displayFlag",required = false) Boolean displayFlag) {
        List<BpmDeviceMaintanenceCountVO> countResult =
                deviceMaintanenceService.getWebDeviceMaintanenceMyListCount(getLoginUserId(), processTreeId,displayFlag);
        return success(countResult);
    }

    //    @GetMapping("/export-excel")
//    @Operation(summary = "导出BPM 机器保养工作流 Excel")
//    @PreAuthorize("@ss.hasPermission('bpm:process-instance:export')")
//    @OperateLog(type = EXPORT)
//    public void exportDeviceMaintanenceExcel(@Valid BpmDeviceMaintanenceExportReqVO exportReqVO,
//                                             HttpServletResponse response) throws IOException {
//        List<BpmDeviceMaintanenceDO> list = deviceMaintanenceService.getDeviceMaintanenceList(exportReqVO);
//        // 导出 Excel
//        List<BpmDeviceMaintanenceExcelVO> datas = BpmDeviceMaintanenceConvert.INSTANCE.convertList02(list);
//        ExcelUtils.write(response, "BPM 机器保养工作流.xls", "数据", BpmDeviceMaintanenceExcelVO.class, datas);
//    }
    @GetMapping("/export-excel")
    @Operation(summary = "导出BPM 机器维修工作流 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceMaintanenceExcel(@Valid BpmDeviceMaintanenceExportReqVO exportReqVO,
                                             HttpServletResponse response) throws IOException {
        deviceMaintanenceService.getDeviceMaintanenceListExport(response,
                exportReqVO);
    }

    @Resource
    private BpmDeviceMaintanenceMapper bpmDeviceMaintanenceMapper;

    @GetMapping("/director")
    @Operation(summary = "责任人")
    public void director() {
        List<BpmDeviceMaintanenceDO> bpmDeviceMaintanenceDOS = bpmDeviceMaintanenceMapper.selectList().stream()
                .filter(o-> Objects.equals(BpmPmsWrapperEnum.已完成.getId(), o.getWrapResult())).collect(Collectors.toList());
        // 表单数据清洗
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : bpmDeviceMaintanenceDOS) {
            deviceMaintanenceService.updateDirectorByInstanceId(bpmDeviceMaintanenceDO.getProcessInstanceId());
        }

    }

    @Resource
    private BpmTaskService bpmTaskService;

    @GetMapping("/endTime")
    @Operation(summary = "工单结束时间")
    public void endTime() {
        List<BpmDeviceMaintanenceDO> bpmDeviceMaintanenceDOS = bpmDeviceMaintanenceMapper.selectList().stream()
                .filter(o-> Objects.equals(BpmPmsWrapperEnum.已完成.getId(), o.getWrapResult())).collect(Collectors.toList());
        // 表单数据清洗
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : bpmDeviceMaintanenceDOS) {
            List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(bpmDeviceMaintanenceDO.getProcessInstanceId());
            if (CollUtil.isNotEmpty(tasks)){
                bpmDeviceMaintanenceDO.setEndTime(tasks.get(0).getEndTime());
            }
        }
        bpmDeviceMaintanenceMapper.updateBatch(bpmDeviceMaintanenceDOS);
    }


    @GetMapping("/taskTime")
    @Operation(summary = "节点耗时")
    public void taskTime() {
        List<BpmDeviceMaintanenceDO> bpmDeviceMaintanenceDOS = bpmDeviceMaintanenceMapper.selectList().stream()
                .filter(o-> Objects.equals(BpmPmsWrapperEnum.已完成.getId(), o.getWrapResult())).collect(Collectors.toList());
        // 表单数据清洗
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : bpmDeviceMaintanenceDOS) {
            deviceMaintanenceService.insertTaskTimeCost(bpmDeviceMaintanenceDO.getProcessInstanceId());
        }
    }

    @GetMapping("/data")
    @Operation(summary = "清洗数据")
    public void cleanData() {
        List<BpmDeviceMaintanenceDO> bpmDeviceMaintanenceDOS = bpmDeviceMaintanenceMapper.selectList(
                new LambdaQueryWrapperX<BpmDeviceMaintanenceDO>()
                        .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime)
                        .eq(BpmDeviceMaintanenceDO::getWrapResult,10)
                        .eq(BpmDeviceMaintanenceDO::getResult,2));
        // 表单数据清洗
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : bpmDeviceMaintanenceDOS) {
            bpmUtilService.updateFormExt(bpmDeviceMaintanenceDO.getProcessInstanceId());
        }
    }

    @Resource
    private BpmFormMapper bpmFormMapper;

    @Resource
    private DictDataMapper dictDataMapper;

    @GetMapping("/testPy")
    @Operation(summary = "调用py")
    public CommonResult<PageResult<RepairLifeRespVO>> testPy(){
        List<BpmFormDO> forms = bpmFormMapper.selectList(new LambdaQueryWrapperX<BpmFormDO>()
                .like(BpmFormDO::getName, "设备保养单")
                .select(BpmFormDO::getId,BpmFormDO::getConf));
        ArrayList<DictDataDO> dictDataDOS = new ArrayList<>();
        for (BpmFormDO form : forms) {
            try {
                String pyPath = "D:\\maintanence\\matainence.py";
//                String formJson = "D:\\maintanence\\"+form.getId()+".json";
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
                        Map<String, FormColumnConfig> map = parse.toBean(new cn.hutool.core.lang.TypeReference<Map<String,FormColumnConfig>>() {
                        });
                        for (Map.Entry<String, FormColumnConfig> stringFormColumnConfigEntry : map.entrySet()) {
                            DictDataDO dictDataDO = new DictDataDO();
                            dictDataDO.setDictType("maintanence_form_column_config");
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

    @GetMapping("/data/instanceid")
    @Operation(summary = "清洗数据")
    public void cleanData(@RequestParam String processInstanceId) {
        bpmUtilService.updateFormExt(processInstanceId);
    }

    @GetMapping("/data/time")
    @Operation(summary = "清洗数据")
    public void cleanDataTime(@RequestParam String time) {
        if (StrUtil.isBlank(time)) return;
        LocalDateTime parse = LocalDateTimeUtil.parse(time, "yyyy-MM-dd");
        List<BpmDeviceMaintanenceDO> bpmDeviceMaintanenceDOS = bpmDeviceMaintanenceMapper.selectList(
                new LambdaQueryWrapperX<BpmDeviceMaintanenceDO>()
                        .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime)
                        .eq(BpmDeviceMaintanenceDO::getWrapResult,10)
                        .eq(BpmDeviceMaintanenceDO::getResult,2)
                        .le(BaseDO::getCreateTime,LocalDateTimeUtil.endOfDay(parse))
                        .ge(BaseDO::getCreateTime,LocalDateTimeUtil.beginOfDay(parse)));
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : bpmDeviceMaintanenceDOS) {
            bpmUtilService.updateFormExt(bpmDeviceMaintanenceDO.getProcessInstanceId());
        }
    }

    @GetMapping("/time/cost")
    @Operation(summary = "进行中已完成工单耗时处理")
    public void timeCost() {
        List<BpmDeviceMaintanenceDO> bpmDeviceMaintanenceDOS = bpmDeviceMaintanenceMapper.selectList(
                new LambdaQueryWrapperX<BpmDeviceMaintanenceDO>()
                        .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime)
                        .eq(BpmDeviceMaintanenceDO::getWrapResult,10)
                        .or()
                        .eq(BpmDeviceMaintanenceDO::getWrapResult,1));
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : bpmDeviceMaintanenceDOS) {
            bpmUtilService.mqSecondProcess(bpmDeviceMaintanenceDO.getProcessInstanceId(), MqTypeEnum.TIMECOST2.getType());
        }
    }

    @PostMapping("/display")
    @Operation(summary = "是否展示修改")
    public CommonResult<Boolean> updateDisplay(@Valid @RequestBody UpdateDisplayVO vo) {
        return success(deviceMaintanenceService.updateDisplay(vo.getIds(),vo.getDisplayFlag()));
    }


    @GetMapping("/getTaskTime")
    @Operation(summary = "获取节点时间")
    public CommonResult<List<TaskTimeConsumeDO>> getTaskTime(@RequestParam("id") Long id) {
        return success(deviceMaintanenceService.getTaskTime(id));
    }
    @PostMapping("/updateTime")
    @Operation(summary = "更新工单时间")
    public CommonResult<Boolean> updateTime(@RequestBody List<TaskTimeConsumeDO> list) {
        return success(deviceMaintanenceService.updateTime(list));
    }

    @GetMapping("/time/cost/processInstance")
    @Operation(summary = "进行中已完成工单耗时处理")
    public void timeCostProcessInstance(@RequestParam String processInstanceId) {
        bpmUtilService.mqSecondProcess(processInstanceId, MqTypeEnum.TIMECOST2.getType());
    }

    @GetMapping("/ledger-page-outer")
    @Operation(summary = "获得对外设备点检记录")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmMaintanenceSimpleRespVO>> getPageOuter(@Valid BpmDeviceMaintanencePageReqVO pageVO) {
        PageResult<BpmMaintanenceSimpleRespVO> pageResult = deviceMaintanenceService.getPageOuter(pageVO);
        return success(pageResult);
    }
}
