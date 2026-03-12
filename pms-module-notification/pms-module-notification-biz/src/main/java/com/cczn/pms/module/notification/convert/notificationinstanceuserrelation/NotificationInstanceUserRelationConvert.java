package com.cczn.pms.module.notification.convert.notificationinstanceuserrelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo.*;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstanceuserrelation.NotificationInstanceUserRelationDO;

/**
 * 消息实例 和 接收人 关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface NotificationInstanceUserRelationConvert {

    NotificationInstanceUserRelationConvert INSTANCE = Mappers.getMapper(NotificationInstanceUserRelationConvert.class);

    NotificationInstanceUserRelationDO convert(NotificationInstanceUserRelationCreateReqVO bean);

    NotificationInstanceUserRelationDO convert(NotificationInstanceUserRelationUpdateReqVO bean);

    NotificationInstanceUserRelationRespVO convert(NotificationInstanceUserRelationDO bean);

    List<NotificationInstanceUserRelationRespVO> convertList(List<NotificationInstanceUserRelationDO> list);

    PageResult<NotificationInstanceUserRelationRespVO> convertPage(PageResult<NotificationInstanceUserRelationDO> page);

    List<NotificationInstanceUserRelationExcelVO> convertList02(List<NotificationInstanceUserRelationDO> list);

}
