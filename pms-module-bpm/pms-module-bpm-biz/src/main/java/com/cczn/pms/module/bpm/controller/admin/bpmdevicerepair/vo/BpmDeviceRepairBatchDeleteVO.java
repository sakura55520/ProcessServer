package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class BpmDeviceRepairBatchDeleteVO {
    @NotNull
    private List<Long> idList;

    private Boolean batchFlag = false;
}
