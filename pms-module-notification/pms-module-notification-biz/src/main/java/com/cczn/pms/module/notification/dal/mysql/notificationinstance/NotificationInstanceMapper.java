package com.cczn.pms.module.notification.dal.mysql.notificationinstance;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.NotificationInstanceExportReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.NotificationInstancePageReqVO;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 消息实例 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface NotificationInstanceMapper extends BaseMapperX<NotificationInstanceDO> {

    default PageResult<NotificationInstanceDO> selectPage(NotificationInstancePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<NotificationInstanceDO>()
                .likeIfPresent(NotificationInstanceDO::getEventName, reqVO.getEventName())
                .eqIfPresent(NotificationInstanceDO::getEventKey, reqVO.getEventKey())
                .eqIfPresent(NotificationInstanceDO::getTemplateId, reqVO.getTemplateId())
                .eqIfPresent(NotificationInstanceDO::getTemplateParams, reqVO.getTemplateParams())
                .eqIfPresent(NotificationInstanceDO::getAckStatus, reqVO.getAckStatus())
                .betweenIfPresent(NotificationInstanceDO::getAckTime, reqVO.getAckTime())
                .betweenIfPresent(NotificationInstanceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(NotificationInstanceDO::getTemplateRendered, reqVO.getTemplateRendered())
                .eqIfPresent(NotificationInstanceDO::getTemplateContent, reqVO.getTemplateContent())
                .eqIfPresent(NotificationInstanceDO::getAckUserId, reqVO.getAckUserId())
                .orderByDesc(NotificationInstanceDO::getId));
    }

    default List<NotificationInstanceDO> selectList(NotificationInstanceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<NotificationInstanceDO>()
                .likeIfPresent(NotificationInstanceDO::getEventName, reqVO.getEventName())
                .eqIfPresent(NotificationInstanceDO::getEventKey, reqVO.getEventKey())
                .eqIfPresent(NotificationInstanceDO::getTemplateId, reqVO.getTemplateId())
                .eqIfPresent(NotificationInstanceDO::getTemplateParams, reqVO.getTemplateParams())
                .eqIfPresent(NotificationInstanceDO::getAckStatus, reqVO.getAckStatus())
                .betweenIfPresent(NotificationInstanceDO::getAckTime, reqVO.getAckTime())
                .betweenIfPresent(NotificationInstanceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(NotificationInstanceDO::getTemplateRendered, reqVO.getTemplateRendered())
                .eqIfPresent(NotificationInstanceDO::getTemplateContent, reqVO.getTemplateContent())
                .eqIfPresent(NotificationInstanceDO::getAckUserId, reqVO.getAckUserId())
                .orderByDesc(NotificationInstanceDO::getId));
    }
}
