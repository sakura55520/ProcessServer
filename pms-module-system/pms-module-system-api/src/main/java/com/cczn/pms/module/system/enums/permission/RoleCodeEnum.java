package com.cczn.pms.module.system.enums.permission;

import com.cczn.pms.framework.common.util.object.ObjectUtils;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Collection;

/**
 * 角色标识枚举
 */
@Getter
@AllArgsConstructor
public enum RoleCodeEnum {

    SUPER_ADMIN("super_admin", "超级管理员"),
    TENANT_ADMIN("tenant_admin", "租户管理员"),
    ;

    /**
     * 角色编码
     */
    private final String code;
    /**
     * 名字
     */
    private final String name;

    public static boolean isSuperAdmin(String code) {
        return ObjectUtils.equalsAny(code, SUPER_ADMIN.getCode());
    }
    public static boolean isSuperAdmin(Collection<String> codes) {
        for (String code : codes) {
            // 如果有角色是超级管理员 直接返回true
            if (ObjectUtils.equalsAny(code, SUPER_ADMIN.getCode())) {
                return true;
            }
        }
        return false;
    }
}
