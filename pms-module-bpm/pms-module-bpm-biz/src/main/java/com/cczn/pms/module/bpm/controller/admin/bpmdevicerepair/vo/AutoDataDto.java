package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class AutoDataDto {

    /**
     * 设备名
     */
    private String eqpName;

    /**
     * 部门
     */
    private String department;

    /**
     * 工序
     */
    private String process;

    /**
     * 生产报修时间
     */
    private String toRepairTime;

    /**
     * 开始维修时间
     */
    private String startRepairTime;

    /**
     * 结束维修时间
     */
    private String endRepairTime;

    /**
     * 报修人
     */
    private String toRepairUser;

    /**
     * 接修人
     */
    private String jiedanUser;

    /**
     * 维修人
     */
    private String repairUser;

    /**
     * 验收人
     */
    private String acceptanceUser;

}
