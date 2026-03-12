package com.cczn.pms.module.system.controller.admin.eqpuser.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 设备联系人 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class EqpUserVO {

    @Schema(description = "设备id", example = "12799")
    private Long eqpId;

    @Schema(description = "联系人姓名", example = "王五")
    private String name;

    @Schema(description = "联系人电话")
    private String tel;

    @Schema(description = "备注", example = "随便")
    private String remark;

}
