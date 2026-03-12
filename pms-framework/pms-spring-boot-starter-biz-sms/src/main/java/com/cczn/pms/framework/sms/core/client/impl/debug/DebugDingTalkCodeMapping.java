package com.cczn.pms.framework.sms.core.client.impl.debug;

import com.cczn.pms.framework.common.exception.ErrorCode;
import com.cczn.pms.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.cczn.pms.framework.sms.core.client.SmsCodeMapping;
import com.cczn.pms.framework.sms.core.enums.SmsFrameworkErrorCodeConstants;

import java.util.Objects;

/**
 * 钉钉的 SmsCodeMapping 实现类
 *
 * PMS
 */
public class DebugDingTalkCodeMapping implements SmsCodeMapping {

    @Override
    public ErrorCode apply(String apiCode) {
        return Objects.equals(apiCode, "0") ? GlobalErrorCodeConstants.SUCCESS : SmsFrameworkErrorCodeConstants.SMS_UNKNOWN;
    }

}
