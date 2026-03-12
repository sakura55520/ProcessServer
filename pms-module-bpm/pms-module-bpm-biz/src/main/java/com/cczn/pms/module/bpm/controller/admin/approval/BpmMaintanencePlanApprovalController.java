package com.cczn.pms.module.bpm.controller.admin.approval;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalRespVO;
import com.cczn.pms.module.bpm.service.approval.BpmMaintanencePlanApprovalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 流程审批")
@RestController
@RequestMapping("/bpm/approval")
@Validated
public class BpmMaintanencePlanApprovalController {

    @Resource
    private BpmMaintanencePlanApprovalService bpmMaintanencePlanApprovalService;

    @GetMapping("/app-my-page")
    @Operation(summary = "App保养计划审批列表")
//    @PreAuthorize("@ss.hasPermission('bpm:maintanence-approval:query')")
    public CommonResult<PageResult<BpmMaintanencePlanApprovalRespVO>> getAppDeviceMaintanenceMyPage(@Valid BpmMaintanencePlanApprovalPageReqVO pageVO) {
        PageResult<BpmMaintanencePlanApprovalRespVO> pageResult =
                bpmMaintanencePlanApprovalService.getAppDeviceApprovalMyPage(getLoginUserId(), pageVO);
        return success(pageResult);
    }


    @GetMapping("/web-my-page")
    @Operation(summary = "web保养计划审批列表")
//    @PreAuthorize("@ss.hasPermission('bpm:maintanence-approval:query')")
    public CommonResult<PageResult<BpmMaintanencePlanApprovalRespVO>> getWebDeviceMaintanenceMyPage(@Valid BpmMaintanencePlanApprovalPageReqVO pageVO) {
        PageResult<BpmMaintanencePlanApprovalRespVO> pageResult =
                bpmMaintanencePlanApprovalService.getWebDeviceMaintanenceMyPage(getLoginUserId(), pageVO);
        return success(pageResult);
    }

}
