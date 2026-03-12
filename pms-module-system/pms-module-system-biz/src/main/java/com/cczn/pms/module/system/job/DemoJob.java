package com.cczn.pms.module.system.job;

import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.framework.tenant.core.job.TenantJob;
import org.springframework.stereotype.Component;

@Component
public class DemoJob implements JobHandler {

    @Override
    @TenantJob // 标记多租户
    public String execute(Long jobId, String param) {
        String res = "参数" + param;
        return res;
    }

}
