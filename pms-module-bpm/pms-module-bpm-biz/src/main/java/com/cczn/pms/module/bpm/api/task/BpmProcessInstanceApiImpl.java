package com.cczn.pms.module.bpm.api.task;

import com.cczn.pms.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.cczn.pms.module.bpm.service.task.BpmProcessInstanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * Flowable 流程实例 Api 实现类
 * <p>
 * PMS
 *
 * @author jason
 */
@Service
@Validated
public class BpmProcessInstanceApiImpl implements BpmProcessInstanceApi {

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createProcessInstance(Long userId, Long treeNodeBindId, Long processTreeId,
                                        @Valid BpmProcessInstanceCreateReqDTO reqDTO) {
        return processInstanceService.createProcessInstance(userId, treeNodeBindId, processTreeId,
                reqDTO);
    }
}
