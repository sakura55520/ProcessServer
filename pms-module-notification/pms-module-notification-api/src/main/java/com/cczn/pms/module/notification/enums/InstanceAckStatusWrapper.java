package com.cczn.pms.module.notification.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum InstanceAckStatusWrapper {
    NOT_READ(0, "UNREAD"),


    READED(1, "READED");

    /**
     * 类型编号
     */
    private final Integer id;
    /**
     * 类型描述
     */
    private final String desc;

    public static String getName(Integer result) {
        for (InstanceAckStatusWrapper e : values()) {
            if (e.getId().equals(result)) {
                return e.getDesc();
            }
        }
        return "UNKNOWN";
    }
}
