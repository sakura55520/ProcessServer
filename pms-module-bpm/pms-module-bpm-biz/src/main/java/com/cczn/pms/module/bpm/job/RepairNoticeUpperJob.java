package com.cczn.pms.module.bpm.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.date.TimeInterval;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cczn.pms.framework.mqtt.rabbitmq.core.MqttRabbitmqClient;
import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.framework.tenant.core.job.TenantJob;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence.BpmDeviceMaintanenceMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmTaskExtMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilService;
import com.cczn.pms.module.bpm.service.task.BpmTaskService;
import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.NotificationTemplateAssignRuleExportReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationutil.vo.NotificationAssign;
import com.cczn.pms.module.notification.convert.notificationinstance.NotificationInstanceConvert;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstanceuserrelation.NotificationInstanceUserRelationDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplateassignrule.NotificationTemplateAssignRuleDO;
import com.cczn.pms.module.notification.dal.mysql.notificationinstance.NotificationInstanceMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationinstanceuserrelation.NotificationInstanceUserRelationMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationtemplate.NotificationTemplateMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationtemplateassignrule.NotificationTemplateAssignRuleMapper;
import com.cczn.pms.module.notification.service.notificationchannel.MqttNotificationChannelService;
import com.cczn.pms.module.notification.service.notificationinstance.NotificationInstanceService;
import com.cczn.pms.module.notification.service.notificationutil.NotificationUtilService;
import com.cczn.pms.module.notification.service.notificationutil.NotificationUtilServiceImpl;
import com.cczn.pms.module.system.api.user.AdminUserApi;
import com.cczn.pms.module.system.api.user.dto.AdminUserFullInfoRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.*;
import static com.cczn.pms.module.notification.enums.InstanceAckStatusWrapper.NOT_READ;
import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.NOT_SEND;
import static com.cczn.pms.module.notification.service.notificationutil.NotificationUtilServiceImpl.render;

@Component
@Slf4j
public class RepairNoticeUpperJob implements JobHandler {
    @Resource
    private BpmDeviceRepairMapper  bpmDeviceRepairMapper;

    @Resource
    private NotificationTemplateMapper notificationTemplateMapper;

    @Resource
    private NotificationTemplateAssignRuleMapper assignRuleMapper;

    @Resource
    private MqttRabbitmqClient mqttRabbitmqClient;

    @Resource
    private NotificationUtilService notificationUtilService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private NotificationUtilServiceImpl notificationUtilServiceImpl;

    @Resource
    private NotificationInstanceService notificationInstanceService;

    @Resource
    private NotificationInstanceMapper instanceMapper;

    @Resource
    private NotificationInstanceUserRelationMapper instanceUserRelationMapper;

    @Resource
    private MqttNotificationChannelService mqttNotificationChannelService;

    @Resource
    private BpmTaskExtMapper bpmTaskExtMapper;

    @Resource
    private BpmUtilService bpmUtilService;

    @Resource
    private BpmTaskService bpmTaskService;

    @Resource
    private BpmDeviceMaintanenceMapper bpmDeviceMaintanenceMapper;


    @Override
    @TenantJob
    public String execute(Long jobId, String param) throws Exception {
        String resString = "";
        String resString1 = "";
        try {
            // 维修向上提醒
            resString = repairUpperNotice();
        }catch (Exception e){
            log.error("",e);
        }

        try {
            // 保养向上提醒
            resString1 = maintanenceUpperNotice();
        }catch (Exception e){
            log.error("",e);
        }
        return resString + resString1;
    }


