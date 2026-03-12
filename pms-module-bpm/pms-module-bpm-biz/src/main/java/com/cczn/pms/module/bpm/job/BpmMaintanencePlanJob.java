package com.cczn.pms.module.bpm.job;

import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.framework.tenant.core.job.TenantJob;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.MaintanencePlanStartReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplan.MaintanencePlanMapper;
import com.cczn.pms.module.bpm.service.maintanenceplan.MaintanencePlanService;
import lombok.extern.slf4j.Slf4j;
import org.flowable.common.engine.impl.identity.Authentication;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import javax.annotation.Resource;

/**
 * @author qiukeren
 */
@Component
@Slf4j
public class BpmMaintanencePlanJob implements JobHandler {
    @Resource
    private MaintanencePlanService maintanencePlanService;

    @Resource
    private MaintanencePlanMapper maintanencePlanMapper;

    @Override
    @TenantJob
    public String execute(Long jobId, String param) {
        Authentication.setAuthenticatedUserId(String.valueOf(1L));

        StringBuffer res = new StringBuffer();

        List<MaintanencePlanDO> plans = maintanencePlanMapper.selectToStart(LocalDateTime.now());

        plans.forEach(plan -> {
            if (plan.getScheduleTime() == null) {
                return;
            }
            if (plan.getScheduleTime().isBefore(LocalDateTime.now())) {
                MaintanencePlanStartReqVO c = new MaintanencePlanStartReqVO();
                c.setId(plan.getId());
                try {
                    maintanencePlanService.startMaintanence(1L, c);
                } catch (Exception e) {
                    res.append(e.getMessage()).append("\n");
                }
            }
        });
        return res.toString();
    }
}