package com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - BPM 机器维修工作流分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmDeviceRepairPageReqVO extends PageParam {

    @Schema(
            description = "流程实例的编号",
            example = "8368"
    )
    private String processInstanceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(
            description = "触发人",
            example = "10293"
    )
    private Long userId;

    @Schema(
            description = "维修原因",
            example = "不喜欢"
    )
    private String reason;

    @Schema(description = "维修结果")
    private Byte result;


    @Schema(description = "责任人")
    private String director;

    /**
     * 业务层维修结果
     */
    @Schema(description = "业务层维修结果")
    private Integer wrapResult;

    @Schema(
            description = "维修类型",
            example = "2"
    )
    private String type;

    @Schema(description = "表单数据")
    private String formData;

    @Schema(
            description = "设备模型树的编号",
            example = "29729"
    )
    private Long bpmProcessTreeId;

    @Schema(description = "查询的设备ID")
    private Long eqpId;

    @Schema(description = "设备json")
    private String eqpJson;

    @Schema(description = "工厂层级树id")
    private List<Long> factoryTreeIds;

    @Schema(description = "工厂层级树id")
    private Long factoryTreeId;

    @Schema(description = "只查自己标识 默认为否")
    private Boolean onlySelfFlag = false;

    @Schema(description = "是否需要根据displayFlag展示")
    private Boolean displayFlag;


    @Schema(description = "查询开始时间(APP)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "查询结束时间(APP)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    @Schema(description = "PC 故障原因")
    private String errorReason;

    @Schema(description = "PC 故障类型")
    private String errorType;

    @Schema(description = "维修表主表id数组")
    private List<Long> repairIds;
}
