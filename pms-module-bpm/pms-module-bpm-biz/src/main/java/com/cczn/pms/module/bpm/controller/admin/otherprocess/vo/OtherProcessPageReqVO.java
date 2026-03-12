package com.cczn.pms.module.bpm.controller.admin.otherprocess.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 其他流程分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OtherProcessPageReqVO extends PageParam {

    @Schema(description = "触发人", example = "29080")
    private Long userId;

    @Schema(description = "类型", example = "1")
    private String type;

    @Schema(description = "原因", example = "不对")
    private String reason;

    @Schema(description = "流程标识")
    private String flowKey;

    @Schema(description = "业务层结果")
    private Integer wrapResult;

    @Schema(description = "结果")
    private Byte result;

    @Schema(description = "流程实例的编号", example = "6698")
    private String processInstanceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "表单数据")
    private String formData;

    @Schema(description = "设备模型树的编号", example = "15848")
    private Long processTreeId;

    @Schema(description = "责任人")
    private String director;

    @Schema(description = "查询开始时间(APP)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "查询结束时间(APP)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    /**
     * 车间id
     */
    private List<Long> factoryTreeIds;
}
