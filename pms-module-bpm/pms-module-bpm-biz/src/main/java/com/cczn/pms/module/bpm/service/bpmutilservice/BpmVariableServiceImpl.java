package com.cczn.pms.module.bpm.service.bpmutilservice;

import com.cczn.pms.framework.common.util.date.TimeUtils;
import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.module.bpm.controller.admin.task.vo.instance.BpmProcessInstanceUpdateFormReqVO;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceDeleteReasonEnum;
import com.cczn.pms.module.bpm.service.approval.BpmMaintanencePlanApprovalService;
import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
import com.cczn.pms.module.bpm.service.task.BpmProcessInstanceService;
import com.cczn.pms.module.bpm.service.task.BpmTaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.Resource;

/**
 * @author qiukeren
 */
@Service
@Validated
@Slf4j
public class BpmVariableServiceImpl implements BpmVariableService {

    @Resource
    private BpmProcessInstanceService bpmProcessInstanceService;

    @Resource
    private BpmDeviceRepairService bpmDeviceRepairService;


    @Resource
    private BpmDeviceCheckService bpmDeviceCheckService;


    @Resource
    private BpmDeviceMaintanenceService bpmDeviceMaintanenceService;


    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Resource
    private BpmTaskService bpmTaskService;

    @Resource
    private BpmUtilService bpmUtilService;

    @Resource
    private BpmMaintanencePlanApprovalService bpmMaintanencePlanApprovalService;


    @Override
    public void updateProcessInstanceForm(String processInstanceId, Map<String, Object> processInstanceVariables) {
        bpmDeviceRepairService.updateFormVariable(processInstanceId, processInstanceVariables);
        bpmDeviceCheckService.updateFormVariable(processInstanceId, processInstanceVariables);
        bpmDeviceMaintanenceService.updateFormVariable(processInstanceId, processInstanceVariables);
        bpmMaintanencePlanApprovalService.updateFormVariable(processInstanceId, processInstanceVariables);

        processInstanceService.addProcessInstanceFormVariables(processInstanceId, processInstanceVariables);

    }


    @Override
    public Map<String, String> makeParams(String processInstanceId) {

        Map<String, String> params = new ConcurrentHashMap<>();

        List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(processInstanceId);
        Set<String> jiedanKeys = bpmUtilService.getJiedanKeys();
        try {
            tasks.forEach(task -> {
                if (task != null && task.getEndTime() != null) {
                    //
                    if (jiedanKeys.contains(task.getName())
                            && BpmProcessInstanceDeleteReasonEnum.isTaskDoneUser(task.getReason())) {
                        params.put("pmsJiedanTime", TimeUtils.Formate(task.getEndTime()));
                        if (Objects.nonNull(task.getAssigneeUser())) {
                            params.put("pmsJiedanUser", task.getAssigneeUser().getNickname());
                        }
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            // 获取接单后一个任务节点
            BpmTaskRespVO task = getWorkTask(tasks);

            if (task != null && task.getEndTime() != null) {
                params.put("pmsWorkStartTime", TimeUtils.Formate(task.getCreateTime()));
                params.put("pmsWorkEndTime", TimeUtils.Formate(task.getEndTime()));
                params.put("pmsWorkTotalTime", toTime2(task.getEndTime().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - task.getCreateTime().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return params;
    }


    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");


    private String toTime2(Long millis) {
        String hms = String.format("%02d:%02d:%02d", TimeUnit.MILLISECONDS.toHours(millis), TimeUnit.MILLISECONDS.toMinutes(millis) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(millis)), TimeUnit.MILLISECONDS.toSeconds(millis) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millis)));
        return hms;
    }

    private BpmTaskRespVO getWorkTask(List<BpmTaskRespVO> tasks) {
        try {
            Set<String> jiedanKeys = bpmUtilService.getJiedanKeys();
            for (int i = 0; i < tasks.size(); i++) {
                BpmTaskRespVO task = tasks.get(i);
                if (jiedanKeys.contains(task.getName()) && i > 0) {
                    if (!jiedanKeys.contains(tasks.get(i - 1).getName())){
                        return tasks.get(i - 1);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    @Override
    public void updateProcessInstanceForm(Long loginUserId, BpmProcessInstanceUpdateFormReqVO updateFormReqVO) {
        String processInstanceId = updateFormReqVO.getId();

        // 发起 BPM 流程
        Map<String, Object> processInstanceVariables = JsonUtils.parseObject(updateFormReqVO.getFormData(), HashMap.class);

        Set<String> keys = new HashSet<>(processInstanceVariables.keySet());

        keys.forEach(key -> {
            if (key.startsWith("pms")) {
                processInstanceVariables.remove(key);
            }
        });

        Map<String, String> params = makeParams(processInstanceId);

        processInstanceVariables.putAll(params);

        updateProcessInstanceForm(processInstanceId, processInstanceVariables);

    }

    @Override
    public void updateProcessInstanceForm(String processInstanceId) {
        try {
            Map<String, Object> m = new HashMap<>(makeParams(processInstanceId));
            updateProcessInstanceForm(processInstanceId, m);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
