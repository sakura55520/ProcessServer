package com.cczn.pms.module.notification.service.notificationutil;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cczn.pms.module.bpm.enums.definition.BpmTaskAssignRuleTypeEnum;
import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.NotificationTemplateAssignRuleExportReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationutil.vo.NotificationAssign;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstanceuserrelation.NotificationInstanceUserRelationDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplateassignrule.NotificationTemplateAssignRuleDO;
import com.cczn.pms.module.notification.dal.mysql.notificationinstance.NotificationInstanceMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationinstanceuserrelation.NotificationInstanceUserRelationMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationtemplateassignrule.NotificationTemplateAssignRuleMapper;
import com.cczn.pms.module.notification.service.notificationchannel.NotificationChannelFactoryService;
import com.cczn.pms.module.notification.service.notificationchannel.NotificationChannelService;
import com.cczn.pms.module.notification.service.notificationinstanceuserrelation.NotificationInstanceUserRelationService;
import com.cczn.pms.module.notification.util.MapPropertyAccessor;
import com.cczn.pms.module.system.api.dict.DictDataApi;
import com.cczn.pms.module.system.api.dict.dto.DictDataRespDTO;
import com.cczn.pms.module.system.api.user.AdminUserApi;
import com.cczn.pms.module.system.api.user.CalculateUserApi;
import com.cczn.pms.module.system.api.user.dto.AdminUserFullInfoRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import javax.annotation.Resource;

import static com.cczn.pms.module.notification.enums.InstanceAckStatusWrapper.NOT_READ;
import static com.cczn.pms.module.notification.enums.InstanceAckStatusWrapper.READED;
import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.NOT_SEND;
import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.SEND_FAIL;
import static com.cczn.pms.module.notification.enums.NotificationConstant.config_key;
import static org.springframework.expression.ParserContext.TEMPLATE_EXPRESSION;

@Service
@Validated
@Slf4j
public class NotificationUtilServiceImpl implements NotificationUtilService {

    @Resource
    private CalculateUserApi calculateUserApi;

    @Resource
    private DictDataApi dictDataApi;

    @Resource
    private NotificationInstanceUserRelationMapper userRelationMapper;

    @Resource
    private NotificationInstanceUserRelationService userRelationService;

    @Resource
    private NotificationTemplateAssignRuleMapper assignRuleMapper;

    @Resource
    private NotificationInstanceMapper instanceMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private NotificationChannelFactoryService notificationChannelFactoryService;


    public static String render(String template, Map<String, Object> params) throws RuntimeException {
        ExpressionParser parser = new SpelExpressionParser();
        Expression expression = parser.parseExpression(template, TEMPLATE_EXPRESSION);
        StandardEvaluationContext context = new StandardEvaluationContext(params);
        context.addPropertyAccessor(new MapPropertyAccessor());
        return String.valueOf(expression.getValue(context));
    }


    //目前仅有 一个脚本 对应一个用户id的情况，不排除以后可能会扩充
    public static Set<Long> parseUserId(Map<String, Object> params, Set<String> targetParam) {
        Set<Long> res = new HashSet<>();
        try {
            targetParam.forEach(param -> {
                if (!params.containsKey(param)) {
                    return;
                }
                Object v = params.get(param);
                if (v instanceof Number) {
                    Long userId = Long.parseLong(String.valueOf(v));
                    res.add(userId);
                } else {
                    Set<Long> userIds = parseOptionId(String.valueOf(v));
                    res.addAll(userIds);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }

    @Resource
    private NotificationTemplateAssignRuleMapper ruleMapper;

    @Override
    public Set<NotificationAssign> getUserIds(Long templateId, Map<String, Object> params) {
        NotificationTemplateAssignRuleExportReqVO req =
                new NotificationTemplateAssignRuleExportReqVO();
        req.setTemplateId(templateId);
        List<NotificationTemplateAssignRuleDO> rules = ruleMapper.selectList(req);

        Set<NotificationAssign> res = new HashSet<>();
        rules.forEach(rule -> {
            Set<Long> assigneeUserIds = new HashSet<>();
            if (rule == null) {
                return;
            }

            if (Objects.equals(BpmTaskAssignRuleTypeEnum.ROLE.getType(), rule.getType())) {
                Set<Long> options = parseOptionId(rule.getOptions());
                assigneeUserIds =
                        calculateUserApi.calculateTaskCandidateUsersByRole(options);
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.DEPT_MEMBER.getType(), rule.getType())) {
                Set<Long> options = parseOptionId(rule.getOptions());
                assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByDeptMember(options);
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.DEPT_LEADER.getType(), rule.getType())) {
                Set<Long> options = parseOptionId(rule.getOptions());
                assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByDeptLeader(options);
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.POST.getType(), rule.getType())) {
                Set<Long> options = parseOptionId(rule.getOptions());
                assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByPost(options);
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.USER.getType(), rule.getType())) {
                Set<Long> options = parseOptionId(rule.getOptions());
                assigneeUserIds = calculateUserApi.calculateTaskCandidateUsersByUser(options);
            } else if (Objects.equals(BpmTaskAssignRuleTypeEnum.SCRIPT.getType(), rule.getType())) {
                Set<String> options = parseOptionParams(rule.getOptions());
                assigneeUserIds = parseUserId(params, options);
            }
            NotificationAssign dto =
                    new NotificationAssign().setUserIds(assigneeUserIds).setAssignRule(rule);
            res.add(dto);
        });
        return res;
    }

