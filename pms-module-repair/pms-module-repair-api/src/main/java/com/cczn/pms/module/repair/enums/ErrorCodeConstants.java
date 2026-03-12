package com.cczn.pms.module.repair.enums;

import com.cczn.pms.framework.common.exception.ErrorCode;

/**
 * Bpm 错误码枚举类
 * <p>
 * bpm 系统，使用 1-009-000-000 段
 */
public interface ErrorCodeConstants {

    ErrorCode EQP_LIFE_NOT_EXISTS = new ErrorCode(1_012_039_001, "设备寿命记录不存在");

    ErrorCode ORDER_ALLOCATE_NOT_EXISTS = new ErrorCode(1_012_040_001, "备件调拨不存在");

    ErrorCode ORDER_ALLOCATE_DETAIL_NOT_EXISTS = new ErrorCode(1_012_041_001, "备件调拨详情不存在");
}
