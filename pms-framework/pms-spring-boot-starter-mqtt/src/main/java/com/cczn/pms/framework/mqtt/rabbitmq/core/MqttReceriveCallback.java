package com.cczn.pms.framework.mqtt.rabbitmq.core;

import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttMessage;

/**
 * mqtt消息接收 测试类；这个类用于测试
 */
//@Component
public class MqttReceriveCallback implements MqttCallback {
    @Override
    public void connectionLost(Throwable cause) {

    }

    @Override
    public void messageArrived(String topic, MqttMessage message) throws Exception {
        System.out.println("Client 接收消息主题 : " + topic);
        System.out.println("Client 接收消息Qos : " + message.getQos());
        System.out.println("Client 接收消息内容 : " + new String(message.getPayload()));
    }

    @Override
    public void deliveryComplete(IMqttDeliveryToken token) {

    }

    private void processReceivedMessage(String topic, String message) {
        // 在这里处理接收到的消息，可以根据实际业务逻辑进行处理
        System.out.println("Received message from topic: " + topic);
        System.out.println("Message: " + message);
    }

}