    /**
     * 保养向上通知
     * @return
     * @throws Exception
     */
    private String maintanenceUpperNotice() throws Exception {
        StringBuilder builder = new StringBuilder();
        TimeInterval timer = DateUtil.timer();
        log.info("开始执行向上告警定时任务");
        // 所有已接单的保养工单
        List<BpmDeviceMaintanenceDO> maintanenceWrap1List = bpmDeviceMaintanenceMapper.selectList(
                new LambdaQueryWrapper<BpmDeviceMaintanenceDO>()
                        .eq(BpmDeviceMaintanenceDO::getWrapResult, BpmPmsWrapperEnum.已接单.getId()));
        // 获取向上通知模板
        NotificationTemplateDO q = new NotificationTemplateDO();
        q.setEventKey("process_maintanence_upper_type");
        NotificationTemplateDO templateDO = notificationTemplateMapper.selectOne(q);
        if (templateDO == null || templateDO.getId() == 0) {
            throw exception(TEMPLATE_NOT_EXISTS);
        }
        if (!templateDO.getEnable()) {
            throw exception(TEMPLATE_NOT_ENABLED);
        }

        NotificationTemplateAssignRuleExportReqVO ruleQuery = new NotificationTemplateAssignRuleExportReqVO();
        ruleQuery.setTemplateId(templateDO.getId());
        // 获取向上通知指派人与时间 事件时间倒序
        List<NotificationTemplateAssignRuleDO> assignRuleDOS = assignRuleMapper.selectList(ruleQuery).stream()
                .sorted(Comparator.comparing(NotificationTemplateAssignRuleDO::getTimeEventValue).reversed())
                .collect(Collectors.toList());
        if (assignRuleDOS.isEmpty()) {
            throw exception(TEMPLATE_ASSIGN_RULE_NOT_EXISTS);
        }
        // 通知模板
        Set<NotificationAssign> assigns = notificationUtilService.getUserIds(templateDO.getId(), new HashMap<>());
        Map<Long, Set<Long>> assignId_UserIds = new HashMap<>();
        for (NotificationAssign assign : assigns) {
            assignId_UserIds.put(assign.getAssignRule().getId(),assign.getUserIds());
        }

        // 已接单保养工单
        for (BpmDeviceMaintanenceDO bpmDeviceMaintanenceDO : maintanenceWrap1List) {
            log.info("当前进行中保养工单：{}", bpmDeviceMaintanenceDO.getProcessInstanceId());
            // 接单时间 默认赋值工单创建时间 避免空值
            LocalDateTime jiedanTime = bpmDeviceMaintanenceDO.getCreateTime();
            // 所有任务节点
            List<BpmTaskRespVO> tasks = bpmTaskService.getTaskListByProcessInstanceId(bpmDeviceMaintanenceDO.getProcessInstanceId());
            // 接单节点名
            Set<String> jiedanKeys = bpmUtilService.getJiedanKeys();
            // 循环所有任务节点获取接单节点的时间
            for (BpmTaskRespVO task : tasks) {
                if (task != null && task.getEndTime() != null && jiedanKeys.contains(task.getName())) {
                    jiedanTime = task.getEndTime();
                    log.info("保养接单时间：{}", jiedanTime);
                    break;
                }
            }
            // 获取间隔时间
            Duration between = LocalDateTimeUtil.between(jiedanTime, LocalDateTime.now());
            long seconds = TimeUnit.MILLISECONDS.toSeconds(between.toMillis());
            Map<String, Object> params = new HashMap<>();
            params.put("name",bpmDeviceMaintanenceDO.getReason());
            params.put("time", convertSecondToHMS(seconds));

            // 循环向上通知策略 按照时间倒序
            for (NotificationTemplateAssignRuleDO rule : assignRuleDOS) {
                // 如果工单创建时间到现在的间隔 > 当前策略分发规则时间间隔
                if (seconds > rule.getTimeEventValue()) {
                    // 规则要分发的用户id
                    Set<Long> userIds = assignId_UserIds.get(rule.getId());
                    // 如果当前策略没有分发的用户id  下一个
                    if (CollUtil.isEmpty(userIds)) {
                        continue;
                    }
                    // 判断当前策略有无该工单记录
                    List<NotificationInstanceUserRelationDO> list = instanceUserRelationMapper
                            .selectList(rule.getId(), bpmDeviceMaintanenceDO.getProcessInstanceId());
                    // 如果有 代表已经通知过了
                    if (CollUtil.isNotEmpty(list)) {
                        log.info("工单：{}已存在通知策略id为：{}的通知实例", bpmDeviceMaintanenceDO.getProcessInstanceId(), rule.getId());
                        continue;
                    }
                    builder.append("进行中工单:").append(bpmDeviceMaintanenceDO.getProcessInstanceId()).append(",超时通知").append("\n");
                    // 创建消息实例
                    NotificationInstanceDO instance = createInstance(templateDO, params);
                    Map<String, Object> config = notificationUtilServiceImpl.getChannelConfig(rule.getChannelKey());
                    for (Long userId : userIds) {
                        // 创建消息用户关联实例
                        NotificationInstanceUserRelationDO instanceUserRelation = createInstanceUserRelation(
                                instance.getId(), rule.getId(), userId, rule.getTimeEventValue(), bpmDeviceMaintanenceDO.getProcessInstanceId());
                        // 获取用户信息
                        AdminUserFullInfoRespDTO user = adminUserApi.getUserFullInfo(userId);
                        if (Objects.isNull(user)) {
                            log.info("报修向上告警：用户id：{}信息不存在", userId);
                        } else {
                            // 发消息
                            mqttNotificationChannelService.invoke(config, instanceUserRelation.getId(),
                                    user, "PMS系统通知", instance.getTemplateRendered());
                        }
                    }
                    break;
                }
            }
        }
        log.info("保养向上告警定时任务结束，耗时{}ms",timer.interval());
        return builder.toString();
    }

