package com.cczn.pms.module.bpm.dal.dataobject.devicemaintanenceformextra;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;

/**
 * 保养明细导出 DO
 *
 * @author 管理员
 */
@TableName("bpm_device_maintanence_form_extra")
@KeySequence("bpm_device_maintanence_form_extra_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceMaintanenceFormExtraDO extends BaseDO {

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
     * 关联的工单id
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
     * 映射后的数据的key
     */
    private String mappedKeyVal;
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
     * 行数
     */
    private Integer rowNum;

}
