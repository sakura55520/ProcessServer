package com.cczn.pms.module.system.api.user;

import java.util.Set;

public interface CalculateUserApi {
    Set<Long> calculateTaskCandidateUsersByRole(Set<Long> roleIds);

    Set<Long> calculateTaskCandidateUsersByDeptMember(Set<Long> deptIds);

    Set<Long> calculateTaskCandidateUsersByDeptLeader(Set<Long> deptIds);

    Set<Long> calculateTaskCandidateUsersByPost(Set<Long> postIds);

    Set<Long> calculateTaskCandidateUsersByUser(Set<Long> userIds);
}
