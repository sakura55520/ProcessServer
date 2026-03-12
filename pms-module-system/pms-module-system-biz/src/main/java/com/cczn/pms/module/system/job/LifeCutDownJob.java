package com.cczn.pms.module.system.job;

import cn.hutool.core.collection.CollUtil;
import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.module.system.dal.dataobject.repairlife.RepairLifeDO;
import com.cczn.pms.module.system.dal.mysql.repairlife.RepairLifeMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * @author hukai
 */
@Component
@Slf4j
public class LifeCutDownJob implements JobHandler {

    @Resource
    private RepairLifeMapper repairLifeMapper;
    @Override
    public String execute(Long jobId, String param) {
        log.info("------------开始减少备件寿命------------");
        List<RepairLifeDO> repairLifeDOS = repairLifeMapper.selectList();
        if (CollUtil.isNotEmpty(repairLifeDOS)){
            for (RepairLifeDO repairLifeDO : repairLifeDOS) {
                if (Objects.isNull(repairLifeDO.getLife())){
                    continue;
                }
                repairLifeDO.setLife(repairLifeDO.getLife() - 1);
            }
            repairLifeMapper.updateBatch(repairLifeDOS);
        }
        log.info("------------完成备件寿命减少------------");
        return null;
    }

}