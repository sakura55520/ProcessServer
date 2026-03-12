package com.cczn.pms.module.notification.service.notificationinstance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.*;
import com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo.NotificationInstanceUserRelationRespVO;
import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.NotificationTemplateAssignRuleExportReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationutil.vo.NotificationAssign;
import com.cczn.pms.module.notification.convert.notificationinstance.NotificationInstanceConvert;
import com.cczn.pms.module.notification.convert.notificationinstanceuserrelation.NotificationInstanceUserRelationConvert;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstanceuserrelation.NotificationInstanceUserRelationDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplateassignrule.NotificationTemplateAssignRuleDO;
import com.cczn.pms.module.notification.dal.mysql.notificationinstance.NotificationInstanceMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationinstanceuserrelation.NotificationInstanceUserRelationMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationtemplateassignrule.NotificationTemplateAssignRuleMapper;
import com.cczn.pms.module.notification.service.notificationutil.NotificationUtilService;
import com.cczn.pms.module.system.api.dict.DictDataApi;
import com.cczn.pms.module.system.api.dict.dto.DictDataRespDTO;
import com.cczn.pms.module.system.api.user.AdminUserApi;
import com.cczn.pms.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.*;
import static com.cczn.pms.module.notification.enums.InstanceAckStatusWrapper.NOT_READ;
import static com.cczn.pms.module.notification.enums.InstanceAckStatusWrapper.READED;
import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.NOT_SEND;
import static com.cczn.pms.module.notification.service.notificationutil.NotificationUtilServiceImpl.render;

/**
 * 消息实例 Service 实现类
 *
 * @author 管理员
 */
@Service
@Slf4j
@Validated
public class NotificationInstanceServiceImpl implements NotificationInstanceService {

    @Resource
    private NotificationInstanceMapper instanceMapper;

    @Resource
    private NotificationTemplateAssignRuleMapper assignRuleMapper;
    @Resource
    private NotificationInstanceUserRelationMapper instanceUserRelationMapper;

    @Resource
    private NotificationUtilService notificationUtilService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private NotificationTemplateAssignRuleMapper ruleMapper;

    @Resource
    private DictDataApi dictDataApi;

//    @Override
//    public Long createInstance(NotificationInstanceCreateReqVO createReqVO) {
//        // 插入
//        NotificationInstanceDO instance = NotificationInstanceConvert.INSTANCE.convert(createReqVO);
//        instanceMapper.insert(instance);
//        // 返回
//        return instance.getId();
//    }

    @Override
    public void updateInstance(NotificationInstanceUpdateReqVO updateReqVO) {
        // 校验存在
        validateInstanceExists(updateReqVO.getId());
        // 更新
        NotificationInstanceDO updateObj = NotificationInstanceConvert.INSTANCE.convert(updateReqVO);
        instanceMapper.updateById(updateObj);
    }

    @Override
    public void deleteInstance(Long id) {
        // 校验存在
        validateInstanceExists(id);
        // 删除
        instanceMapper.deleteById(id);
    }

    private void validateInstanceExists(Long id) {
        if (instanceMapper.selectById(id) == null) {
            throw exception(INSTANCE_NOT_EXISTS);
        }
    }

    @Override
    public NotificationInstanceRespVO getInstance(Long id) {
        NotificationInstanceDO d = instanceMapper.selectById(id);
        NotificationInstanceRespVO res = NotificationInstanceConvert.INSTANCE.convert(d);
        List<NotificationInstanceUserRelationDO> relationDOS =
                instanceUserRelationMapper.selectList(id);

        List<NotificationInstanceUserRelationRespVO> userResp =
                NotificationInstanceUserRelationConvert.INSTANCE.convertList(relationDOS);

        userResp.forEach(userRelation -> {
            AdminUserRespDTO user = adminUserApi.getUser(userRelation.getUserId());
            userRelation.setUser(user);
            NotificationTemplateAssignRuleDO rule =
                    ruleMapper.selectById(userRelation.getNotificationAssignRuleId());
            if (rule != null) {
                DictDataRespDTO channel = dictDataApi.getDictData("notification_channels",
                        rule.getChannelKey());
                userRelation.setChannel(channel == null ? rule.getChannelKey() : channel.getLabel());
            }
        });


        res.setUsers(userResp);

        return res;
    }

