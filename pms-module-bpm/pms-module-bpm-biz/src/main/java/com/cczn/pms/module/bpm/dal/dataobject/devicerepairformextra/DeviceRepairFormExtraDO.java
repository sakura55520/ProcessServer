package com.cczn.pms.module.bpm.dal.dataobject.devicerepairformextra;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 维修单扩展关联字段 DO
 *
 * @author 管理员
 */
@TableName("bpm_device_repair_form_extra")
@KeySequence("bpm_device_repair_form_extra_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceRepairFormExtraDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 关联的id
     */
    private Long relationId;
    /**
     * 对外展示用的值
     */
    private String displayValue;
    /**
     * 对外展示用的名称
     */
    private String displayName;
    /**
     * 数据的key
     */
    private String keyVal;
    /**
     * 数据的值的类型
     */
    private String valType;
    /**
     * 数据的整数值
     */
    private Long intVal;
    /**
     * 数据的字符串值
     */
    private String charVal;
    /**
     * 数据的浮点值
     */
    private Double floatVal;
    /**
     * 数据的JSON值
     */
    private String jsonVal;
    /**
     * 数据的日期值
     */
    private LocalDateTime dateVal;
    /**
     * 数据的描述
     */
    private String describe;
    /**
     * 解析器的版本号
     */
    private Integer version;
    /**
     * 映射后的数据的key
     */
    private String mappedKeyVal;

}
