package com.cczn.pms.module.system.api.permission;

import com.cczn.pms.module.system.api.permission.dto.DeptDataPermissionRespDTO;
import com.cczn.pms.module.system.service.permission.PermissionService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Set;
import javax.annotation.Resource;

/**
 * 权限 API 实现类
 *
 * PMS
 */
@Service
public class PermissionApiImpl implements PermissionApi {

    @Resource
    private PermissionService permissionService;

    @Override
    public Set<Long> getUserRoleIdListByRoleIds(Collection<Long> roleIds) {
        return permissionService.getUserRoleIdListByRoleId(roleIds);
    }

    @Override
    public boolean hasAnyPermissions(Long userId, String... permissions) {
        return permissionService.hasAnyPermissions(userId, permissions);
    }

    @Override
    public boolean hasAnyRoles(Long userId, String... roles) {
        return permissionService.hasAnyRoles(userId, roles);
    }

    @Override
    public DeptDataPermissionRespDTO getDeptDataPermission(Long userId) {
        return permissionService.getDeptDataPermission(userId,true);
    }

}
