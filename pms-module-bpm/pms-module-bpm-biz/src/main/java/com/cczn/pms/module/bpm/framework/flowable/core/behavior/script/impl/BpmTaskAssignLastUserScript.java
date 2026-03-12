package com.cczn.pms.module.bpm.framework.flowable.core.behavior.script.impl;

import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.util.collection.SetUtils;
import com.cczn.pms.framework.common.util.number.NumberUtils;
import com.cczn.pms.module.bpm.enums.definition.BpmTaskRuleScriptEnum;
import com.cczn.pms.module.bpm.framework.flowable.core.behavior.script.BpmTaskAssignScript;
import org.flowable.engine.HistoryService;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import javax.annotation.Resource;

/**
 * 分配给上一个节点的人审批的 Script 实现类
 * <p>
 * PMS
 *
 * @author qiukeren
 */
@Component
public class BpmTaskAssignLastUserScript implements BpmTaskAssignScript {

    @Resource
    @Lazy
    private HistoryService historyService;

    @Override
    public Set<Long> calculateTaskCandidateUsers(String processInstanceId) {
        List<HistoricTaskInstance> tasks =
                historyService.createHistoricTaskInstanceQuery().processInstanceId(processInstanceId).orderByHistoricTaskInstanceStartTime().desc() // 创建时间倒序
                        .list();
        // 多个用户 会有多个接单节点 除了本人接单的 其他的节点deleteReason为MI_END  过滤掉
        tasks = tasks.stream().filter(o -> StrUtil.isBlank(o.getDeleteReason())).collect(Collectors.toList());
        if (tasks.isEmpty()){
            return new HashSet<>();
        }
        Long lastUserId = NumberUtils.parseLong(tasks.get(0).getAssignee());
        return SetUtils.asSet(lastUserId);
    }

    @Override
    public BpmTaskRuleScriptEnum getEnum() {
        return BpmTaskRuleScriptEnum.LAST_USER;
    }

}
