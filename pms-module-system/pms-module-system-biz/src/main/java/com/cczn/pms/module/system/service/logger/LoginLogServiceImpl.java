package com.cczn.pms.module.system.service.logger;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.api.logger.dto.LoginLogCreateReqDTO;
import com.cczn.pms.module.system.controller.admin.logger.vo.loginlog.LoginLogExportReqVO;
import com.cczn.pms.module.system.controller.admin.logger.vo.loginlog.LoginLogPageReqVO;
import com.cczn.pms.module.system.convert.logger.LoginLogConvert;
import com.cczn.pms.module.system.dal.dataobject.logger.LoginLogDO;
import com.cczn.pms.module.system.dal.mysql.logger.LoginLogMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import javax.annotation.Resource;

/**
 * 登录日志 Service 实现
 */
@Service
@Validated
public class LoginLogServiceImpl implements LoginLogService {

    @Resource
    private LoginLogMapper loginLogMapper;

    @Override
    public PageResult<LoginLogDO> getLoginLogPage(LoginLogPageReqVO reqVO) {
        return loginLogMapper.selectPage(reqVO);
    }

    @Override
    public List<LoginLogDO> getLoginLogList(LoginLogExportReqVO reqVO) {
        return loginLogMapper.selectList(reqVO);
    }

    @Override
    public void createLoginLog(LoginLogCreateReqDTO reqDTO) {
        LoginLogDO loginLog = LoginLogConvert.INSTANCE.convert(reqDTO);
        loginLogMapper.insert(loginLog);
    }

}
