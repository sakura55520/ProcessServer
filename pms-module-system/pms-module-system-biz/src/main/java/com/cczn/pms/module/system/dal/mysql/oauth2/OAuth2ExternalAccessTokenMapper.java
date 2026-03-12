package com.cczn.pms.module.system.dal.mysql.oauth2;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.controller.admin.oauth2.vo.token.OAuth2AccessTokenPageReqVO;
import com.cczn.pms.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;
import com.cczn.pms.module.system.dal.dataobject.oauth2.OAuth2ExternalAccessTokenDO;
import java.time.LocalDateTime;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OAuth2ExternalAccessTokenMapper extends BaseMapperX<OAuth2ExternalAccessTokenDO> {

    default OAuth2ExternalAccessTokenDO selectByAccessToken(String accessToken) {
        return selectOne(OAuth2ExternalAccessTokenDO::getToken, accessToken);
    }

    default List<OAuth2ExternalAccessTokenDO> selectListAll() {
        return selectList(OAuth2ExternalAccessTokenDO::getDeleted, 0);
    }

}
