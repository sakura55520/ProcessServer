package com.cczn.pms.framework.mqtt.rabbitmq.core;

import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.*;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.springframework.stereotype.Component;

import java.util.UUID;
import javax.annotation.PostConstruct;
import javax.annotation.Resource;

@Component
@Slf4j
public class MqttRabbitmqClient {

    public static MqttClient mqttClient = null;
    private static MemoryPersistence memoryPersistence = null;
    private static MqttConnectOptions mqttConnectOptions = null;

    @Resource
    private MqttRabbitmqProperties mqttProperties;

    @PostConstruct
    public void init() {
        if (!mqttProperties.isEnable()) {
            log.info("MQTT is off, can not init");
            return;
        }

        mqttConnectOptions = new MqttConnectOptions();
        // 初始化MqttClient
        if (null != mqttConnectOptions) {
            mqttConnectOptions.setCleanSession(true);
            mqttConnectOptions.setUserName(mqttProperties.getUsername());
            mqttConnectOptions.setPassword(mqttProperties.getPassword().toCharArray());
            //设置连接超时
            mqttConnectOptions.setConnectionTimeout(30);
            mqttConnectOptions.setKeepAliveInterval(60);
            mqttConnectOptions.setMaxInflight(300);

            for (String brokerUrl : mqttProperties.getBrokerUrls()) {
                try {
                    String uuid = UUID.randomUUID().toString().replaceAll("-", "");
                    String clientId = mqttProperties.getClientQueue() + "-" + uuid;
                    mqttClient = new MqttClient(brokerUrl, clientId, memoryPersistence);

                    if (!mqttClient.isConnected()) {
                        // 创建回调函数对象
                        MqttReceriveCallback mqttReceriveCallback = new MqttReceriveCallback();
                        // 客户端添加回调函数
                        mqttClient.setCallback(mqttReceriveCallback);
                        // 创建连接
                        mqttClient.connect(mqttConnectOptions);
                        log.info("mqtt connect url:{} success", brokerUrl);

                        break; // 成功连接后退出循环
                    }
                } catch (MqttException e) {
                    log.error("mqttConnectOptions url:{} exception", brokerUrl, e);
                }
            }
        } else {
            log.error("mqttConnectOptions object is empty!!!");
        }
    }

    //	发布消息
    public void publishMessage(String pubTopic, String message, int qos) {
        if (null != mqttClient && mqttClient.isConnected()) {
            MqttMessage mqttMessage = new MqttMessage();
            mqttMessage.setQos(qos);
            mqttMessage.setPayload(message.getBytes());

            MqttTopic topic = mqttClient.getTopic(pubTopic);

            if (null != topic) {
                try {
                    MqttDeliveryToken publish = topic.publish(mqttMessage);
                    publish.waitForCompletion();
                    if (publish.getException() != null) {
                        log.error("消息发送失败,发送参数:" + message);
                    }
                } catch (MqttException e) {
                    log.error("MqttException", e);
                }
            }

        } else {
            reConnect();
        }
    }

    //	重新连接
    public void reConnect() {
        if (null != mqttClient) {
            if (!mqttClient.isConnected()) {
                if (null != mqttConnectOptions) {
                    try {
                        mqttClient.connect(mqttConnectOptions);
                    } catch (MqttException e) {
                        e.printStackTrace();
                    }
                } else {
                    System.out.println("mqttConnectOptions is null");
                }
            } else {
                System.out.println("mqttClient is null or connect");
            }
        } else {
            init();
        }
    }
}
