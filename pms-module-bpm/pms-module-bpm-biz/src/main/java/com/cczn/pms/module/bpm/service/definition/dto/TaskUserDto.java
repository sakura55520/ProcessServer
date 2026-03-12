package com.cczn.pms.module.bpm.service.definition.dto;

import com.cczn.pms.module.bpm.controller.admin.definition.vo.rule.BpmBindTaskAssignRuleRespVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.rule.BpmBindTaskAssignRuleVO;
import lombok.Data;

import java.util.Set;

/**
 * @author qiukeren
 */
@Data
public class TaskUserDto {
    private BpmBindTaskAssignRuleVO rule;
    private Set<Long> userIds;
}
