package com.cczn.pms.module.bpm.convert.definition;

import com.cczn.pms.framework.common.util.collection.CollectionUtils;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.rule.BpmBindTaskAssignRuleRespVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.rule.BpmBindTaskAssignRuleVO;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmTaskAssignRuleDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindassignrule.TreeNodeBindAssignRuleDO;
import org.flowable.bpmn.model.UserTask;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

@Mapper
public interface BpmTaskAssignRuleConvert {
    BpmTaskAssignRuleConvert INSTANCE = Mappers.getMapper(BpmTaskAssignRuleConvert.class);

    default List<BpmBindTaskAssignRuleRespVO> convertList(List<UserTask> tasks, List<BpmTaskAssignRuleDO> rules) {
        Map<String, BpmTaskAssignRuleDO> ruleMap = CollectionUtils.convertMap(rules, BpmTaskAssignRuleDO::getTaskDefinitionKey);
        // 以 UserTask 为主维度，原因是：流程图编辑后，一些规则实际就没用了。
        return CollectionUtils.convertList(tasks, task -> {
            BpmBindTaskAssignRuleRespVO respVO = convert(ruleMap.get(task.getId()));
            if (respVO == null) {
                respVO = new BpmBindTaskAssignRuleRespVO();
                respVO.setTaskDefinitionKey(task.getId());
            }
            respVO.setTaskDefinitionName(task.getName());
            return respVO;
        });
    }

    default List<BpmBindTaskAssignRuleVO> convertList2(List<UserTask> tasks,
                                                       List<TreeNodeBindAssignRuleDO> rules) {
        Map<String, TreeNodeBindAssignRuleDO> ruleMap = CollectionUtils.convertMap(rules, TreeNodeBindAssignRuleDO::getTaskDefinitionKey);
        // 以 UserTask 为主维度，原因是：流程图编辑后，一些规则实际就没用了。
        return CollectionUtils.convertList(tasks, task -> {
            BpmBindTaskAssignRuleVO respVO = convert2(ruleMap.get(task.getId()));
            if (respVO == null) {
                respVO = new BpmBindTaskAssignRuleVO();
                respVO.setTaskDefinitionKey(task.getId());
            }
            respVO.setTaskDefinitionName(task.getName());
            return respVO;
        });
    }

    BpmBindTaskAssignRuleVO convert2(TreeNodeBindAssignRuleDO t);

    BpmBindTaskAssignRuleRespVO convert(BpmTaskAssignRuleDO bean);

//    TreeNodeBindAssignRuleDO convert(BpmBindTaskAssignRuleCreateReqVO bean);

    TreeNodeBindAssignRuleDO convert(BpmBindTaskAssignRuleRespVO bean);

    TreeNodeBindAssignRuleDO convert(BpmBindTaskAssignRuleVO bean);

    List<TreeNodeBindAssignRuleDO> convertList2(List<BpmBindTaskAssignRuleVO> rules);
}
