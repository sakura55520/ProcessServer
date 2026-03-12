package com.cczn.pms.module.notification.dal.mysql.notificationtemplateassignrule;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.NotificationTemplateAssignRuleExportReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.NotificationTemplateAssignRulePageReqVO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplateassignrule.NotificationTemplateAssignRuleDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 通知策略 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface NotificationTemplateAssignRuleMapper extends BaseMapperX<NotificationTemplateAssignRuleDO> {

    default PageResult<NotificationTemplateAssignRuleDO> selectPage(NotificationTemplateAssignRulePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<NotificationTemplateAssignRuleDO>()
                .eqIfPresent(NotificationTemplateAssignRuleDO::getTemplateId, reqVO.getTemplateId())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getType, reqVO.getType())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getOptions, reqVO.getOptions())
                .betweenIfPresent(NotificationTemplateAssignRuleDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getEventKey, reqVO.getEventKey())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getChannelKey, reqVO.getChannelKey())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getTimeEventKey, reqVO.getTimeEventKey())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getTimeEventValue, reqVO.getTimeEventValue())
                .orderByDesc(NotificationTemplateAssignRuleDO::getId));
    }

    default List<NotificationTemplateAssignRuleDO> selectList(NotificationTemplateAssignRuleExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<NotificationTemplateAssignRuleDO>()
                .eqIfPresent(NotificationTemplateAssignRuleDO::getTemplateId, reqVO.getTemplateId())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getType, reqVO.getType())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getOptions, reqVO.getOptions())
                .betweenIfPresent(NotificationTemplateAssignRuleDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getEventKey, reqVO.getEventKey())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getChannelKey, reqVO.getChannelKey())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getTimeEventKey, reqVO.getTimeEventKey())
                .eqIfPresent(NotificationTemplateAssignRuleDO::getTimeEventValue, reqVO.getTimeEventValue())
                .orderByDesc(NotificationTemplateAssignRuleDO::getId));
    }

    default List<NotificationTemplateAssignRuleDO> selectListByTemplateId(Long templateId) {
        return selectList(new LambdaQueryWrapperX<NotificationTemplateAssignRuleDO>()
                .eqIfPresent(NotificationTemplateAssignRuleDO::getTemplateId, templateId)
                .orderByDesc(NotificationTemplateAssignRuleDO::getId));
    }

    default int deleteByTemplateId(Long templateId) {
        return delete(new LambdaQueryWrapperX<NotificationTemplateAssignRuleDO>()
                .eqIfPresent(NotificationTemplateAssignRuleDO::getTemplateId, templateId)
        );
    }
}
