package com.cczn.pms.module.system.controller.admin.status.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 设备状态模型分页 Request VO")
@Data
@ToString(callSuper = true)
public class EqpStatusModelPageReqVO extends PageParam {

    @Schema(description = "模型名", example = "PMS")
    private String modelName;

    @Schema(description = "描述", example = "随便")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
