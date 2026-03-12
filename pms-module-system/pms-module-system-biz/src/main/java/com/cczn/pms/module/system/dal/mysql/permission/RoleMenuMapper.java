package com.cczn.pms.module.system.dal.mysql.permission;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.dal.dataobject.permission.MenuDO;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleMenuDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;
import java.util.Set;

@Mapper
public interface RoleMenuMapper extends BaseMapperX<RoleMenuDO> {

    default List<RoleMenuDO> selectListByRoleId(Long roleId) {
        return selectList(RoleMenuDO::getRoleId, roleId);
    }

    default List<RoleMenuDO> selectListByRoleId(Collection<Long> roleIds) {
        return selectList(RoleMenuDO::getRoleId, roleIds);
    }

    default List<RoleMenuDO> selectListByMenuId(Long menuId) {
        return selectList(RoleMenuDO::getMenuId, menuId);
    }

    default void deleteListByRoleIdAndMenuIds(Long roleId, Collection<Long> menuIds) {
        delete(new LambdaQueryWrapper<RoleMenuDO>()
                .eq(RoleMenuDO::getRoleId, roleId)
                .in(RoleMenuDO::getMenuId, menuIds));
    }

    default void deleteListByMenuId(Long menuId) {
        delete(new LambdaQueryWrapper<RoleMenuDO>().eq(RoleMenuDO::getMenuId, menuId));
    }

    default void deleteListByRoleId(Long roleId) {
        delete(new LambdaQueryWrapper<RoleMenuDO>().eq(RoleMenuDO::getRoleId, roleId));
    }

    default RoleMenuDO canUpdateForm(Set<Long> roleIds){
        if (CollUtil.isEmpty(roleIds)){
            return null;
        }
        MPJLambdaWrapper<RoleMenuDO> wrapper = JoinWrappers.lambda(RoleMenuDO.class)
                .select(RoleMenuDO::getId)
                .innerJoin(MenuDO.class, MenuDO::getId, RoleMenuDO::getMenuId)
                .in(RoleMenuDO::getRoleId,roleIds)
                .eq(MenuDO::getPermission,"bpm:instance-form:update").last("limit 1");
        return selectOne(wrapper);
    }
}
