package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProcessInstanceIdVO {

    /**
     * 流程实例的编号
     */
    private String processInstanceId;

    /**
     * 点检原因
     */
    private String reason;

    /**
     * 责任人
     */
    private String director;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
