package com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo.NotificationInstanceUserRelationAckReqVO;
import com.cczn.pms.module.notification.service.notificationinstanceuserrelation.NotificationInstanceUserRelationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 消息实例 和 接收人 关联")
@RestController
@RequestMapping("/notification/instance-user-relation")
@Validated
public class NotificationInstanceUserRelationController {

    @Resource
    private NotificationInstanceUserRelationService instanceUserRelationService;


    @PutMapping("/ack")
    @Operation(summary = "更新消息实例 和 接收人 的ACK状态")
//    @PreAuthorize("@ss.hasPermission('notification:instance-user-relation:update')")
    public CommonResult<Boolean> ackInstanceRelation(@Valid @RequestBody NotificationInstanceUserRelationAckReqVO updateReqVO) {
        instanceUserRelationService.ackInstanceUserRelation(getLoginUserId(), updateReqVO);
        return success(true);
    }

//    @GetMapping("/mockSend")
//    public CommonResult getInstanceUserRelation1(
//            @RequestParam("id") Long id,
//            @RequestParam("userId") Long userId,
//            @RequestParam("message") String message,
//            @RequestParam("needRing") Boolean needRing,
//            @RequestParam("instanceRelationId") Long instanceRelationId,
//            @RequestParam("taskType") String taskType,
//            @RequestParam("taskTypeDetail") String taskTypeDetail
//    ) {
//        instanceUserRelationService.mock(id, userId, message, needRing, instanceRelationId, taskType,
//                taskTypeDetail);
//        return success("");
//    }
}