    /**
     * 维修向上提醒
     */
    private String repairUpperNotice() throws Exception {
        StringBuilder builder = new StringBuilder();
        TimeInterval timer = DateUtil.timer();
        log.info("开始执行向上告警定时任务");
        // 所有未接单的工单
        List<BpmDeviceRepairDO> wrap0List = bpmDeviceRepairMapper.selectList(new LambdaQueryWrapper<BpmDeviceRepairDO>()
                .eq(BpmDeviceRepairDO::getWrapResult, BpmPmsWrapperEnum.未接单.getId()));
        // 所有已接单的维修工单
        List<BpmDeviceRepairDO> wrap1List = bpmDeviceRepairMapper.selectList(new LambdaQueryWrapper<BpmDeviceRepairDO>()
                .eq(BpmDeviceRepairDO::getWrapResult, BpmPmsWrapperEnum.已接单.getId()));
        // 获取向上通知模板
        NotificationTemplateDO q = new NotificationTemplateDO();
        q.setEventKey("process_repair_upper_type");
        NotificationTemplateDO templateDO = notificationTemplateMapper.selectOne(q);
        if (templateDO == null || templateDO.getId() == 0) {
            throw exception(TEMPLATE_NOT_EXISTS);
        }
        if (!templateDO.getEnable()) {
            throw exception(TEMPLATE_NOT_ENABLED);
        }

        NotificationTemplateAssignRuleExportReqVO ruleQuery = new NotificationTemplateAssignRuleExportReqVO();
        ruleQuery.setTemplateId(templateDO.getId());
        // 获取向上通知指派人与时间 事件时间倒序
        List<NotificationTemplateAssignRuleDO> assignRuleDOS = assignRuleMapper.selectList(ruleQuery).stream()
                .sorted(Comparator.comparing(NotificationTemplateAssignRuleDO::getTimeEventValue).reversed())
                .collect(Collectors.toList());
        if (assignRuleDOS.isEmpty()) {
            throw exception(TEMPLATE_ASSIGN_RULE_NOT_EXISTS);
        }
        // 通知模板
        Set<NotificationAssign> assigns = notificationUtilService.getUserIds(templateDO.getId(), new HashMap<>());
        Map<Long, Set<Long>> assignId_UserIds = new HashMap<>();
        for (NotificationAssign assign : assigns) {
            assignId_UserIds.put(assign.getAssignRule().getId(),assign.getUserIds());
        }
        // 未接单维修工单
        for (BpmDeviceRepairDO bpmDeviceRepairDO : wrap0List) {
            log.info("当前未接单工单：{}", bpmDeviceRepairDO.getProcessInstanceId());
            // 接单规定时间
            NotificationTemplateAssignRuleDO jiedanRuleTime = assignRuleDOS.get(assignRuleDOS.size() - 1);
            Duration between = LocalDateTimeUtil.between(bpmDeviceRepairDO.getCreateTime(), LocalDateTime.now());
            long seconds = TimeUnit.MILLISECONDS.toSeconds(between.toMillis());
            Map<String, Object> params = new HashMap<>();
            params.put("name",bpmDeviceRepairDO.getReason());
            params.put("time", convertSecondToHMS(seconds));
            // 如果工单创建时间到现在的间隔 > 当前策略分发规则时间间隔
            if (seconds > jiedanRuleTime.getTimeEventValue()) {
                // 规则要分发的用户id
                Set<Long> userIds = assignId_UserIds.get(jiedanRuleTime.getId());
                // 如果当前策略没有分发的用户id  下一个工单
                if (CollUtil.isEmpty(userIds)) {
                    continue;
                }
                // 判断当前策略有无该工单记录
                List<NotificationInstanceUserRelationDO> list = instanceUserRelationMapper
                        .selectList(jiedanRuleTime.getId(), bpmDeviceRepairDO.getProcessInstanceId());
                // 如果有 代表已经通知过了
                if (CollUtil.isNotEmpty(list)){
                    log.info("工单：{}已存在通知策略id为：{}的通知实例", bpmDeviceRepairDO.getProcessInstanceId(),jiedanRuleTime.getId());
                    continue;
                }
                builder.append("未接单工单:").append(bpmDeviceRepairDO.getProcessInstanceId()).append(",超时通知").append("\n");
                // 创建消息实例
                NotificationInstanceDO instance = createInstance(templateDO, params);
                Map<String, Object> config = notificationUtilServiceImpl.getChannelConfig(jiedanRuleTime.getChannelKey());
                for (Long userId : userIds) {
                    // 创建消息用户关联实例
                    NotificationInstanceUserRelationDO instanceUserRelation = createInstanceUserRelation(
                            instance.getId(), jiedanRuleTime.getId(), userId, jiedanRuleTime.getTimeEventValue(), bpmDeviceRepairDO.getProcessInstanceId());
                    // 获取用户信息
                    AdminUserFullInfoRespDTO user = adminUserApi.getUserFullInfo(userId);
                    if (Objects.isNull(user)) {
                        log.info("报修向上告警：用户id：{}信息不存在", userId);
                    } else {
                        // 发消息
                        mqttNotificationChannelService.invoke(config, instanceUserRelation.getId(),
                                user, "PMS系统通知", instance.getTemplateRendered());
                    }
                }
            }
        }

        // 已接单维修工单
        for (BpmDeviceRepairDO bpmDeviceRepairDO : wrap1List) {
            log.info("当前进行中维修工单：{}", bpmDeviceRepairDO.getProcessInstanceId());
            Duration between = LocalDateTimeUtil.between(bpmDeviceRepairDO.getCreateTime(), LocalDateTime.now());
            long seconds = TimeUnit.MILLISECONDS.toSeconds(between.toMillis());
            Map<String, Object> params = new HashMap<>();
            params.put("name",bpmDeviceRepairDO.getReason());
            params.put("time", convertSecondToHMS(seconds));

            // 循环向上通知策略 按照时间倒序 忽略最后一个（用于判断接单超时）
            for (int i = 0; i < assignRuleDOS.size() - 1; i++) {
                NotificationTemplateAssignRuleDO rule = assignRuleDOS.get(i);
                // 如果工单创建时间到现在的间隔 > 当前策略分发规则时间间隔
                if (seconds > rule.getTimeEventValue()) {
                    // 规则要分发的用户id
                    Set<Long> userIds = assignId_UserIds.get(rule.getId());
                    // 如果当前策略没有分发的用户id  下一个
                    if (CollUtil.isEmpty(userIds)) {
                        continue;
                    }
                    // 判断当前策略有无该工单记录
                    List<NotificationInstanceUserRelationDO> list = instanceUserRelationMapper
                            .selectList(rule.getId(), bpmDeviceRepairDO.getProcessInstanceId());
                    // 如果有 代表已经通知过了
                    if (CollUtil.isNotEmpty(list)){
                        log.info("工单：{}已存在通知策略id为：{}的通知实例", bpmDeviceRepairDO.getProcessInstanceId(),rule.getId());
                        continue;
                    }
                    builder.append("进行中工单:").append(bpmDeviceRepairDO.getProcessInstanceId()).append(",超时通知").append("\n");
                    // 创建消息实例
                    NotificationInstanceDO instance = createInstance(templateDO, params);
                    Map<String, Object> config = notificationUtilServiceImpl.getChannelConfig(rule.getChannelKey());
                    for (Long userId : userIds) {
                        // 创建消息用户关联实例
                        NotificationInstanceUserRelationDO instanceUserRelation = createInstanceUserRelation(
                                instance.getId(), rule.getId(), userId, rule.getTimeEventValue(), bpmDeviceRepairDO.getProcessInstanceId());
                        // 获取用户信息
                        AdminUserFullInfoRespDTO user = adminUserApi.getUserFullInfo(userId);
                        if (Objects.isNull(user)) {
                            log.info("报修向上告警：用户id：{}信息不存在", userId);
                        } else {
                            // 发消息
                            mqttNotificationChannelService.invoke(config, instanceUserRelation.getId(),
                                    user, "PMS系统通知", instance.getTemplateRendered());
                        }
                    }
                    break;
                }
            }
        }
        log.info("维修向上告警定时任务结束，耗时{}ms",timer.interval());
        return builder.toString();
    }


