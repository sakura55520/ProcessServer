package com.cczn.pms.module.bpm.job;

import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.framework.tenant.core.context.TenantContextHolder;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.BpmDeviceCheckCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelRespVO;
import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.TreeNodeBindExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.TreeNodeBindModuleRelationExportReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebind.TreeNodeBindMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindmodulerelation.TreeNodeBindModuleRelationMapper;
import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
import com.cczn.pms.module.bpm.service.definition.BpmModelServiceImpl;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.service.eqp.EqpService;
import lombok.extern.slf4j.Slf4j;
import org.flowable.common.engine.impl.identity.Authentication;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Resource;

/**
 * @author qiukeren
 */
@Component
@Slf4j
public class BpmCheckJob implements JobHandler {
    public static final String PROCESS_KEY = "process_check_type";

    @Resource
    private BpmDeviceCheckMapper bpmDeviceCheckMapper;

    @Resource
    private BpmProcessTreeMapper bpmProcessTreeMapper;

    @Resource
    private EqpService eqpService;


    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private BpmDeviceCheckService bpmDeviceCheckService;

    @Resource
    private BpmModelServiceImpl bpmModelService;

    @Resource
    private TreeNodeBindMapper treeNodeBindMapper;

    @Resource
    private TreeNodeBindModuleRelationMapper treeNodeBindModuleRelationMapper;

//    @Resource
//    private BpmModelModuleRelationMapper bpmModelModuleRelationMapper;

    @Override
    public String execute(Long jobId, String param) {
        StringBuilder builder = new StringBuilder();
        builder.append("当前定时任务，jobId").append(jobId).append("\n");
        log.info("当前定时任务jobId:{}", jobId);
        TenantContextHolder.setTenantId(1L);
        Authentication.setAuthenticatedUserId(String.valueOf(1L));
        int processInstanceTotal = 0;
        List<TreeNodeBindDO> treeNodeBindDOS =
                treeNodeBindMapper.selectList(new TreeNodeBindExportReqVO().setQuartzId(jobId));

        for (TreeNodeBindDO model : treeNodeBindDOS) {
            // 流程存在定时任务id && id相同
            if (Objects.nonNull(model.getQuartzId()) && Objects.equals(jobId, model.getQuartzId())) {
                processInstanceTotal++;
                builder.append(model.getModelId()).append("\n");
                log.info("jobId:{}——流程标识：{}，执行", jobId, model.getModelId());
//                String flowKey = model.getKey();
                Long processTreeId = model.getProcessTreeId();
                // 根据id获取流程所属树分组
                BpmProcessTreeDO treeDO = bpmProcessTreeMapper.selectOne(BpmProcessTreeDO::getId, processTreeId);
                if (Objects.isNull(treeDO)) {
                    continue;
                }

                BpmModelRespVO bpmModel = bpmModelService.getModel(model.getModelId());
                String flowKey = bpmModel.getKey();

                // 查询该流程下的设备 执行生成工单操作
                TreeNodeBindModuleRelationExportReqVO relationDO = new TreeNodeBindModuleRelationExportReqVO();
                relationDO.setTreeNodeBindId(model.getId());
                List<TreeNodeBindModuleRelationDO> eqps =
                        treeNodeBindModuleRelationMapper.selectList(relationDO);

                AtomicInteger eqpTotal = new AtomicInteger();
                eqps.forEach(eqp -> {
                    eqpTotal.getAndIncrement();
                    BpmDeviceCheckCreateReqVO create =
                            new BpmDeviceCheckCreateReqVO();
                    builder.append("流程标识：").append(model.getModelId()).append(",设备：").append(eqp.getEqpName()).append("执行").append("\n");
                    log.info("流程标识：{}，设备：{}执行", model.getModelId(), eqp.getEqpName());
                    create.setTreeNodeBindId(model.getId())
                            .setCheckType(0)
                            .setEqpIds(Collections.singletonList(eqp.getEqpId()))
                            .setUserId(1L)
                            .setFormData("{}")
                            .setFlowKey(flowKey)
                            .setType(treeDO.getDictValue())
                            .setProcessTreeId(processTreeId)
                    ;
                    try {
                        bpmDeviceCheckService.createDeviceCheck(1L, create);
                        Thread.sleep(50);
                    } catch (Exception e) {
                        log.error("{} 创建 {} 点检单异常", eqp.getEqpName(), flowKey, e);
                        builder.append(eqp.getEqpName()).append(" 创建").append(flowKey).append(" 点检单异常").append("\n");
                        try {
                            log.info("{} 重试创建 {} 点检单", eqp.getEqpName(), flowKey);
                            builder.append(eqp.getEqpName()).append(" 重试创建").append(flowKey).append(" 点检单").append("\n");
                            Thread.sleep(150);
                            bpmDeviceCheckService.createDeviceCheck(1L, create);
                            Thread.sleep(150);
                            builder.append(eqp.getEqpName()).append(" 重试创建").append(flowKey).append(" 点检单成功").append("\n");
                        } catch (Exception redoE) {
                            log.error("{} 重试创建 {} 点检单异常", eqp.getEqpName(), flowKey);
                            builder.append(eqp.getEqpName()).append(" 重试创建").append(flowKey).append(" 点检单异常").append("\n");
                        }
                    }
                });
                log.info("{流程标识：{}，共{}台设备执行", model.getModelId(), eqpTotal);
                builder.append("流程标识：").append(model.getModelId()).append(",共").append(eqpTotal).append(
                        "台设备执行").append("\n");
            }
        }
        log.info("定时任务jobId:{}，共{}个流程执行", jobId, processInstanceTotal);
        builder.append("定时任务jobId:").append(jobId).append(",共").append(processInstanceTotal).append("个流程执行").append("\n");
        return builder.toString();
    }
}