package com.cczn.pms.module.notification.api.send;


import com.cczn.pms.framework.common.exception.ServerException;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.module.notification.dal.mysql.notificationtemplate.NotificationTemplateMapper;
import com.cczn.pms.module.notification.service.notificationinstance.NotificationInstanceService;
import com.cczn.pms.module.notification.service.notificationutil.NotificationUtilService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Map;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.TEMPLATE_NOT_ENABLED;
import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.TEMPLATE_NOT_EXISTS;

@Service
public class NotificationSendApiImpl implements NotificationSendApi {
    @Resource
    private NotificationTemplateMapper notificationTemplateMapper;

    @Resource
    private NotificationInstanceService notificationInstanceService;

    @Resource
    private NotificationUtilService utilService;


    //一般不报警，有异常当场异常
    @Override
    public Long send(String sendKey, Map<String, Object> params,boolean sendFlag) throws ServerException {
        if (StringUtils.isBlank(sendKey)) {
            throw exception(TEMPLATE_NOT_EXISTS);
        }
        NotificationTemplateDO q = new NotificationTemplateDO();
        q.setEventKey(sendKey);
        NotificationTemplateDO templateDO = notificationTemplateMapper.selectOne(q);
        if (templateDO == null || templateDO.getId() == 0) {
            throw exception(TEMPLATE_NOT_EXISTS);
        }
        if (!templateDO.getEnable()) {
            throw exception(TEMPLATE_NOT_ENABLED);
        }
        NotificationInstanceDO instanceDO = notificationInstanceService.createInstance(templateDO, params);
        try {
            if (sendFlag){
                utilService.scanUnsend();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return instanceDO.getId();
    }
}
