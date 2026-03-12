package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.*;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceIdReqVo;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.convert.bpmdevicecheck.BpmDeviceCheckConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
import com.cczn.pms.module.bpm.dal.mysql.processinstanceuserrelation.ProcessInstanceUserRelationMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum;
import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilService;
import com.cczn.pms.module.bpm.service.task.BpmTaskService;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.dal.mysql.user.AdminUserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - BPM 机器点检工作流")
@RestController
@RequestMapping("/bpm/device-check")
@Validated
public class BpmDeviceCheckController {

    @Resource
    private BpmDeviceCheckService deviceCheckService;

    @PostMapping("/create")
    @Operation(summary = "客户端 创建BPM 机器点检工作流")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:create')")
    public CommonResult<Long> createDeviceCheck(@Valid @RequestBody BpmDeviceCheckCreateReqVO createReqVO) {
        return success(deviceCheckService.createDeviceCheck(getLoginUserId(), createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新BPM 机器点检工作流")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:update')")
    public CommonResult<Boolean> updateDeviceCheck(@Valid @RequestBody BpmDeviceCheckUpdateReqVO updateReqVO) {
        deviceCheckService.updateDeviceCheck(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除BPM 机器点检工作流")
    @Parameter(
            name = "id",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:delete')")
    public CommonResult<Boolean> deleteDeviceCheck(@Valid @RequestBody BpmDeviceCheckBatchDeleteVO vo) {
        for (Long id : vo.getIdList()) {
            deviceCheckService.deleteDeviceCheck(id,vo.getBatchFlag());
        }
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得BPM 机器点检工作流")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<BpmDeviceCheckRespVO> getDeviceCheck(@RequestParam("id") Long id) {
        BpmDeviceCheckDO deviceCheck = deviceCheckService.getDeviceCheck(id);
        return success(BpmDeviceCheckConvert.INSTANCE.convert(deviceCheck));
    }


    @GetMapping("/list")
    @Operation(summary = "获得BPM 机器点检工作流列表")
    @Parameter(
            name = "ids",
            description = "编号列表",
            required = true,
            example = "1024,2048"
    )
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<BpmDeviceCheckRespVO>> getDeviceCheckList(@RequestParam("ids") Collection<Long> ids) {
        List<BpmDeviceCheckDO> list = deviceCheckService.getDeviceCheckList(ids);
        return success(BpmDeviceCheckConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得BPM 机器点检工作流分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceCheckRespVO>> getDeviceCheckPage(@Valid BpmDeviceCheckPageReqVO pageVO) {
        PageResult<BpmDeviceCheckRespVO> pageResult = deviceCheckService.getDeviceCheckPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/ledger-page")
    @Operation(summary = "获得BPM 机器点检台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceCheckRespVO>> getDeviceCheckLedgerPage(@Valid BpmDeviceCheckPageReqVO pageVO) {
        PageResult<BpmDeviceCheckRespVO> pageResult =
                deviceCheckService.getDeviceCheckLedgerPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/ledger-page-new")
    @Operation(summary = "获得BPM 机器点检台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<BpmDeviceCheckTableRespVO> getDeviceCheckLedgerPageNew(@Valid BpmDeviceCheckPageReqVO pageVO) {
        BpmDeviceCheckTableRespVO result =
                deviceCheckService.getDeviceCheckLedgerPageNew(pageVO);
        return success(result);
    }

    @GetMapping("/app-my-page")
    @Operation(summary = "获得BPM 机器点检台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceCheckRespVO>> getAppDeviceCheckMyPage(@Valid BpmDeviceCheckPageReqVO pageVO) {
        PageResult<BpmDeviceCheckRespVO> pageResult =
                deviceCheckService.getAppDeviceCheckMyPage(getLoginUserId(), pageVO);
        return success(pageResult);
    }


    @GetMapping("/app-my-count")
    @Operation(summary = "获得BPM 机器维修台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<BpmDeviceCheckCountVO>> getAppDeviceRepairMyCount(@Valid BpmDeviceIdReqVo pageVO) {
        List<BpmDeviceCheckCountVO> countResult =
                deviceCheckService.getAppDeviceCheckMyCount(getLoginUserId(),
                        pageVO);
        return success(countResult);
    }

    @GetMapping("/web-my-page")
    @Operation(summary = "获得BPM 机器点检台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmDeviceCheckRespVO>> getWebDeviceCheckMyPage(@Valid BpmDeviceCheckPageReqVO pageVO) {
        PageResult<BpmDeviceCheckRespVO> pageResult =
                deviceCheckService.getWebDeviceCheckMyPage(getLoginUserId(),
                        pageVO);
        return success(pageResult);
    }

    @GetMapping("/web-my-list-count")
    @Operation(summary = "获得BPM 机器点检台账分页")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<List<BpmDeviceCheckCountVO>> getWebDeviceCheckMyListCount(
            @Param("processTreeId") Long processTreeId,
            @RequestParam(value = "displayFlag",required = false) Boolean displayFlag) {
        List<BpmDeviceCheckCountVO> countResult =
                deviceCheckService.getWebDeviceCheckMyListCount(getLoginUserId(), processTreeId,displayFlag);
        return success(countResult);
    }

//    @GetMapping("/export-excel")
//    @Operation(summary = "导出BPM 机器点检工作流 Excel")
//    @PreAuthorize("@ss.hasPermission('bpm:process-instance:export')")
//    @OperateLog(type = EXPORT)
//    public void exportDeviceCheckExcel(@Valid BpmDeviceCheckExportReqVO exportReqVO,
//                                        HttpServletResponse response) throws IOException {
//        List<BpmDeviceCheckDO> list = deviceCheckService.getDeviceCheckList(exportReqVO);
//        // 导出 Excel
//        List<BpmDeviceCheckExcelVO> datas = BpmDeviceCheckConvert.INSTANCE.convertList02(list);
//        ExcelUtils.write(response, "BPM 机器点检工作流.xls", "数据", BpmDeviceCheckExcelVO.class, datas);
//    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出BPM 机器维修工作流 Excel")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceCheckExcel(@Valid BpmDeviceCheckExportReqVO exportReqVO,
                                       HttpServletResponse response) throws IOException {
        deviceCheckService.getDeviceCheckListExport(response,
                exportReqVO);
    }

    @Resource
    private ProcessInstanceUserRelationMapper processInstanceUserRelationMapper;
    @Resource
    private AdminUserMapper adminUserMapper;


    @GetMapping("/updateDeptId")
    @Operation(summary = "更新deptId")
    @DataPermission(enable = false) // 避免获取不到用户信息
    public void updateDeptId() {
        Map<Long, Long> collect = adminUserMapper.selectList().stream().collect(Collectors.toMap(AdminUserDO::getId, AdminUserDO::getDeptId));
        List<ProcessInstanceUserRelationDO> processInstanceUserRelationDOS = processInstanceUserRelationMapper.selectList(new LambdaQueryWrapperX<ProcessInstanceUserRelationDO>().select(ProcessInstanceUserRelationDO::getId, ProcessInstanceUserRelationDO::getUserId));
        for (ProcessInstanceUserRelationDO processInstanceUserRelationDO : processInstanceUserRelationDOS) {
            if (collect.containsKey(processInstanceUserRelationDO.getUserId())){
                processInstanceUserRelationDO.setDeptId(collect.get(processInstanceUserRelationDO.getUserId()));
            }
        }
        processInstanceUserRelationMapper.updateBatch(processInstanceUserRelationDOS);
    }

    @Resource
    BpmDeviceCheckMapper bpmDeviceCheckMapper;

    @Resource
    @Lazy
    BpmUtilService bpmUtilService;

    @GetMapping("/data")
    @Operation(summary = "清洗数据")
    public void cleanData() {
        List<BpmDeviceCheckDO> bpmDeviceCheckDOS = bpmDeviceCheckMapper.selectList(
                new LambdaQueryWrapperX<BpmDeviceCheckDO>()
                        .orderByDesc(BpmDeviceCheckDO::getCreateTime)
                        .eq(BpmDeviceCheckDO::getWrapResult,10)
                        .eq(BpmDeviceCheckDO::getResult,2));
        // 表单数据清洗
        for (BpmDeviceCheckDO bpmDeviceCheckDO : bpmDeviceCheckDOS) {
            bpmUtilService.updateFormExt(bpmDeviceCheckDO.getProcessInstanceId());
        }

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
        List<BpmDeviceCheckDO> bpmDeviceCheckDOS = bpmDeviceCheckMapper.selectList(
                new LambdaQueryWrapperX<BpmDeviceCheckDO>()
                        .orderByDesc(BpmDeviceCheckDO::getCreateTime)
                        .eq(BpmDeviceCheckDO::getWrapResult,10)
                        .eq(BpmDeviceCheckDO::getResult,2)
                        .le(BaseDO::getCreateTime,LocalDateTimeUtil.endOfDay(parse))
                        .ge(BaseDO::getCreateTime,LocalDateTimeUtil.beginOfDay(parse)));
        for (BpmDeviceCheckDO bpmDeviceCheckDO : bpmDeviceCheckDOS) {
            bpmUtilService.updateFormExt(bpmDeviceCheckDO.getProcessInstanceId());
        }
    }

    @Resource
    private BpmTaskService bpmTaskService;

    @GetMapping("/endTime")
    @Operation(summary = "清洗数据")
    public void endTime() {
        List<BpmDeviceCheckDO> bpmDeviceCheckDOS = bpmDeviceCheckMapper.selectList().stream()
                .filter(o-> Objects.equals(BpmPmsWrapperEnum.已完成.getId(), o.getWrapResult())).collect(Collectors.toList());
        // 表单数据清洗
        for (BpmDeviceCheckDO bpmDeviceCheckDO : bpmDeviceCheckDOS) {
            List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(bpmDeviceCheckDO.getProcessInstanceId());
            if (CollUtil.isNotEmpty(tasks)){
                bpmDeviceCheckDO.setEndTime(tasks.get(0).getEndTime());
            }
        }
        bpmDeviceCheckMapper.updateBatch(bpmDeviceCheckDOS);
    }

    @GetMapping("/director")
    @Operation(summary = "责任人")
    public void director() {
        List<BpmDeviceCheckDO> bpmDeviceCheckDOS = bpmDeviceCheckMapper.selectList().stream()
                .filter(o-> Objects.equals(BpmPmsWrapperEnum.已完成.getId(), o.getWrapResult())).collect(Collectors.toList());
        // 表单数据清洗
        for (BpmDeviceCheckDO bpmDeviceCheckDO : bpmDeviceCheckDOS) {
            deviceCheckService.updateDirectorByInstanceId(bpmDeviceCheckDO.getProcessInstanceId());
        }
    }

    @GetMapping("/taskTime")
    @Operation(summary = "节点耗时")
    public void taskTime() {
        List<BpmDeviceCheckDO> bpmDeviceCheckDOS = bpmDeviceCheckMapper.selectList().stream()
                .filter(o-> Objects.equals(BpmPmsWrapperEnum.已完成.getId(), o.getWrapResult())).collect(Collectors.toList());
        // 表单数据清洗
        for (BpmDeviceCheckDO bpmDeviceCheckDO : bpmDeviceCheckDOS) {
            deviceCheckService.insertTaskTimeCost(bpmDeviceCheckDO.getProcessInstanceId());
        }
    }

    @PostMapping("/display")
    @Operation(summary = "是否展示修改")
    public CommonResult<Boolean> updateDisplay(@Valid @RequestBody UpdateDisplayVO vo) {
        return success(deviceCheckService.updateDisplay(vo.getIds(),vo.getDisplayFlag()));
    }

    @GetMapping("/getTaskTime")
    @Operation(summary = "获取节点时间")
    public CommonResult<List<TaskTimeConsumeDO>> getTaskTime(@RequestParam("id") Long id) {
        return success(deviceCheckService.getTaskTime(id));
    }
    @PostMapping("/updateTime")
    @Operation(summary = "更新工单时间")
    public CommonResult<Boolean> updateTime(@RequestBody List<TaskTimeConsumeDO> list) {
        return success(deviceCheckService.updateTime(list));
    }

    @GetMapping("/ledger-page-outer")
    @Operation(summary = "获得对外设备点检记录")
    @PreAuthorize("@ss.hasPermission('bpm:process-instance:query')")
    public CommonResult<PageResult<BpmCheckSimpleRespVO>> getPageOuter(@Valid BpmDeviceCheckPageReqVO pageVO) {
        PageResult<BpmCheckSimpleRespVO> pageResult = deviceCheckService.getPageOuter(pageVO);
        return success(pageResult);
    }
}
