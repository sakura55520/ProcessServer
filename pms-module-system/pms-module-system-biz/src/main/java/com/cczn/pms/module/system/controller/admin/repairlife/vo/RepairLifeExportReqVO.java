package com.cczn.pms.module.system.controller.admin.repairlife.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 备件寿命 Excel 导出 Request VO，参数和 RepairLifePageReqVO 是一致的")
@Data
public class RepairLifeExportReqVO {

    @Schema(description = "备件id", example = "7339")
    private Long repairId;

    @Schema(description = "备件名", example = "赵六")
    private String repairName;

    @Schema(description = "物料编码")
    private String repairNumber;

    @Schema(description = "关联设备id", example = "6166")
    private Long eqpId;

    @Schema(description = "关联设备名", example = "PMS")
    private String eqpName;

    @Schema(description = "寿命")
    private Integer life;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "组件")
    private String component;

}
