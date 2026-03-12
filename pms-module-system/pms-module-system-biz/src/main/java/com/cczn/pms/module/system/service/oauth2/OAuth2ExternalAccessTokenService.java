package com.cczn.pms.module.system.service.oauth2;

import com.cczn.pms.module.system.dal.dataobject.oauth2.OAuth2ExternalAccessTokenDO;

public interface OAuth2ExternalAccessTokenService {

   OAuth2ExternalAccessTokenDO createAccessToken(Long userId, Integer userType, String system);

   OAuth2ExternalAccessTokenDO removeAccessToken(String accessToken);

}
