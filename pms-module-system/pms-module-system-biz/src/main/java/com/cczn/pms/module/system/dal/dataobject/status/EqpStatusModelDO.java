package com.cczn.pms.module.system.dal.dataobject.status;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 设备状态模型 DO
 *
 * @author 管理员
 */
@TableName("system_eqp_status_model")
@KeySequence("system_eqp_status_model_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EqpStatusModelDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 模型名
     */
    private String modelName;
    /**
     * 描述
     */
    private String remark;

}
