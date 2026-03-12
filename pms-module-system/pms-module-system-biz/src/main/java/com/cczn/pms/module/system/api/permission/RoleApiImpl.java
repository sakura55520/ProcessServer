package com.cczn.pms.module.system.api.permission;

import com.cczn.pms.module.system.service.permission.RoleService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import javax.annotation.Resource;

/**
 * 角色 API 实现类
 *
 * PMS
 */
@Service
public class RoleApiImpl implements RoleApi {

    @Resource
    private RoleService roleService;

    @Override
    public void validRoleList(Collection<Long> ids) {
        roleService.validateRoleList(ids);
    }
}
