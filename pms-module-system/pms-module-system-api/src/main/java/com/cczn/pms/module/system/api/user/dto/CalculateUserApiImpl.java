package com.cczn.pms.module.system.api.user.dto;


import com.cczn.pms.module.system.api.dept.DeptApi;
import com.cczn.pms.module.system.api.dept.PostApi;
import com.cczn.pms.module.system.api.dept.dto.DeptRespDTO;
import com.cczn.pms.module.system.api.dict.DictDataApi;
import com.cczn.pms.module.system.api.permission.PermissionApi;
import com.cczn.pms.module.system.api.permission.RoleApi;
import com.cczn.pms.module.system.api.user.AdminUserApi;
import com.cczn.pms.module.system.api.user.CalculateUserApi;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.collection.CollectionUtils.convertSet;

@Service
public class CalculateUserApiImpl implements CalculateUserApi {

    @Resource
    private RoleApi roleApi;
    @Resource
    private DeptApi deptApi;
    @Resource
    private PostApi postApi;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private PermissionApi permissionApi;
    @Override
    public Set<Long> calculateTaskCandidateUsersByRole(Set<Long> roleIds) {
        return permissionApi.getUserRoleIdListByRoleIds(roleIds);
    }

    @Override
    public Set<Long> calculateTaskCandidateUsersByDeptMember(Set<Long> deptIds) {
        List<AdminUserRespDTO> users = adminUserApi.getUserListByDeptIds(deptIds);
        return convertSet(users, AdminUserRespDTO::getId);
    }

    @Override
    public Set<Long> calculateTaskCandidateUsersByDeptLeader(Set<Long> deptIds) {
        List<DeptRespDTO> depts = deptApi.getDeptList(deptIds);
        return convertSet(depts, DeptRespDTO::getLeaderUserId);
    }

    @Override
    public Set<Long> calculateTaskCandidateUsersByPost(Set<Long> postIds) {
        List<AdminUserRespDTO> users = adminUserApi.getUserListByPostIds(postIds);
        return convertSet(users, AdminUserRespDTO::getId);
    }

    @Override
    public Set<Long> calculateTaskCandidateUsersByUser(Set<Long> userIds) {
        return userIds;
    }
}
