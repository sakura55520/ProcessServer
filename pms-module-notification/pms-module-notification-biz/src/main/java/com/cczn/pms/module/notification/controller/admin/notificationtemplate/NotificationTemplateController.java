package com.cczn.pms.module.notification.controller.admin.notificationtemplate;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.excel.core.util.ExcelUtils;
import com.cczn.pms.framework.operatelog.core.annotations.OperateLog;
import com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo.*;
import com.cczn.pms.module.notification.convert.notificationtemplate.NotificationTemplateConvert;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.module.notification.service.notificationtemplate.NotificationTemplateService;
import com.cczn.pms.module.system.api.dict.dto.DictDataRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 通知模版")
@RestController
@RequestMapping("/notification/template")
@Validated
public class NotificationTemplateController {

    @Resource
    private NotificationTemplateService templateService;

    @PostMapping("/create")
    @Operation(summary = "创建通知模版")
    @PreAuthorize("@ss.hasPermission('notification:template:create')")
    public CommonResult<Long> createTemplate(@Valid @RequestBody NotificationTemplateCreateReqVO createReqVO) {
        return success(templateService.createTemplate(createReqVO));
    }

    @PostMapping("/createMessageTest")
    @Operation(summary = "创建通知模版")
    @PreAuthorize("@ss.hasPermission('notification:template:create')")
    public CommonResult<Long> createMessagetTest(@Valid @RequestBody NotificationTemplateCreateTestReqVO createReqVO) {
        return success(templateService.createMessageTest(createReqVO));
    }


    @PutMapping("/update")
    @Operation(summary = "更新通知模版")
    @PreAuthorize("@ss.hasPermission('notification:template:update')")
    public CommonResult<Boolean> updateTemplate(@Valid @RequestBody NotificationTemplateUpdateReqVO updateReqVO) {
        templateService.updateTemplate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除通知模版")
    @Parameter(
            name = "id",
            description = "编号",
            required = true
    )
    @PreAuthorize("@ss.hasPermission('notification:template:delete')")
    public CommonResult<Boolean> deleteTemplate(@RequestParam("id") Long id) {
        templateService.deleteTemplate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得通知模版")
    @Parameter(
            name = "id",
            description = "编号",
            required = true,
            example = "1024"
    )
    @PreAuthorize("@ss.hasPermission('notification:template:query')")
    public CommonResult<NotificationTemplateRespVO> getTemplate(@RequestParam("id") Long id) {
        NotificationTemplateRespVO template = templateService.getTemplate(id);
        return success(template);
    }

    @GetMapping("/notificationKeys")
    @Operation(summary = "获得通知事件渠道列表")
    @PreAuthorize("@ss.hasPermission('notification:template:query')")
    public CommonResult<List<DictDataRespDTO>> getNotificationKeys() {
        List<DictDataRespDTO> keys = templateService.getNotificationKeys();
        return success(keys);
    }

    @GetMapping("/eventKeys")
    @Operation(summary = "获得通知事件渠道列表")
    @PreAuthorize("@ss.hasPermission('notification:template:query')")
    public CommonResult<List<DictDataRespDTO>> getEventKeys() {
        List<DictDataRespDTO> keys = templateService.getEventKeys();
        return success(keys);
    }

    @GetMapping("/channelKeys")
    @Operation(summary = "获得通知事件渠道列表")
    @PreAuthorize("@ss.hasPermission('notification:template:query')")
    public CommonResult<List<DictDataRespDTO>> getChannelKeys() {
        List<DictDataRespDTO> keys = templateService.getChannelKeys();
        return success(keys);
    }


    @GetMapping("/list")
    @Operation(summary = "获得通知模版列表")
    @Parameter(
            name = "ids",
            description = "编号列表",
            required = true,
            example = "1024,2048"
    )
    @PreAuthorize("@ss.hasPermission('notification:template:query')")
    public CommonResult<List<NotificationTemplateRespVO>> getTemplateList(@RequestParam("ids") Collection<Long> ids) {
        List<NotificationTemplateDO> list = templateService.getTemplateList(ids);
        return success(NotificationTemplateConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得通知模版分页")
    @PreAuthorize("@ss.hasPermission('notification:template:query')")
    public CommonResult<PageResult<NotificationTemplateRespVO>> getTemplatePage(@Valid NotificationTemplatePageReqVO pageVO) {
        PageResult<NotificationTemplateDO> pageResult = templateService.getTemplatePage(pageVO);
        return success(NotificationTemplateConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出通知模版 Excel")
    @PreAuthorize("@ss.hasPermission('notification:template:export')")
    @OperateLog(type = EXPORT)
    public void exportTemplateExcel(@Valid NotificationTemplateExportReqVO exportReqVO,
                                    HttpServletResponse response) throws IOException {
        List<NotificationTemplateDO> list = templateService.getTemplateList(exportReqVO);
        // 导出 Excel
        List<NotificationTemplateExcelVO> datas = NotificationTemplateConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "通知模版.xls", "数据", NotificationTemplateExcelVO.class, datas);
    }

}
