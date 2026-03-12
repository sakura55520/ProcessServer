package com.cczn.pms.module.notification.service.notificationtemplate;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo.*;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.api.dict.dto.DictDataRespDTO;

/**
 * 通知模版 Service 接口
 *
 * @author 管理员
 */
public interface NotificationTemplateService {

    /**
     * 创建通知模版
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTemplate(@Valid NotificationTemplateCreateReqVO createReqVO);

    /**
     * 更新通知模版
     *
     * @param updateReqVO 更新信息
     */
    void updateTemplate(@Valid NotificationTemplateUpdateReqVO updateReqVO);

    /**
     * 删除通知模版
     *
     * @param id 编号
     */
    void deleteTemplate(Long id);

    /**
     * 获得通知模版
     *
     * @param id 编号
     * @return 通知模版
     */
    NotificationTemplateRespVO getTemplate(Long id);

    /**
     * 获得通知模版列表
     *
     * @param ids 编号
     * @return 通知模版列表
     */
    List<NotificationTemplateDO> getTemplateList(Collection<Long> ids);

    /**
     * 获得通知模版分页
     *
     * @param pageReqVO 分页查询
     * @return 通知模版分页
     */
    PageResult<NotificationTemplateDO> getTemplatePage(NotificationTemplatePageReqVO pageReqVO);

    /**
     * 获得通知模版列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 通知模版列表
     */
    List<NotificationTemplateDO> getTemplateList(NotificationTemplateExportReqVO exportReqVO);

    List<DictDataRespDTO> getNotificationKeys();

    List<DictDataRespDTO> getChannelKeys();

    List<DictDataRespDTO> getEventKeys();

    Long createMessageTest(NotificationTemplateCreateTestReqVO createReqVO);
}
