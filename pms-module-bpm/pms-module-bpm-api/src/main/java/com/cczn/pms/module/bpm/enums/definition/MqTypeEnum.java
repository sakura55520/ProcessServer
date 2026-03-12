package com.cczn.pms.module.bpm.enums.definition;

public enum MqTypeEnum {
    CHECK("点检"),
    MAINTANENCE("保养"),
    REPAIR("维修"),
    TIMECOST1("耗时"),
    TIMECOST2("维修保养进行中已完成按天耗时"),
    DELETE("删除工单"),
    ATTENDUSER("工单参与人"),
    DELETECHECK("删除点检"),
    INSERTDATECONSUME("按天耗时新增未完成节点"),
    CHANGEDISPLAY("修改是否展示"),
    ;
    private String type;

    MqTypeEnum(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
