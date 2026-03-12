package com.cczn.pms.module.notification.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum InstanceSendStatusWrapper {
    NOT_SEND(0, "NOT_SEND"),


    SEND_SUCCESS(10, "SEND_SUCCESS"),

    SEND_FAIL(11, "SEND_FAIL");

    /**
     * 类型编号
     */
    private final Integer id;
    /**
     * 类型描述
     */
    private final String desc;

    public static String getName(Integer result) {
        for (InstanceSendStatusWrapper e : values()) {
            if (e.getId().equals(result)) {
                return e.getDesc();
            }
        }
        return "UNKNOWN";
    }
}
