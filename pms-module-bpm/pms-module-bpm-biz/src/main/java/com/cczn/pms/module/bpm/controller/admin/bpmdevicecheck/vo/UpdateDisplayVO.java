package com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class UpdateDisplayVO {

    @NotEmpty(message = "ids为空")
    private List<Long> ids;

    @NotNull(message = "displayFlag为空")
    private Boolean displayFlag;
}
