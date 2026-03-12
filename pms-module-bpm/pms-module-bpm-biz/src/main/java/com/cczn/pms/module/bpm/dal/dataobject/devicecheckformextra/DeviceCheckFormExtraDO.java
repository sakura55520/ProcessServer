package com.cczn.pms.module.bpm.dal.dataobject.devicecheckformextra;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 维修单扩展关联字段 DO
 *
 * @author 管理员
 */
@TableName("bpm_device_check_form_extra")
@KeySequence("bpm_device_check_form_extra_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceCheckFormExtraDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 设备id
     */
    private Long eqpId;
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

    /**
     * 点检类型 0日常点检 1开炉点检
     */
    private Integer checkType;

    /**
     * 行号
     */
    private Integer rowNum;

}
