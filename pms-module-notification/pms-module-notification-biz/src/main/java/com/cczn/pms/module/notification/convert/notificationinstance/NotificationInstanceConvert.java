package com.cczn.pms.module.notification.convert.notificationinstance;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.module.notification.enums.InstanceAckStatusWrapper;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.*;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;

/**
 * 消息实例 Convert
 *
 * @author 管理员
 */
@Mapper
public interface NotificationInstanceConvert {

    NotificationInstanceConvert INSTANCE = Mappers.getMapper(NotificationInstanceConvert.class);

    NotificationInstanceDO convert(NotificationInstanceCreateReqVO bean);

    NotificationInstanceDO convert(NotificationInstanceUpdateReqVO bean);

    NotificationInstanceRespVO convert(NotificationInstanceDO bean);

    List<NotificationInstanceRespVO> convertList(List<NotificationInstanceDO> list);

    PageResult<NotificationInstanceRespVO> convertPage(PageResult<NotificationInstanceDO> page);

    List<NotificationInstanceExcelVO> convertList02(List<NotificationInstanceDO> list);

    default NotificationInstanceDO convert(NotificationTemplateDO templateDO,
                                           Map<String, Object> params) {
        NotificationInstanceDO notificationInstanceDO = new NotificationInstanceDO();
        notificationInstanceDO.setEventName(templateDO.getEventName());
        notificationInstanceDO.setEventKey(templateDO.getEventKey());
        notificationInstanceDO.setTemplateId(templateDO.getId());
        notificationInstanceDO.setTemplateContent(templateDO.getTemplate());
        notificationInstanceDO.setTemplateParams(JsonUtils.toJsonString(params));
        notificationInstanceDO.setAckStatus(InstanceAckStatusWrapper.NOT_READ.getId());
        return notificationInstanceDO;
    }

}
