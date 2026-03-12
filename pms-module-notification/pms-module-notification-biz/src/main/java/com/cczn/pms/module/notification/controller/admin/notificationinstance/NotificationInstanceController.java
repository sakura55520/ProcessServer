package com.cczn.pms.module.notification.controller.admin.notificationinstance;

import com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo.NotificationInstanceUserRelationAckReqVO;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.pojo.CommonResult;
import static com.cczn.pms.framework.common.pojo.CommonResult.success;

import com.cczn.pms.framework.excel.core.util.ExcelUtils;

import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.*;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.*;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.convert.notificationinstance.NotificationInstanceConvert;
import com.cczn.pms.module.notification.service.notificationinstance.NotificationInstanceService;

@Tag(name = "管理后台 - 消息实例")
@RestController
@RequestMapping("/notification/instance")
@Validated
public class NotificationInstanceController {

    @Resource
    private NotificationInstanceService instanceService;

//    @PostMapping("/create")
//    @Operation(summary = "创建消息实例")
//    @PreAuthorize("@ss.hasPermission('notification:instance:create')")
//    public CommonResult<Long> createInstance(@Valid @RequestBody NotificationInstanceCreateReqVO createReqVO) {
//        return success(instanceService.createInstance(createReqVO));
//    }

    @PutMapping("/update")
    @Operation(summary = "更新消息实例")
    @PreAuthorize("@ss.hasPermission('notification:instance:update')")
    public CommonResult<Boolean> updateInstance(@Valid @RequestBody NotificationInstanceUpdateReqVO updateReqVO) {
        instanceService.updateInstance(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除消息实例")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('notification:instance:delete')")
    public CommonResult<Boolean> deleteInstance(@RequestParam("id") Long id) {
        instanceService.deleteInstance(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得消息实例")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('notification:instance:query')")
    public CommonResult<NotificationInstanceRespVO> getInstance(@RequestParam("id") Long id) {
        NotificationInstanceRespVO instance = instanceService.getInstance(id);
        return success(instance);
    }

    @GetMapping("/list")
    @Operation(summary = "获得消息实例列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('notification:instance:query')")
    public CommonResult<List<NotificationInstanceRespVO>> getInstanceList(@RequestParam("ids") Collection<Long> ids) {
        List<NotificationInstanceDO> list = instanceService.getInstanceList(ids);
        return success(NotificationInstanceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得消息实例分页")
    @PreAuthorize("@ss.hasPermission('notification:instance:query')")
    public CommonResult<PageResult<NotificationInstanceRespVO>> getInstancePage(@Valid NotificationInstancePageReqVO pageVO) {
        PageResult<NotificationInstanceRespVO> pageResult = instanceService.getInstancePage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出消息实例 Excel")
    @PreAuthorize("@ss.hasPermission('notification:instance:export')")
    @OperateLog(type = EXPORT)
    public void exportInstanceExcel(@Valid NotificationInstanceExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<NotificationInstanceDO> list = instanceService.getInstanceList(exportReqVO);
        // 导出 Excel
        List<NotificationInstanceExcelVO> datas = NotificationInstanceConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "消息实例.xls", "数据", NotificationInstanceExcelVO.class, datas);
    }

    @PutMapping("/ack")
    @Operation(summary = "更新消息实例的ACK状态，不同于针对消息用户的ack状态")
//    @PreAuthorize("@ss.hasPermission('notification:instance-user-relation:update')")
    public CommonResult<Boolean> ackInstanceRelation(@Valid @RequestBody NotificationInstanceAckReqVO updateReqVO) {
        instanceService.ackInstance(getLoginUserId(), updateReqVO);
        return success(true);
    }
}
