package com.cczn.pms.module.notification.api.send;

import com.cczn.pms.framework.common.exception.ServerException;

import java.util.Map;


/**
 * 消息通知 API 接口
 * <p>
 * PMS
 */

public interface NotificationSendApi {
    /**
     * 发送消息
     *
     * @param sendKey 通知方式的key
     * @param params  通知的参数
     * @return 通知实例的key
     */
    Long send(String sendKey, Map<String, Object> params,boolean sendFlag) throws ServerException;
}
