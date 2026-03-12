//package com.cczn.pms.module.bpm.job;
//
//import cn.hutool.core.convert.Convert;
//import com.cczn.pms.framework.quartz.core.handler.JobHandler;
//import com.cczn.pms.framework.tenant.core.aop.TenantIgnore;
//import com.cczn.pms.framework.tenant.core.context.TenantContextHolder;
//import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo.BpmDeviceMaintanenceCreateReqVO;
//import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationExportReqVO;
//import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageItemRespVO;
//import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageReqVO;
//import com.cczn.pms.module.bpm.dal.dataobject.bpmmodelmodulerelation.BpmModelModuleRelationDO;
//import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
//import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence.BpmDeviceMaintanenceMapper;
//import com.cczn.pms.module.bpm.dal.mysql.bpmmodelmodulerelation.BpmModelModuleRelationMapper;
//import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
//import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceService;
//import com.cczn.pms.module.bpm.service.definition.BpmModelServiceImpl;
//import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
//import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
//import com.cczn.pms.module.system.service.eqp.EqpService;
//import lombok.extern.slf4j.Slf4j;
//import org.flowable.common.engine.impl.identity.Authentication;
//import org.flowable.engine.repository.Model;
//import org.springframework.stereotype.Component;
//
//import java.util.Collections;
//import java.util.List;
//import java.util.Objects;
//import javax.annotation.Resource;
//
//import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
//import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.PROCESS_NOT_EXISTS;
//import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.PROCESS_TREE_NOT_EXISTS;
//
///**
// * @author qiukeren
// */
//@Component
//@Slf4j
//public class BpmMaintanenceJob implements JobHandler {
//    public static final String PROCESS_KEY = "process_maintanence_type";
//
//    @Resource
//    private BpmDeviceMaintanenceMapper bpmDeviceMaintanenceMapper;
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
//    private BpmDeviceMaintanenceService bpmDeviceMaintanenceService;
//
//    @Resource
//    private BpmModelServiceImpl bpmModelService;
//
//    @Resource
//    private BpmModelModuleRelationMapper bpmModelModuleRelationMapper;
//
//    @Override
//    public String execute(Long jobId) {
//        TenantContextHolder.setTenantId(1L);
//        Authentication.setAuthenticatedUserId(String.valueOf(1L));
//        BpmModelPageReqVO reqVO = new BpmModelPageReqVO();
//        reqVO.setPageNo(1);
//        reqVO.setPageSize(Integer.MAX_VALUE);
//        // 获取所有流程
//        List<BpmModelPageItemRespVO> processes = bpmModelService.getModelPage(reqVO).getList();
//        for (BpmModelPageItemRespVO processInstance : processes) {
//            // 流程存在定时任务id && id相同
//            if (Objects.nonNull(processInstance.getQuartzId()) && Objects.equals(jobId,processInstance.getQuartzId())){
//                String flowKey = processInstance.getKey();
//                // 查询该流程下的设备 执行生成工单操作
//                BpmModelModuleRelationExportReqVO relationDO = new BpmModelModuleRelationExportReqVO();
//                relationDO.setFlowKey(flowKey);
//                List<BpmModelModuleRelationDO> eqps = bpmModelModuleRelationMapper.selectList(relationDO);
//                eqps.forEach(eqp -> {
//                    try {
//                        BpmDeviceMaintanenceCreateReqVO create =
//                                new BpmDeviceMaintanenceCreateReqVO();
//                        create.setEqpIds(Collections.singletonList(eqp.getEqpId()))
//                                .setUserId(1L)
//                                .setFormData("{}")
//                                .setFlowKey(flowKey)
//                                .setProcessTreeId(Convert.toLong(processInstance.getCategory()));
//                        bpmDeviceMaintanenceService.createDeviceMaintanence(1L, create);
//                    } catch (Exception e) {
//                        log.error("{}创建 {} 维修单异常", eqp.getEqpName(), flowKey, e);
//                    }
//                });
//            }
//        }
//        return "";
//    }
//}