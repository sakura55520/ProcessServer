package com.cczn.pms.module.system.controller.admin.repairlife.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 备件寿命 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class RepairLifeBaseVO {

    @Schema(description = "备件id", example = "7339")
    private Long repairId;

    @Schema(description = "备件名", example = "赵六")
    private String repairName;

    @Schema(description = "物料编码")
    private String repairNumber;

    @Schema(description = "关联设备id", example = "6166")
    @NotNull(message = "设备id为空")
    private Long eqpId;

    @Schema(description = "关联设备名", example = "PMS")
    private String eqpName;

    @Schema(description = "寿命")
    private Integer life;

    @Schema(description = "组件")
    private String component;

    @Schema(description = "手动标识 false 系统生成 true 手动录入")
    private Boolean manualFlag;

    @Schema(description = "关键备件")
    private String keyRepair;
}
