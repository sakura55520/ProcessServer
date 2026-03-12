package com.cczn.pms.module.system.dal.dataobject.oauth2;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.cczn.pms.framework.common.enums.UserTypeEnum;
import com.cczn.pms.framework.tenant.core.db.TenantBaseDO;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * OAuth2 访问令牌 DO
 * <p>
 * 如下字段，暂时未使用，暂时不支持：
 * user_name、authentication（用户信息）
 *
 * PMS
 */
@TableName(
        value = "system_oauth2_external_client",
        autoResultMap = true
)
@KeySequence("system_oauth2_external_client")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
public class OAuth2ExternalAccessTokenDO extends TenantBaseDO {
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 外部系统token，用于访问API接口
     */
    private String token;

    /**
     * 外部系统名称
     */
    private Long systemId;

    /**
     * 关联系统用户id
     */
    private Long userId;

    /**
     * 外部系统名称
     */
    @TableField(value = "`system`")
    private String system;

    /**
     * 允许访问API接口的IP地址列表，多个IP地址用逗号隔开
     */
    private String ip;

    /**
     * 允许访问API接口的名称列表，多个名称用逗号隔开
     */
    private String apiName;

    /**
     * 单位时间内允许访问的次数限制，0为不限制
     */
    private Integer rateLimit;

    /**
     * token的过期时间
     */
    private Date expireTime;

    /**
     * 记录创建时间
     */
    private Date createdDate;

    /**
     * 记录最后修改时间
     */
    private Date modifiedDate;

    private Integer userType;

}
