package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class BpmDeviceMaintanenceBatchDeleteVO {
    @NotNull
    private List<Long> idList;

    private Boolean batchFlag = false;
}
