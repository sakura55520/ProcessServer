package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - BPM 机器保养工作流 Excel 导出 Request VO，参数和 BpmDeviceMaintanencePageReqVO 是一致的")
@Data
public class BpmDeviceMaintanenceExportReqVO {

    @Schema(description = "流程实例的编号", example = "8368")
    private String processInstanceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "触发人", example = "10293")
    private Long userId;

    @Schema(description = "保养原因", example = "不喜欢")
    private String reason;

    @Schema(description = "保养结果")
    private Integer result;

    @Schema(description = "保养结果")
    private Integer wrapResult;


    @Schema(description = "保养类型", example = "2")
    private String type;

    @Schema(description = "表单数据")
    private String formData;

    @Schema(description = "设备模型树的编号", example = "29729")
    private Long bpmProcessTreeId;

    @Schema(description = "工厂层级树id")
    private List<Long> factoryTreeIds;


    @Schema(description = "只查自己标识 默认为否")
    private Boolean onlySelfFlag = false;

    @Schema(
            description = "页码",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "1"
    )
    private Integer pageNo;

    @Schema(
            description = "每页条数",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "10"
    )
    private Integer pageSize;

}
