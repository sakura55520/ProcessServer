package com.cczn.pms.module.system.controller.admin.oauth2;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.controller.admin.oauth2.vo.token.OAuth2AccessTokenPageReqVO;
import com.cczn.pms.module.system.controller.admin.oauth2.vo.token.OAuth2AccessTokenRespVO;
import com.cczn.pms.module.system.convert.auth.OAuth2TokenConvert;
import com.cczn.pms.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;
import com.cczn.pms.module.system.enums.logger.LoginLogTypeEnum;
import com.cczn.pms.module.system.service.auth.AdminAuthService;
import com.cczn.pms.module.system.service.oauth2.OAuth2ExternalAccessTokenService;
import com.cczn.pms.module.system.service.oauth2.OAuth2TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "管理后台 - OAuth2.0 令牌")
@RestController
@RequestMapping("/system/oauth2-external-token")
public class OAuth2ExternalTokenController {

    @Resource
    private OAuth2ExternalAccessTokenService oAuth2ExternalAccessTokenService;

    @DeleteMapping("/delete")
    @Operation(summary = "删除三方系统访问令牌")
    @Parameter(
            name = "accessToken",
            description = "访问令牌",
            required = true,
            example = "tudou"
    )
    @PreAuthorize("@ss.hasPermission('system:oauth2-token:delete')")
    public CommonResult<Boolean> deleteAccessToken(@RequestParam("accessToken") String accessToken) {
        oAuth2ExternalAccessTokenService.removeAccessToken(accessToken);
        return success(true);
    }

}
