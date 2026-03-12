package com.cczn.pms.module.notification.service.notificationtemplate;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.notification.api.send.NotificationSendApi;
import com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo.*;
import com.cczn.pms.module.notification.controller.admin.notificationutil.vo.NotificationAssignRuleVO;
import com.cczn.pms.module.notification.convert.notificationtemplate.NotificationTemplateConvert;
import com.cczn.pms.module.notification.convert.notificationtemplateassignrule.NotificationTemplateAssignRuleConvert;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplateassignrule.NotificationTemplateAssignRuleDO;
import com.cczn.pms.module.notification.dal.mysql.notificationtemplate.NotificationTemplateMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationtemplateassignrule.NotificationTemplateAssignRuleMapper;
import com.cczn.pms.module.system.api.dict.DictDataApi;
import com.cczn.pms.module.system.api.dict.dto.DictDataRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.*;
import static com.cczn.pms.module.notification.enums.NotificationConstant.*;
import static com.cczn.pms.module.notification.service.notificationutil.NotificationUtilServiceImpl.render;

/**
 * 通知模版 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class NotificationTemplateServiceImpl implements NotificationTemplateService {


    @Resource
    private DictDataApi dictDataApi;

    @Resource
    private NotificationTemplateMapper templateMapper;

    @Resource
    private NotificationTemplateAssignRuleMapper assignRuleMapper;

    @Resource
    @Lazy
    private NotificationSendApi notificationSendApi;

    private void checkTemplate(String template) {
        try {
            render(template, new HashMap<>());
        } catch (Exception e) {
            throw exception(TEMPLATE_PARSER_ERROR, TEMPLATE_PARSER_ERROR.getMsg() + e.getMessage());
        }
    }

    @Override
    @Transactional
    public Long createTemplate(NotificationTemplateCreateReqVO createReqVO) {
        checkTemplate(createReqVO.getTemplate());
        validateTemplateKey(createReqVO.getEventKey());
        validateTemplateKeyExist(createReqVO.getEventKey());
        // 插入
        NotificationTemplateDO template = NotificationTemplateConvert.INSTANCE.convert(createReqVO);
        templateMapper.insert(template);


        addAssignRules(template.getId(), template.getEventKey(), createReqVO.getNotifications());

        // 返回
        return template.getId();
    }

    @Override
    @Transactional
    public void updateTemplate(NotificationTemplateUpdateReqVO updateReqVO) {
        // 校验存在
        validateTemplateExists(updateReqVO.getId());
        checkTemplate(updateReqVO.getTemplate());
        validateTemplateKey(updateReqVO.getEventKey());
        validateTemplateKeyExist(updateReqVO.getId(), updateReqVO.getEventKey());
        // 更新
        NotificationTemplateDO updateObj = NotificationTemplateConvert.INSTANCE.convert(updateReqVO);
        templateMapper.updateById(updateObj);

        assignRuleMapper.deleteByTemplateId(updateReqVO.getId());
        addAssignRules(updateReqVO.getId(), updateObj.getEventKey(), updateReqVO.getNotifications());
    }

    private void addAssignRules(Long id, String eventKey, List<NotificationAssignRuleVO> notifications) {
        List<NotificationTemplateAssignRuleDO> ruleDOS = new ArrayList<>();
        notifications.forEach(notificationAssignRuleVO -> {
            DictDataRespDTO dict = dictDataApi.getDictData(notificationEventKey, notificationAssignRuleVO.getTimeEventKey());

            try {
                Long timeValue = Long.valueOf(dict.getValue());

                NotificationTemplateAssignRuleDO ruleDO = NotificationTemplateAssignRuleConvert.INSTANCE.convert(id, timeValue, eventKey, notificationAssignRuleVO);
                ruleDOS.add(ruleDO);
            } catch (Exception e) {
                throw exception(TEMPLATE_ASSIGN_RULE_EVENT_VALUE_NOT_NUM, notificationAssignRuleVO.getTimeEventKey());
            }
        });

        assignRuleMapper.saveOrUpdateBatch(ruleDOS);

    }

    @Override
    public void deleteTemplate(Long id) {
        // 校验存在
        validateTemplateExists(id);
        // 删除
        int c = templateMapper.deleteById(id);
        int c2 = assignRuleMapper.deleteByTemplateId(id);
        log.info("删除模版id:{} {} 条，对应的分配策略{}条", id, c, c2);
    }

    private void validateTemplateExists(Long id) {
        if (templateMapper.selectById(id) == null) {
            throw exception(TEMPLATE_NOT_EXISTS);
        }
    }

    private void validateTemplateKey(String key) {
        if (!getNotificationKeys().stream().map(DictDataRespDTO::getValue).collect(Collectors.toSet()).contains(key)) {
            throw exception(TEMPLATE_KEY_NOT_EXIST);
        }
    }

    private void validateTemplateKeyExist(String key) {
        NotificationTemplateDO templateDO = new NotificationTemplateDO();
        templateDO.setEventKey(key);
        Long count = templateMapper.selectCount(templateDO);
        if (count >= 1) {
            throw exception(TEMPLATE_KEY_EXIST);
        }
    }

    private void validateTemplateKeyExist(Long id, String key) {
        NotificationTemplateDO templateDO = new NotificationTemplateDO();
        templateDO.setEventKey(key);
        Long count = templateMapper.selectCountNotThis(templateDO, id);
        if (count >= 1) {
            throw exception(TEMPLATE_KEY_EXIST);
        }
    }

    @Override
    public NotificationTemplateRespVO getTemplate(Long id) {
        List<NotificationTemplateAssignRuleDO> ruleDOS = assignRuleMapper.selectListByTemplateId(id);
        NotificationTemplateDO notificationTemplateDO = templateMapper.selectById(id);
        NotificationTemplateRespVO resp = NotificationTemplateConvert.INSTANCE.convert(notificationTemplateDO);
        resp.setNotifications(NotificationTemplateAssignRuleConvert.INSTANCE.convertVOList(ruleDOS));
        return resp;
    }

    @Override
    public List<NotificationTemplateDO> getTemplateList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return templateMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<NotificationTemplateDO> getTemplatePage(NotificationTemplatePageReqVO pageReqVO) {
        return templateMapper.selectPage(pageReqVO);
    }

    @Override
    public List<NotificationTemplateDO> getTemplateList(NotificationTemplateExportReqVO exportReqVO) {
        return templateMapper.selectList(exportReqVO);
    }


    @Override
    public List<DictDataRespDTO> getNotificationKeys() {
        List<DictDataRespDTO> dto = dictDataApi.getEnabledDictDataListByType(notificationKey);
        return dto;
    }

    @Override
    public List<DictDataRespDTO> getEventKeys() {
        List<DictDataRespDTO> dto = dictDataApi.getEnabledDictDataListByType(notificationEventKey);
        return dto;
    }

    @Override
    public Long createMessageTest(NotificationTemplateCreateTestReqVO createReqVO) {
        return notificationSendApi.send(createReqVO.getKey(), createReqVO.getParams(),true);
    }

    @Override
    public List<DictDataRespDTO> getChannelKeys() {
        List<DictDataRespDTO> dto = dictDataApi.getEnabledDictDataListByType(notificationChannelKey);
        return dto;
    }

}
