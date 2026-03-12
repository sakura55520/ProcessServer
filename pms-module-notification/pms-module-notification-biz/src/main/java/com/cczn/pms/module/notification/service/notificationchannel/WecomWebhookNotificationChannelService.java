package com.cczn.pms.module.notification.service.notificationchannel;


import cn.hutool.json.JSONUtil;
import com.cczn.pms.module.notification.service.notificationinstanceuserrelation.NotificationInstanceUserRelationService;
import com.cczn.pms.module.notification.util.OkHttpRetryInterceptor;
import com.cczn.pms.module.system.api.user.dto.AdminUserFullInfoRespDTO;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.annotation.Resource;

import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.SEND_FAIL;
import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.SEND_SUCCESS;


@Slf4j
@Service("channel_wecom_webhook")
public class WecomWebhookNotificationChannelService implements NotificationChannelService {

    private static OkHttpClient client = new OkHttpClient.Builder().connectTimeout(5000,
                    TimeUnit.MILLISECONDS).readTimeout(5000, TimeUnit.MILLISECONDS)
            .writeTimeout(5000, TimeUnit.MILLISECONDS)
            .addInterceptor(new OkHttpRetryInterceptor(2)) //重试次数
            .build();

    @Resource
    private NotificationInstanceUserRelationService instanceUserRelationService;


    @Override
    public void invoke(Map<String, Object> config, Long instanceRelationId, AdminUserFullInfoRespDTO user,
                       String subject,
                       String content) throws Exception {

        try {
            String url = String.valueOf(config.get("url"));

            Map<String, Object> msg = new HashMap<>();
            msg.put("msgtype", "text");

            Map<String, Object> msgIn = new HashMap<>();
            msgIn.put("content", content);
            msg.put("text", msgIn);

            final RequestBody body = RequestBody.create(MediaType.parse("application/json"),
                    JSONUtil.toJsonStr(msg));
            Request request = new Request.Builder().url(url).post(body).build();
            Response response = client.newCall(request).execute();
            int code = response.code();
            response.close();
            instanceUserRelationService.updateSendStatus(instanceRelationId, SEND_SUCCESS.getId());
        } catch (Exception e) {
            instanceUserRelationService.updateSendStatus(instanceRelationId, SEND_FAIL.getId());
        }
    }
}
