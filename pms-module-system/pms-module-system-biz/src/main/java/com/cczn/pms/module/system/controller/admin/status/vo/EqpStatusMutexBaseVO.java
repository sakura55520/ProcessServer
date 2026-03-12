package com.cczn.pms.module.system.controller.admin.status.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 状态模型-互斥配置 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class EqpStatusMutexBaseVO {

    @Schema(description = "设备状态模型id", example = "18985")
    private Long statusModelId;

    @Schema(description = "状态id", example = "25273")
    private Long statusFromId;

    @Schema(description = "状态id", example = "18660")
    private Long statusToId;

    @Schema(description = "状态名", example = "25273")
    private String  statusFromName;

    @Schema(description = "状态名", example = "18660")
    private String statusToName;

    @Schema(description = "互斥状态 0禁止变化 1允许变化")
    private Boolean enabled;

}
