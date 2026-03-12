package com.cczn.pms.module.system.controller.admin.user.vo.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - 用户创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class UserCreateReqVO extends UserBaseVO {

    @Schema(
            description = "密码",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "123456"
    )
    @NotEmpty(message = "密码不能为空")
    @Length(
            min = 4,
            max = 20,
            message = "密码长度为 4-20 位"
    )
    private String password;

}
