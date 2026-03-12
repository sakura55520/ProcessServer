package com.cczn.pms.module.bpm.api.status;

import lombok.Data;

import java.util.List;

/**
 * 设备状态流转配置
 */
@Data
public class EqpStatusConfig {

    /**
     * 类型（维修、保养）
     */
    private String type;

    /**
     * 变化位置 start/end
     */
    private String position;

    /**
     * 状态逻辑名
     */
    private String logicName;

    /**
     * 设备类型
     */
    private List<String> category;
}
