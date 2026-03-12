package com.cczn.pms.module.notification.service.notificationchannel;

import com.cczn.pms.framework.common.exception.ServerException;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Resource;

@Component
public class NotificationChannelFactoryService {

    @Resource
    private Map<String, NotificationChannelService> strategyMap = new ConcurrentHashMap<>(2);


    public NotificationChannelService create(String name)
            throws ServerException {
        return strategyMap.get(name);
    }
}
