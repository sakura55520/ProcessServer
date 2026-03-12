package com.cczn.pms.module.bpm.service.approval;


import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalRespVO;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;

import java.util.Map;

/**
 * 流程审批 Service 接口
 *
 * @author 管理员
 */
public interface BpmMaintanencePlanApprovalService {


    Object createApproval(BpmMaintanencePlanApprovalCreateReqVO createReqVO);

    PageResult<BpmMaintanencePlanApprovalRespVO> getAppDeviceApprovalMyPage(Long loginUserId, BpmMaintanencePlanApprovalPageReqVO pageVO);

    void updateFormVariable(String processInstanceId, Map<String, Object> processInstanceVariables);

    void updateFinishResult(BpmProcessInstanceResultEvent event);

    PageResult<BpmMaintanencePlanApprovalRespVO> getWebDeviceMaintanenceMyPage(Long loginUserId, BpmMaintanencePlanApprovalPageReqVO pageVO);
}
