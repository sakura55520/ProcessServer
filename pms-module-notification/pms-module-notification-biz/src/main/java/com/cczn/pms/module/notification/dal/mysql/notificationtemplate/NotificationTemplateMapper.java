package com.cczn.pms.module.notification.dal.mysql.notificationtemplate;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo.NotificationTemplateExportReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo.NotificationTemplatePageReqVO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 通知模版 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface NotificationTemplateMapper extends BaseMapperX<NotificationTemplateDO> {

    default NotificationTemplateDO selectOne(NotificationTemplateDO reqVO) {
        return selectOne(new LambdaQueryWrapperX<NotificationTemplateDO>()
                .eqIfPresent(NotificationTemplateDO::getTemplate, reqVO.getTemplate())
                .likeIfPresent(NotificationTemplateDO::getEventName, reqVO.getEventName())
                .eqIfPresent(NotificationTemplateDO::getEventKey, reqVO.getEventKey())
                .eqIfPresent(NotificationTemplateDO::getEnable, reqVO.getEnable())
                .orderByDesc(NotificationTemplateDO::getId));
    }

    default Long selectCount(NotificationTemplateDO reqVO) {
        return selectCount(new LambdaQueryWrapperX<NotificationTemplateDO>()
                .eqIfPresent(NotificationTemplateDO::getTemplate, reqVO.getTemplate())
                .likeIfPresent(NotificationTemplateDO::getEventName, reqVO.getEventName())
                .eqIfPresent(NotificationTemplateDO::getEventKey, reqVO.getEventKey())
                .eqIfPresent(NotificationTemplateDO::getEnable, reqVO.getEnable())
                .orderByDesc(NotificationTemplateDO::getId));
    }

    default Long selectCountNotThis(NotificationTemplateDO reqVO, Long id) {
        return selectCount(new LambdaQueryWrapperX<NotificationTemplateDO>()
                .eqIfPresent(NotificationTemplateDO::getTemplate, reqVO.getTemplate())
                .likeIfPresent(NotificationTemplateDO::getEventName, reqVO.getEventName())
                .eqIfPresent(NotificationTemplateDO::getEventKey, reqVO.getEventKey())
                .eqIfPresent(NotificationTemplateDO::getEnable, reqVO.getEnable())
                .ne(NotificationTemplateDO::getId, id)
                .orderByDesc(NotificationTemplateDO::getId));
    }


    default PageResult<NotificationTemplateDO> selectPage(NotificationTemplatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<NotificationTemplateDO>()
                .eqIfPresent(NotificationTemplateDO::getTemplate, reqVO.getTemplate())
                .likeIfPresent(NotificationTemplateDO::getEventName, reqVO.getEventName())
                .eqIfPresent(NotificationTemplateDO::getEventKey, reqVO.getEventKey())
                .eqIfPresent(NotificationTemplateDO::getEnable, reqVO.getEnable())
                .betweenIfPresent(NotificationTemplateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(NotificationTemplateDO::getId));
    }

    default List<NotificationTemplateDO> selectList(NotificationTemplateExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<NotificationTemplateDO>()
                .eqIfPresent(NotificationTemplateDO::getTemplate, reqVO.getTemplate())
                .likeIfPresent(NotificationTemplateDO::getEventName, reqVO.getEventName())
                .eqIfPresent(NotificationTemplateDO::getEventKey, reqVO.getEventKey())
                .eqIfPresent(NotificationTemplateDO::getEnable, reqVO.getEnable())
                .betweenIfPresent(NotificationTemplateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(NotificationTemplateDO::getId));
    }

}
