package com.cczn.pms.module.system.api.user;

import com.cczn.pms.module.system.api.user.dto.AdminUserFullInfoRespDTO;
import com.cczn.pms.module.system.api.user.dto.AdminUserRespDTO;
import com.cczn.pms.module.system.convert.user.UserConvert;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.service.user.AdminUserService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import javax.annotation.Resource;

/**
 * Admin 用户 API 实现类
 *
 * PMS
 */
@Service
public class AdminUserApiImpl implements AdminUserApi {

    @Resource
    private AdminUserService userService;

    @Override
    public AdminUserRespDTO getUser(Long id) {
        AdminUserDO user = userService.getUser(id);
        return UserConvert.INSTANCE.convert4(user);
    }

    @Override
    public AdminUserFullInfoRespDTO getUserFullInfo(Long id) {
        AdminUserDO user = userService.getUser(id);
        return UserConvert.INSTANCE.convert5(user);
    }

    @Override
    public List<AdminUserRespDTO> getUserList(Collection<Long> ids) {
        List<AdminUserDO> users = userService.getUserList(ids);
        return UserConvert.INSTANCE.convertList4(users);
    }

    @Override
    public List<AdminUserRespDTO> getUserListByDeptIds(Collection<Long> deptIds) {
        List<AdminUserDO> users = userService.getUserListByDeptIds(deptIds);
        return UserConvert.INSTANCE.convertList4(users);
    }

    @Override
    public List<AdminUserRespDTO> getUserListByPostIds(Collection<Long> postIds) {
        List<AdminUserDO> users = userService.getUserListByPostIds(postIds);
        return UserConvert.INSTANCE.convertList4(users);
    }

    @Override
    public void validateUserList(Collection<Long> ids) {
        userService.validateUserList(ids);
    }

}
