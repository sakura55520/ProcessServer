package com.cczn.pms.module.system.controller.admin.status.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 设备状态模型 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class EqpStatusModelBaseVO {

    @Schema(description = "模型名", example = "PMS")
    private String modelName;

    @Schema(description = "描述", example = "随便")
    private String remark;

}
