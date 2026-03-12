package com.cczn.pms.module.bpm.service.bpmutilservice;

import com.cczn.pms.module.bpm.controller.admin.task.vo.instance.BpmProcessInstanceUpdateFormReqVO;

import java.util.Map;

/**
 * @author qiukeren
 */
public interface BpmVariableService {


    void updateProcessInstanceForm(
            String processInstanceId, Map<String, Object> processInstanceVariables);

    Map<String, String> makeParams(String processInstanceId);

    void updateProcessInstanceForm(Long loginUserId,
                                   BpmProcessInstanceUpdateFormReqVO updateFormReqVO);

    void updateProcessInstanceForm(String processInstanceId);
}
