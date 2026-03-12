package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH;

@Schema(description = "管理后台 - 保养计划批量创建 Request VO")
@Data
@ToString(callSuper = true)
public class MaintanenceBatchCreateReqVO {

    @Schema(
            description = "保养设备id",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "2"
    )
    @NotEmpty(message = "设备不能为空")
    private List<Long> eqpIdList;


    @Schema(
            description = "保养排期时间",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotEmpty(message = "保养排期时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH)
    private List<LocalDateTime> scheduleTimeList;



    @Schema(
            description = "保养类型",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Size(min = 12,max = 12,message = "保养类型数量不为12个")
    private List<String> typeList;

    @Schema(
            description = "保养归属",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "2024年"
    )
    @NotBlank(message = "保养年份不能为空")
    private String belong;
}
