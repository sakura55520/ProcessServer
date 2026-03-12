package com.cczn.pms.framework.mqtt.rabbitmq.core;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "mqtt.rabbitmq")
@Primary
public class MqttRabbitmqProperties {

    private String address;

    private String username;

    private String password;

    private String clientQueue;

    private List<String> brokerUrls;

    private boolean enable = true; // 默认为 true

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<String> getBrokerUrls() {
        return brokerUrls;
    }

    public void setBrokerUrls(List<String> brokerUrls) {
        this.brokerUrls = brokerUrls;
    }

    public String getClientQueue() {
        return clientQueue;
    }

    public void setClientQueue(String clientQueue) {
        this.clientQueue = clientQueue;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }
}
