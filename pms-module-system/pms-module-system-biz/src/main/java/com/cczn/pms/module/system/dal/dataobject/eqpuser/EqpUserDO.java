package com.cczn.pms.module.system.dal.dataobject.eqpuser;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 设备联系人 DO
 *
 * @author 管理员
 */
@TableName("system_eqp_user")
@KeySequence("system_eqp_user_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EqpUserDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 设备id
     */
    private Long eqpId;
    /**
     * 联系人姓名
     */
    private String name;
    /**
     * 联系人电话
     */
    private String tel;
    /**
     * 备注
     */
    private String remark;

}
