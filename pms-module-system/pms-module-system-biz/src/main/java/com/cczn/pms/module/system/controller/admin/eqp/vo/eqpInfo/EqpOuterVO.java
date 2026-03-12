package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo;

import lombok.Data;

@Data
public class EqpOuterVO {

    private Long id;

    private String eqpNumber;

    private String eqpName;

    private String category;

    private String status;

    private String installLocation;

    private String factoryNumber;
}
