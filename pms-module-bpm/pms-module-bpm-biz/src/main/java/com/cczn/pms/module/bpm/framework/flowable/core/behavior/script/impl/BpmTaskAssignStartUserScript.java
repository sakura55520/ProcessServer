package com.cczn.pms.module.bpm.framework.flowable.core.behavior.script.impl;

import com.cczn.pms.framework.common.util.collection.SetUtils;
import com.cczn.pms.framework.common.util.number.NumberUtils;
import com.cczn.pms.module.bpm.enums.definition.BpmTaskRuleScriptEnum;
import com.cczn.pms.module.bpm.framework.flowable.core.behavior.script.BpmTaskAssignScript;
import com.cczn.pms.module.bpm.service.task.BpmProcessInstanceService;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.Set;
import javax.annotation.Resource;

/**
 * 分配给发起人审批的 Script 实现类
 * <p>
 * PMS
 */
@Component
public class BpmTaskAssignStartUserScript implements BpmTaskAssignScript {

    @Resource
    @Lazy // 解决循环依赖
    private BpmProcessInstanceService bpmProcessInstanceService;

    @Override
    public Set<Long> calculateTaskCandidateUsers(String processInstanceId) {
        ProcessInstance processInstance = bpmProcessInstanceService.getProcessInstance(processInstanceId);
        Long startUserId = NumberUtils.parseLong(processInstance.getStartUserId());
        return SetUtils.asSet(startUserId);
    }

    @Override
    public BpmTaskRuleScriptEnum getEnum() {
        return BpmTaskRuleScriptEnum.START_USER;
    }

}
