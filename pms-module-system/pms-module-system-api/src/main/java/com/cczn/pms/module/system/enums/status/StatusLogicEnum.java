package com.cczn.pms.module.system.enums.status;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum StatusLogicEnum {

    Idle("System_Idle"),

    Test("System_Test"),

    Run("System_Run"),

    Off("System_Off"),

    SickRun("System_SickRun"),

    Down("System_Down"),

    Maintenance("System_Maintenance"),

    Verify("System_Verify"),


    ;
    private final String logic;
}
