package com.cczn.pms.module.system.service.oauth2;

import cn.hutool.core.util.IdUtil;
import com.cczn.pms.framework.common.util.date.DateUtils;
import com.cczn.pms.module.system.dal.dataobject.oauth2.OAuth2ExternalAccessTokenDO;
import com.cczn.pms.module.system.dal.mysql.oauth2.OAuth2ExternalAccessTokenMapper;
import com.cczn.pms.module.system.dal.redis.oauth2.OAuth2AccessTokenRedisDAO;
import java.util.Date;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class OAuth2ExternalAccessTokenServiceImpl implements OAuth2ExternalAccessTokenService{

  @Resource
  private OAuth2ExternalAccessTokenMapper oAuth2ExternalAccessTokenMapper;

  @Resource
  private OAuth2AccessTokenRedisDAO oauth2AccessTokenRedisDAO;

  /**
   * 新增三方token
   * @param userId
   * @param userType
   * @param system
   * @return
   */
  @Override
  public OAuth2ExternalAccessTokenDO createAccessToken(Long userId, Integer userType, String system){
    OAuth2ExternalAccessTokenDO oAuth2ExternalAccessTokenDO = new OAuth2ExternalAccessTokenDO();
    oAuth2ExternalAccessTokenDO.setToken(IdUtil.fastSimpleUUID());
    oAuth2ExternalAccessTokenDO.setUserId(userId);
    oAuth2ExternalAccessTokenDO.setSystemId(-1L);
    oAuth2ExternalAccessTokenDO.setUserType(userType);
    oAuth2ExternalAccessTokenDO.setSystem(system);
    oAuth2ExternalAccessTokenDO.setIp("*");
    oAuth2ExternalAccessTokenDO.setApiName("*");
    oAuth2ExternalAccessTokenDO.setRateLimit(0);
    oAuth2ExternalAccessTokenDO.setExpireTime(DateUtils.addYearDate(30));
    oAuth2ExternalAccessTokenDO.setCreatedDate(new Date());
    oAuth2ExternalAccessTokenDO.setModifiedDate(new Date());
    oAuth2ExternalAccessTokenMapper.insert(oAuth2ExternalAccessTokenDO);
    return oAuth2ExternalAccessTokenDO;
  }

  /**
   * 删除
   * @param accessToken
   * @return
   */
  @Override
  public OAuth2ExternalAccessTokenDO removeAccessToken(String accessToken) {
    // 删除访问令牌
    OAuth2ExternalAccessTokenDO oAuth2ExternalAccessTokenDO = oAuth2ExternalAccessTokenMapper.selectByAccessToken(accessToken);
    if (oAuth2ExternalAccessTokenDO == null) {
      return null;
    }

    oAuth2ExternalAccessTokenMapper.deleteById(oAuth2ExternalAccessTokenDO.getId());
    oauth2AccessTokenRedisDAO.delete(accessToken);
    return oAuth2ExternalAccessTokenDO;

  }


}
