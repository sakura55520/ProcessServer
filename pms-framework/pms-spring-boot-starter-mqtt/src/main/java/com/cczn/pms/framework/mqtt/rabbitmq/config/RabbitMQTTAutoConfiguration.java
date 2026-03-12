package com.cczn.pms.framework.mqtt.rabbitmq.config;

import com.cczn.pms.framework.mqtt.rabbitmq.core.MqttRabbitmqClient;
import com.cczn.pms.framework.mqtt.rabbitmq.core.MqttRabbitmqProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

/**
 * RabbitMQ 消息队列配置类
 *
 * PMS
 */
@AutoConfiguration
@EnableConfigurationProperties({MqttRabbitmqProperties.class})
@ComponentScan("com.cczn.pms.framework.mqtt.rabbitmq.core") // 指定需要扫描的包路径
public class RabbitMQTTAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(MqttRabbitmqClient.class)
    public MqttRabbitmqClient mqttRabbitmqClient() {
        return new MqttRabbitmqClient();
    }

}