    @Override
    public List<NotificationInstanceDO> getInstanceList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return instanceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<NotificationInstanceRespVO> getInstancePage(NotificationInstancePageReqVO pageReqVO) {
        PageResult<NotificationInstanceDO> pageResult = instanceMapper.selectPage(pageReqVO);
        PageResult<NotificationInstanceRespVO> page =
                NotificationInstanceConvert.INSTANCE.convertPage(pageResult);
        page.getList().forEach(instance -> {
            if (instance.getAckUserId() != null) {
                AdminUserRespDTO user = adminUserApi.getUser(instance.getAckUserId());
                instance.setAckUser(user);
            }
        });
        return page;
    }

    @Override
    public List<NotificationInstanceDO> getInstanceList(NotificationInstanceExportReqVO exportReqVO) {
        return instanceMapper.selectList(exportReqVO);
    }

    @Override
    public NotificationInstanceDO createInstance(NotificationTemplateDO templateDO, Map<String,
            Object> params) {
        if (templateDO == null || templateDO.getId() == null) {
            throw exception(TEMPLATE_NOT_EXISTS);
        }

        List<NotificationTemplateAssignRuleDO> assignRuleDOS;
        NotificationTemplateAssignRuleExportReqVO ruleQuery =
                new NotificationTemplateAssignRuleExportReqVO();
        ruleQuery.setTemplateId(templateDO.getId());
        assignRuleDOS = assignRuleMapper.selectList(ruleQuery);
        if (assignRuleDOS == null || assignRuleDOS.isEmpty()) {
            throw exception(TEMPLATE_ASSIGN_RULE_NOT_EXISTS);
        }
        NotificationInstanceDO notificationInstanceDO =
                NotificationInstanceConvert.INSTANCE.convert(templateDO, params);
        notificationInstanceDO.setTemplateRendered(render(templateDO.getTemplate(), params));

        instanceMapper.insert(notificationInstanceDO);

        List<NotificationInstanceUserRelationDO> userRelationBaseVOS = new ArrayList<>();

        Set<NotificationAssign> assigns = notificationUtilService.getUserIds(templateDO.getId(),
                params);
        assigns.forEach(assign -> {
            assign.getUserIds().forEach(userId -> {
                NotificationInstanceUserRelationDO userRelationBaseVO =
                        new NotificationInstanceUserRelationDO();
                userRelationBaseVO.setNotificationInstanceId(notificationInstanceDO.getId());
                userRelationBaseVO.setNotificationAssignRuleId(assign.getAssignRule().getId());
                userRelationBaseVO.setUserId(userId);
                userRelationBaseVO.setAckStatus(NOT_READ.getId());
                userRelationBaseVO.setSendStatus(NOT_SEND.getId());
                userRelationBaseVO.setSendPlanTime(LocalDateTime.now().plusSeconds(assign.getAssignRule().getTimeEventValue()));
                userRelationBaseVOS.add(userRelationBaseVO);
            });
        });

        instanceUserRelationMapper.saveOrUpdateBatch(userRelationBaseVOS);

        return notificationInstanceDO;
    }


    @Override
    public void ackInstance(Long loginUserId, NotificationInstanceAckReqVO updateReqVO) {
        // 校验存在
        validateInstanceExists(updateReqVO.getId());

        NotificationInstanceDO instance =
                instanceMapper.selectById(updateReqVO.getId());
        if (instance == null || instance.getId() == null) {
            log.error("消息实例 {} 不存在，无法ack", updateReqVO.getId());
            return;
        }
        if (!READED.getId().equals(instance.getAckStatus())) {
            instance.setAckStatus(READED.getId());
            instance.setAckTime(LocalDateTime.now());
            instance.setAckUserId(loginUserId);
            instanceMapper.updateById(instance);
        }
    }

}
