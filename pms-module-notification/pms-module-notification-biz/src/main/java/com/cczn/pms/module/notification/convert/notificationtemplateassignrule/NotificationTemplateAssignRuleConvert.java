package com.cczn.pms.module.notification.convert.notificationtemplateassignrule;

import cn.hutool.json.JSONUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.NotificationTemplateAssignRuleCreateReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.NotificationTemplateAssignRuleExcelVO;
import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.NotificationTemplateAssignRuleRespVO;
import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.NotificationTemplateAssignRuleUpdateReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationutil.vo.NotificationAssignRuleVO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplateassignrule.NotificationTemplateAssignRuleDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * 通知策略 Convert
 *
 * @author 管理员
 */
@Mapper
public interface NotificationTemplateAssignRuleConvert {

    NotificationTemplateAssignRuleConvert INSTANCE = Mappers.getMapper(NotificationTemplateAssignRuleConvert.class);

    NotificationTemplateAssignRuleDO convert(NotificationTemplateAssignRuleCreateReqVO bean);

    NotificationTemplateAssignRuleDO convert(NotificationTemplateAssignRuleUpdateReqVO bean);

    NotificationTemplateAssignRuleRespVO convert(NotificationTemplateAssignRuleDO bean);

    List<NotificationTemplateAssignRuleRespVO> convertList(List<NotificationTemplateAssignRuleDO> list);

    PageResult<NotificationTemplateAssignRuleRespVO> convertPage(PageResult<NotificationTemplateAssignRuleDO> page);

    List<NotificationTemplateAssignRuleExcelVO> convertList02(List<NotificationTemplateAssignRuleDO> list);

    default NotificationTemplateAssignRuleDO convert(Long templateId,
                                                     Long timeValue,
                                                     String eventKey,
                                                     NotificationAssignRuleVO ruleVO) {
        NotificationTemplateAssignRuleDO ruleDO = new NotificationTemplateAssignRuleDO();
        ruleDO.setTemplateId(templateId);
        ruleDO.setOptions(JSONUtil.toJsonStr(ruleVO.getOptions()));
        ruleDO.setType(ruleVO.getType());
        ruleDO.setChannelKey(ruleVO.getChannelKey());
        ruleDO.setEventKey(eventKey);
        ruleDO.setTimeEventKey(ruleVO.getTimeEventKey());
        ruleDO.setTimeEventValue(timeValue);
        return ruleDO;
    }

    default List<NotificationAssignRuleVO> convertVOList(List<NotificationTemplateAssignRuleDO> ruleDOs) {
        List<NotificationAssignRuleVO> ruleVOs = new ArrayList<>();
        ruleDOs.forEach(ruleDO -> {
            NotificationAssignRuleVO ruleVO = new NotificationAssignRuleVO();
            ruleVO.setOptions(new HashSet<>(JSONUtil.parseArray(ruleDO.getOptions())));
            ruleVO.setType(ruleDO.getType());
            ruleVO.setChannelKey(ruleDO.getChannelKey());
            ruleVO.setTimeEventKey(ruleDO.getTimeEventKey());
            ruleVOs.add(ruleVO);
        });
        return ruleVOs;
    }
}
