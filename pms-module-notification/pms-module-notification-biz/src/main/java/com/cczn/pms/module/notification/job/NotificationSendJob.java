package com.cczn.pms.module.notification.job;

import cn.hutool.json.JSONUtil;
import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.framework.tenant.core.job.TenantJob;
import com.cczn.pms.module.notification.service.notificationutil.NotificationUtilService;
import com.cczn.pms.module.system.api.user.dto.AdminUserFullInfoRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;


@Component
@Slf4j
public class NotificationSendJob implements JobHandler {
    @Resource
    private NotificationUtilService notificationUtilService;

    @Override
    @TenantJob
    public String execute(Long jobId, String param) throws Exception {
        return notificationUtilService.scanUnsend();
    }

    public static void main(String[] args) {
        JSONUtil.toJsonStr(new AdminUserFullInfoRespDTO());
    }
}
