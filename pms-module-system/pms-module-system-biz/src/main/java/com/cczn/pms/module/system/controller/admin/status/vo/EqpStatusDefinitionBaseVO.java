package com.cczn.pms.module.system.controller.admin.status.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 设备状态模型状态定义 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class EqpStatusDefinitionBaseVO {

    @Schema(description = "设备状态模型id", example = "9262")
    private Long statusModelId;

    @Schema(description = "状态名", example = "PMS")
    private String statusName;

    @Schema(description = "逻辑")
    private String logic;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "内置状态")
    private Boolean internal;

}
