package com.cczn.pms.module.bpm.framework.flowable.core.behavior.script.impl;

import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.util.collection.SetUtils;
import com.cczn.pms.framework.common.util.number.NumberUtils;
import com.cczn.pms.module.bpm.enums.definition.BpmTaskRuleScriptEnum;
import com.cczn.pms.module.bpm.framework.flowable.core.behavior.script.BpmTaskAssignScript;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilService;
import org.flowable.engine.HistoryService;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 分配给接单人员的 Script 实现类
 * <p>
 * PMS
 *
 * @author 胡凯
 */
@Component
public class BpmTaskJieDanUserScript implements BpmTaskAssignScript {

    @Resource
    @Lazy
    private HistoryService historyService;

    @Resource
    @Lazy
    private BpmUtilService bpmUtilService;

    @Override
    public Set<Long> calculateTaskCandidateUsers(String processInstanceId) {
        List<HistoricTaskInstance> tasks =
                historyService.createHistoricTaskInstanceQuery().processInstanceId(processInstanceId).orderByHistoricTaskInstanceStartTime().desc() // 创建时间倒序
                        .list();
        // 接单键
        Set<String> jiedanKeys = bpmUtilService.getJiedanKeys();
        // 过滤出接单节点（多个用户 会有多个接单节点 ）
        tasks = tasks.stream().filter(o-> jiedanKeys.contains(o.getName()))
                // 除了本人接单的 其他的节点deleteReason为MI_END  过滤掉
                .filter(o -> StrUtil.isBlank(o.getDeleteReason())).collect(Collectors.toList());
        if (tasks.isEmpty()){
            return new HashSet<>();
        }
        Long jiedanUserId = NumberUtils.parseLong(tasks.get(0).getAssignee());
        return SetUtils.asSet(jiedanUserId);
    }

    @Override
    public BpmTaskRuleScriptEnum getEnum() {
        return BpmTaskRuleScriptEnum.JIEDAN_USER;
    }

}