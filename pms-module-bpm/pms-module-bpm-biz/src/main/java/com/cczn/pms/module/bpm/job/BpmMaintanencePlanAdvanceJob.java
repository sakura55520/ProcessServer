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
public class BpmMaintanencePlanAdvanceJob implements JobHandler {
    @Resource
    private MaintanencePlanService maintanencePlanService;

    @Resource
    private MaintanencePlanMapper maintanencePlanMapper;

    @Override
    @TenantJob
    public String execute(Long jobId, String param) {
        log.info("-----------------开始提前三天保养定时任务执行------------");
        Authentication.setAuthenticatedUserId(String.valueOf(1L));

        Long secondsBefore = Long.parseLong(param);

        StringBuffer res = new StringBuffer();

        LocalDateTime dateTime = LocalDateTime.now().plusSeconds(secondsBefore);

        // 获取到的都是要开始保养的
        List<MaintanencePlanDO> plans = maintanencePlanMapper.selectToStart(dateTime);
        log.info("获取到{}前要执行的计划数量：{}",dateTime,plans.size());
        plans.forEach(plan -> {
            if (plan.getScheduleTime() == null) {
                log.info("保养类型：{}，保养设备：{}，排期时间为空",plan.getType(),plan.getEqpName());
                return;
            }
            MaintanencePlanStartReqVO c = new MaintanencePlanStartReqVO();
            c.setId(plan.getId());
            try {
                maintanencePlanService.startMaintanence(1L, c);
                log.info("保养类型：{}，保养设备：{}，排期时间：{}，计划开始",plan.getType(),plan.getEqpName(),plan.getScheduleTime());
            } catch (Exception e) {
                res.append(e.getMessage()).append("\n");
                log.error("保养类型：{}，保养设备：{}，排期时间：{}，计划开始报错",plan.getType(),plan.getEqpName(),plan.getScheduleTime(),e);
            }
        });
        return res.toString();
    }
}