    private static String convertSecondToHMS(Long seconds){
        Long hour = seconds / 3600;
        Long minute = (seconds % 3600) / 60;
        return hour + "小时" + minute + "分钟";
    }

    private NotificationInstanceDO createInstance(NotificationTemplateDO templateDO,Map<String,Object> params){
        NotificationInstanceDO notificationInstanceDO =
                NotificationInstanceConvert.INSTANCE.convert(templateDO, params);
        notificationInstanceDO.setTemplateRendered(render(templateDO.getTemplate(), params));
        instanceMapper.insert(notificationInstanceDO);
        return notificationInstanceDO;
    }

    private NotificationInstanceUserRelationDO createInstanceUserRelation(Long instanceId,Long assignRuleId, Long userId,
                                                                          Long timeEventValue,String processInstanceId){
        NotificationInstanceUserRelationDO userRelationBaseVO =
                new NotificationInstanceUserRelationDO();
        userRelationBaseVO.setNotificationInstanceId(instanceId);
        userRelationBaseVO.setNotificationAssignRuleId(assignRuleId);
        userRelationBaseVO.setUserId(userId);
        userRelationBaseVO.setAckStatus(NOT_READ.getId());
        userRelationBaseVO.setSendStatus(NOT_SEND.getId());
        userRelationBaseVO.setSendPlanTime(LocalDateTime.now().plusSeconds(timeEventValue));
        userRelationBaseVO.setProcessInstanceId(processInstanceId);
        instanceUserRelationMapper.insert(userRelationBaseVO);
        return userRelationBaseVO;
    }
}
