//package com.cczn.pms.module.bpm.job;
//
//import cn.hutool.core.convert.Convert;
//import com.cczn.pms.framework.quartz.core.handler.JobHandler;
//import com.cczn.pms.framework.tenant.core.context.TenantContextHolder;
//import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.BpmDeviceCheckCreateReqVO;
//import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationExportReqVO;
//import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageItemRespVO;
//import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageReqVO;
//import com.cczn.pms.module.bpm.dal.dataobject.bpmmodelmodulerelation.BpmModelModuleRelationDO;
//import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
//import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
//import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
//import com.cczn.pms.module.bpm.service.bpmdevicecheck.BpmDeviceCheckService;
//import com.cczn.pms.module.bpm.service.definition.BpmModelServiceImpl;
//import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
//import com.cczn.pms.module.system.service.eqp.EqpService;
//import lombok.extern.slf4j.Slf4j;
//import org.flowable.common.engine.impl.identity.Authentication;
//import org.springframework.stereotype.Component;
//
//import java.util.Collections;
//import java.util.List;
//import java.util.Objects;
//import java.util.concurrent.atomic.AtomicInteger;
//import javax.annotation.Resource;
//
///**
// * @author qiukeren
// */
//@Component
//@Slf4j
//public class BpmCheckJobBak implements JobHandler {
//    public static final String PROCESS_KEY = "process_check_type";
//
//    @Resource
//    private BpmDeviceCheckMapper bpmDeviceCheckMapper;
//
//    @Resource
//    private BpmProcessTreeMapper bpmProcessTreeMapper;
//
//    @Resource
//    private EqpService eqpService;
//
//    @Resource
//    private EqpMapper eqpMapper;
//
//    @Resource
//    private BpmDeviceCheckService bpmDeviceCheckService;
//
//    @Resource
//    private BpmModelServiceImpl bpmModelService;
//
//    @Resource
//    private BpmModelModuleRelationMapper bpmModelModuleRelationMapper;
//
//    @Override
//    public String execute(Long jobId, String param) {
//        StringBuilder builder = new StringBuilder();
//        builder.append("当前定时任务，jobId").append(jobId).append("\n");
//        log.info("当前定时任务jobId:{}",jobId);
//        TenantContextHolder.setTenantId(1L);
//        Authentication.setAuthenticatedUserId(String.valueOf(1L));
//        BpmModelPageReqVO reqVO = new BpmModelPageReqVO();
//        reqVO.setPageNo(1);
//        reqVO.setPageSize(Integer.MAX_VALUE);
//        int processInstanceTotal = 0;
//        // 获取所有流程
//        List<BpmModelPageItemRespVO> processes = bpmModelService.getModelPage(reqVO).getList();
//        for (BpmModelPageItemRespVO processInstance : processes) {
//            // 流程存在定时任务id && id相同
//            if (Objects.nonNull(processInstance.getQuartzId()) && Objects.equals(jobId, processInstance.getQuartzId())) {
//                processInstanceTotal++;
//                builder.append(processInstance.getKey()).append("\n");
//                log.info("jobId:{}——流程标识：{}，执行",jobId, processInstance.getKey());
//                String flowKey = processInstance.getKey();
//                Long processTreeId = Convert.toLong(processInstance.getCategory());
//                // 根据id获取流程所属树分组
//                BpmProcessTreeDO treeDO = bpmProcessTreeMapper.selectOne(BpmProcessTreeDO::getId, processTreeId);
//                if (Objects.isNull(treeDO)) {
//                    continue;
//                }
//                // 查询该流程下的设备 执行生成工单操作
//                BpmModelModuleRelationExportReqVO relationDO = new BpmModelModuleRelationExportReqVO();
//                relationDO.setFlowKey(flowKey);
//                List<BpmModelModuleRelationDO> eqps = bpmModelModuleRelationMapper.selectList(relationDO);
//                AtomicInteger eqpTotal = new AtomicInteger();
//                eqps.forEach(eqp -> {
//                    eqpTotal.getAndIncrement();
//                    BpmDeviceCheckCreateReqVO create =
//                            new BpmDeviceCheckCreateReqVO();
//                    builder.append("流程标识：").append(processInstance.getKey()).append(",设备：").append(eqp.getEqpName()).append("执行").append("\n");
//                    log.info("流程标识：{}，设备：{}执行",processInstance.getKey(),eqp.getEqpName());
//                    create.setCheckType(0)
//                            .setEqpIds(Collections.singletonList(eqp.getEqpId()))
//                            .setUserId(1L)
//                            .setFormData("{}")
//                            .setFlowKey(flowKey)
//                            .setType(treeDO.getDictValue())
//                            .setProcessTreeId(processTreeId);
//                    try {
//                        bpmDeviceCheckService.createDeviceCheck(1L, create);
//                        Thread.sleep(50);
//                    } catch (Exception e) {
//                        log.error("{} 创建 {} 点检单异常", eqp.getEqpName(), flowKey, e);
//                        builder.append(eqp.getEqpName()).append(" 创建").append(flowKey).append(" 点检单异常").append("\n");
//                        try{
//                            log.info("{} 重试创建 {} 点检单", eqp.getEqpName(), flowKey);
//                            builder.append(eqp.getEqpName()).append(" 重试创建").append(flowKey).append(" 点检单").append("\n");
//                            Thread.sleep(150);
//                            bpmDeviceCheckService.createDeviceCheck(1L, create);
//                            Thread.sleep(150);
//                            builder.append(eqp.getEqpName()).append(" 重试创建").append(flowKey).append(" 点检单成功").append("\n");
//                        }catch (Exception redoE){
//                            log.error("{} 重试创建 {} 点检单异常", eqp.getEqpName(), flowKey);
//                            builder.append(eqp.getEqpName()).append(" 重试创建").append(flowKey).append(" 点检单异常").append("\n");
//                        }
//                    }
//                });
//                log.info("{流程标识：{}，共{}台设备执行",processInstance.getKey(),eqpTotal);
//                builder.append("流程标识：").append(processInstance.getKey()).append(",共").append(eqpTotal).append("台设备执行").append("\n");
//            }
//        }
//        log.info("定时任务jobId:{}，共{}个流程执行", jobId,processInstanceTotal);
//        builder.append("定时任务jobId:").append(jobId).append(",共").append(processInstanceTotal).append("个流程执行").append("\n");
//        return builder.toString();
//    }
//}