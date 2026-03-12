package com.cczn.pms.module.notification.convert.notificationtemplate;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo.*;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;

/**
 * 通知模版 Convert
 *
 * @author 管理员
 */
@Mapper
public interface NotificationTemplateConvert {

    NotificationTemplateConvert INSTANCE = Mappers.getMapper(NotificationTemplateConvert.class);

    NotificationTemplateDO convert(NotificationTemplateCreateReqVO bean);

    NotificationTemplateDO convert(NotificationTemplateUpdateReqVO bean);

    NotificationTemplateRespVO convert(NotificationTemplateDO bean);

    List<NotificationTemplateRespVO> convertList(List<NotificationTemplateDO> list);

    PageResult<NotificationTemplateRespVO> convertPage(PageResult<NotificationTemplateDO> page);

    List<NotificationTemplateExcelVO> convertList02(List<NotificationTemplateDO> list);

}
