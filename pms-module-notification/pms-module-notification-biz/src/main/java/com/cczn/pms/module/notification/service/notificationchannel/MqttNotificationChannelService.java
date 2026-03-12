package com.cczn.pms.module.notification.service.notificationchannel;

import cn.hutool.json.JSONUtil;
import com.cczn.pms.framework.mqtt.rabbitmq.core.MqttRabbitmqClient;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstanceuserrelation.NotificationInstanceUserRelationDO;
import com.cczn.pms.module.notification.dal.mysql.notificationinstance.NotificationInstanceMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationinstanceuserrelation.NotificationInstanceUserRelationMapper;
import com.cczn.pms.module.notification.service.notificationinstanceuserrelation.NotificationInstanceUserRelationService;
import com.cczn.pms.module.system.api.user.dto.AdminUserFullInfoRespDTO;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.*;
import javax.annotation.Resource;

import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.SEND_FAIL;
import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.SEND_SUCCESS;

@Slf4j
@Service("channel_mqtt")
public class MqttNotificationChannelService implements NotificationChannelService {

    @Resource
    private NotificationInstanceUserRelationService instanceUserRelationService;

    @Resource
    private NotificationInstanceUserRelationMapper instanceUserRelationMapper;

    @Resource
    private NotificationInstanceMapper instanceMapper;


    @Resource
    private MqttRabbitmqClient mqttRabbitmqClient;

    @Override
    public void invoke(Map<String, Object> config, Long instanceRelationId, AdminUserFullInfoRespDTO user,
                       String subject,
                       String message) throws Exception {
        try {
            NotificationInstanceUserRelationDO relationDO =
                    instanceUserRelationMapper.selectById(instanceRelationId);

            NotificationInstanceDO instanceDO =
                    instanceMapper.selectById(relationDO.getNotificationInstanceId());

            String taskType = String.valueOf(config.get("taskType"));
            String taskTypeDetail = String.valueOf(config.get("taskTypeDetail"));


            Boolean needRing = config.containsKey("needRing") && Boolean.parseBoolean(String.valueOf(config.get("needRing")));
            Boolean needVibrate = config.containsKey("needVibrate") && Boolean.parseBoolean(String.valueOf(config.get("needVibrate")));

            Map<String, Object> map = new HashMap<>();
            map.put("taskType", taskType);
            map.put("taskTypeDetail", taskTypeDetail);
            map.put("userId", user.getId());
            map.put("taskStatus", 0); //0 待接单 1 已接单 10 已完成
            map.put("message", message);
            map.put("templateId", instanceDO.getTemplateId());
            map.put("instanceId", relationDO.getNotificationInstanceId());
            map.put("instanceRelationId", instanceRelationId);
            map.put("needRing", needRing);
            map.put("needVibrate", needVibrate);
            log.info("MQTT MESSAGE {}", JSONUtil.toJsonStr(map));
            ExecutorService executor = Executors.newSingleThreadExecutor();
            try {
                Future<?> future = executor.submit(() -> {
                    mqttRabbitmqClient.publishMessage("pms-task", new Gson().toJson(map), 2);
                });
                future.get(2, TimeUnit.SECONDS); // 阻塞等待2秒
            } catch (TimeoutException e) {
                // 超时处理（记录日志或重试）
                System.err.println("MQTT发布超时，已中断");
            } finally {
                executor.shutdownNow(); // 强制终止线程
            }
            instanceUserRelationService.updateSendStatus(instanceRelationId, SEND_SUCCESS.getId());
            log.info("消息发送方法，成功，【{}】记录发送状态更新",instanceRelationId);
        } catch (Exception e) {
            e.printStackTrace();
            instanceUserRelationService.updateSendStatus(instanceRelationId, SEND_FAIL.getId());
            log.info("消息发送方法，失败，【{}】记录发送状态更新",instanceRelationId);
        }
    }
}
