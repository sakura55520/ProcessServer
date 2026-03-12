package com.cczn.pms.module.repair.controller.admin.eqplife.vo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 设备寿命管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EqpLifePageReqVO extends PageParam {

    @Schema(description = "寿命管理 关联的 eqp id repair_id", example = "27726")
    private Long eqpRepairId;

    @Schema(description = "寿命管理 关联的设备名/备件名", example = "张三")
    private String eqpRepairName;

    @Schema(description = "寿命管理 关联的设备/备件编码")
    private String eqpRepairNumber;

    @Schema(description = "设备/备件 规格型号")
    private String eqpRepairModel;

    @Schema(description = "类型(备件/设备)", example = "1")
    private String type;

    @Schema(description = "寿命预警值（天）")
    private Integer lifeAlarm;

    @Schema(description = "事件通知方式key", example = "23996")
    private String messageKey;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
