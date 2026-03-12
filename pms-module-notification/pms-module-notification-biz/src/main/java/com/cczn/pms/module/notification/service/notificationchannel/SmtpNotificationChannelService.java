package com.cczn.pms.module.notification.service.notificationchannel;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.cczn.pms.module.notification.service.notificationinstanceuserrelation.NotificationInstanceUserRelationService;
import com.cczn.pms.module.system.api.user.dto.AdminUserFullInfoRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.*;
import javax.annotation.Resource;
import javax.mail.*;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.SEND_FAIL;
import static com.cczn.pms.module.notification.enums.InstanceSendStatusWrapper.SEND_SUCCESS;

@Slf4j
@Service("channel_smtp")
public class SmtpNotificationChannelService implements NotificationChannelService {
    private final static String TSL = "TSL";
    private final static String SSL = "SSL";

    public static void main(String[] args) throws MessagingException {
        SmtpNotificationChannelService s = new SmtpNotificationChannelService();
        Map<String, Object> config = new HashMap<>();
        config.put("sender", "messpc@jsjd.cc");
        config.put("username", "messpc@jsjd.cc");
        config.put("password", "KBvqvdEUVE2pChU8");
        config.put("host", "smtp.exmail.qq.com");
        config.put("port", 465);
        config.put("encrypt", true);
        config.put("encryptMode", SSL);
        Session ss = s.getSession(config);

        String sender = String.valueOf(config.get("sender"));

        // 创建邮件消息
        Message message = new MimeMessage(ss);
        message.setFrom(new InternetAddress(sender));
        message.setRecipients(Message.RecipientType.TO,
                InternetAddress.parse(String.join(",", "qiukeren@cczn.cc")));
        message.setSubject("subject");
        message.setText("content");
        message.setSentDate(new Date());
        message.setContent("content", "text/html;charset=UTF-8");
        // 发送邮件
        Transport.send(message);
    }

    @Resource
    private NotificationInstanceUserRelationService instanceUserRelationService;

    public void invoke(Map<String, Object> config, Long instanceRelationId, AdminUserFullInfoRespDTO user,
                       String subject,
                       String content) throws Exception {

        try {
            if(StrUtil.isBlank(user.getEmail())){
                instanceUserRelationService.updateSendStatus(instanceRelationId, SEND_FAIL.getId());
                return;
            }
            Session session = getSession(config);
            String sender = String.valueOf(config.get("sender"));

            // 创建邮件消息
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(sender));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(String.join(",", user.getEmail())));
            message.setSubject(subject);
            message.setText(content);
            message.setSentDate(new Date());
            message.setContent(content, "text/html;charset=UTF-8");

            ExecutorService executor = Executors.newSingleThreadExecutor();
            Future<?> future = executor.submit(() -> {
                try {
                    // 发送邮件
                    Transport.send(message);
                } catch (MessagingException e) {
                    log.error("",e);
                }
            });
            try {
                // 设置超时时间为 300ms
                future.get(300, TimeUnit.MILLISECONDS);
                instanceUserRelationService.updateSendStatus(instanceRelationId, SEND_SUCCESS.getId());
            } catch (TimeoutException e) {
                log.error("mail发送超时");
                // 超时处理
                future.cancel(true); // 取消任务
                instanceUserRelationService.updateSendStatus(instanceRelationId, SEND_FAIL.getId());
            } finally {
                executor.shutdown();
            }
        } catch (Exception e) {
            log.error("SEND SMTP MESSAGE {}", JSONUtil.toJsonStr(config));
            e.printStackTrace();
            instanceUserRelationService.updateSendStatus(instanceRelationId, SEND_FAIL.getId());
        }
    }

    public synchronized Session getSession(Map<String, Object> config) {
        String username = String.valueOf(config.get("username"));
        String password = String.valueOf(config.get("password"));

        Boolean encrypt = Boolean.valueOf(String.valueOf(config.get("encrypt")));

        String encryptMode = String.valueOf(config.get("encryptMode"));

        // 创建邮件会话配置
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.host", String.valueOf(config.get("host")));
        props.put("mail.smtp.port", Long.valueOf(String.valueOf(config.get("port"))));
        if (encrypt && TSL.equals(encryptMode)) {
            props.put("mail.smtp.starttls.enable", "true");
        } else if (encrypt && SSL.equals(encryptMode)) {
            props.put("mail.smtp.ssl.enable", "true");
        }

        // 创建邮件会话
        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        return session;
    }

}
