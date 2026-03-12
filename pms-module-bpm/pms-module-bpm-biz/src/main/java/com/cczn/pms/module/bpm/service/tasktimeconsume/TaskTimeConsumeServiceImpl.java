package com.cczn.pms.module.bpm.service.tasktimeconsume;

import com.cczn.pms.module.bpm.dal.mysql.tasktimeconsume.TaskTimeConsumeMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

/**
 * 报表——任务时间消耗 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class TaskTimeConsumeServiceImpl implements TaskTimeConsumeService {

    @Resource
    private TaskTimeConsumeMapper taskTimeConsumeMapper;


}