    @Override
    public Map<String, Object> getChannelConfig(String channelKey) {
        DictDataRespDTO dict = dictDataApi.parseDictData(config_key, channelKey);
        try {
            JSON parse = JSONUtil.parse(dict.getValue());
            Map<String, Object> options = parse.toBean(new TypeReference<Map<String, Object>>() {
            });
            return options;
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }

    private static Set<Long> parseOptionId(String jsonStr) {
        JSON parse = JSONUtil.parse(jsonStr);
        Set<Long> options = parse.toBean(new TypeReference<Set<Long>>() {
        });
        return options;
    }

    private Set<String> parseOptionParams(String jsonStr) {
        JSON parse = JSONUtil.parse(jsonStr);
        Set<String> options = parse.toBean(new TypeReference<Set<String>>() {
        });
        return options;
    }

    @Override
    public String scanUnsend() throws Exception {
        StringBuffer sb = new StringBuffer();
        LocalDateTime now = LocalDateTime.now();
        List<NotificationInstanceUserRelationDO> planList =
                userRelationMapper.selectList(NOT_SEND.getId(), NOT_READ.getId(), now);
        userRelationMapper.update(new LambdaUpdateWrapper<NotificationInstanceUserRelationDO>()
                .eq(NotificationInstanceUserRelationDO::getSendStatus,NOT_SEND.getId())
                .le(NotificationInstanceUserRelationDO::getSendPlanTime,now)
                .set(NotificationInstanceUserRelationDO::getSendStatus,SEND_FAIL.getId()));
        log.info("未发送消息记录数量：【{}】",planList.size());
        sb.append(now).append("，").append("需要发送数量：").append(planList.size()).append("，");
        planList.forEach(plan -> {
            NotificationTemplateAssignRuleDO rule = assignRuleMapper.selectById(plan.getNotificationAssignRuleId());
            if (rule == null) {
                log.info("【{}】未找到通知模板分发策略",plan.getId());
                plan.setSendStatus(SEND_FAIL.getId());
                userRelationMapper.updateById(plan);
                return;
            }
            NotificationInstanceDO instance = instanceMapper.selectById(plan.getNotificationInstanceId());
            if (instance == null) {
                log.info("【{}】未找到消息实例",plan.getId());
                plan.setSendStatus(SEND_FAIL.getId());
                userRelationMapper.updateById(plan);
                return;
            }
            if (READED.getId().equals(instance.getAckStatus())) {
                //已经ack的数据不再发送
                return;
            }
            AdminUserFullInfoRespDTO user = adminUserApi.getUserFullInfo(plan.getUserId());
            if (user == null) {
                log.info("【{}】用户信息不存在",plan.getId());
                userRelationService.updateSendStatus(plan.getId(), SEND_FAIL.getId());
                sb.append(LocalDateTime.now()).append(" 发送给 ").append(rule.getChannelKey()).append(" " +
                        "用户 ").append(plan.getUserId()).append(" 失败 ").append(
                        " 不存在用户 ").append("\n");
                return;
            }

            Map<String, Object> config = getChannelConfig(rule.getChannelKey());
            if (config.isEmpty()) {
                log.info("【{}】通知config为空",plan.getId());
                userRelationService.updateSendStatus(plan.getId(), SEND_FAIL.getId());
                sb.append(LocalDateTime.now()).append(" 发送给 ").append(rule.getChannelKey()).append(" " +
                        "用户 ").append(user.getId()).append(":").append(user.getUsername()).append(" 失败 ").append(
                        " 不存在对应的配置 ").append(rule.getChannelKey()).append("\n");
                return;
            }
            NotificationChannelService channel =
                    notificationChannelFactoryService.create(String.valueOf(config.get("type")));
            if (channel == null) {
                log.info("【{}】通知信道为空",plan.getId());
                userRelationService.updateSendStatus(plan.getId(), SEND_FAIL.getId());
                sb.append(LocalDateTime.now()).append(" 发送给 ").append(rule.getChannelKey()).append(" " +
                        "用户 ").append(user.getId()).append(":").append(user.getUsername()).append(" 失败 ").append(
                        " 不存在对应的channel ").append(config.get("type")).append("\n");
                return;
            }
            try {
                log.info("【{}】invoke 进入消息发送方法",plan.getId());
                channel.invoke(config, plan.getId(), user, "PMS系统通知", instance.getTemplateRendered());
                sb.append("预计发送时间：").append(plan.getSendPlanTime()).append(",实际发送时间：").append(LocalDateTime.now())
                        .append(" 发送给 ").append(rule.getChannelKey()).append(" " + "用户 ")
                        .append(user.getId()).append(":").append(user.getUsername()).append(" 成功 ").append("\n");
            } catch (Exception e) {
                sb.append("预计发送时间：").append(plan.getSendPlanTime()).append(",实际发送时间：").append(LocalDateTime.now())
                        .append(" 发送给 ").append(rule.getChannelKey()).append(" " + "用户 ")
                        .append(user.getId()).append(":").append(user.getUsername()).append(" 失败 ").append(e.getMessage()).append("\n");
            }
        });
        return sb.toString();
    }


}
