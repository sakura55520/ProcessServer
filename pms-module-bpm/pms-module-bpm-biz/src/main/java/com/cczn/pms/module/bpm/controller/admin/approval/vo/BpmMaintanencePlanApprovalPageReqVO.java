package com.cczn.pms.module.bpm.controller.admin.approval.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;


@Schema(description = "管理后台 - BPM 保养审批分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmMaintanencePlanApprovalPageReqVO extends PageParam {
    @Schema(description = "流程实例的编号", example = "8368")
    private String processInstanceId;

    @Schema(description = "查询开始时间 app")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "查询结束时间 app")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;


    @Schema(description = "触发人", example = "10293")
    private Long userId;

    @Schema(description = "审批原因", example = "不喜欢")
    private String reason;

    @Schema(description = "保养结果")
    private Byte result;

    /**
     * 业务层保养结果
     */
    @Schema(description = "业务层保养结果" ,example = "1")
    private Integer wrapResult;

    @Schema(description = "审批类型", example = "保养计划审批")
    private String type;


    @Schema(description = "设备模型树的编号", example = "29729")
    private Long bpmProcessTreeId;

}
