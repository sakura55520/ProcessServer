package com.cczn.pms.module.notification.enums;

// TODO 待办：请将下面的错误码复制到 pms-module-notification-api 模块的ErrorCodeConstants 类中。注意，请给“TODO 补充编号”设置一个错误码编号！！！
// ========== 通知模版 TODO 补充编号 ==========

import com.cczn.pms.framework.common.exception.ErrorCode;

/**
 * System 错误码枚举类
 * <p>
 * system 系统，使用 1-002-000-000 段
 */
public interface ErrorCodeConstants {
    ErrorCode TEMPLATE_NOT_EXISTS = new ErrorCode(1_010_000_001, "通知模版不存在");

    ErrorCode TEMPLATE_PARSER_ERROR = new ErrorCode(1_010_000_002, "通知内容解析失败不存在");

    ErrorCode TEMPLATE_KEY_NOT_EXIST = new ErrorCode(1_010_000_003, "通知方式不存在");

    ErrorCode TEMPLATE_KEY_EXIST = new ErrorCode(1_010_000_004, "通知方式已经存在");

    ErrorCode TEMPLATE_NOT_ENABLED= new ErrorCode(1_010_000_005, "通知模版未开启");

    ErrorCode TEMPLATE_CHANNEL_RELATION_NOT_EXISTS =
            new ErrorCode(1_010_001_001, "通知模版和通知方式关联关系不存在");

    ErrorCode TEMPLATE_ASSIGN_RULE_NOT_EXISTS = new ErrorCode(1_010_002_001,
            "通知策略不存在");

    ErrorCode TEMPLATE_ASSIGN_RULE_EVENT_VALUE_NOT_NUM = new ErrorCode(1_010_002_002,
            "无法解析通知事件的配置，请检查配置: {}");

    ErrorCode INSTANCE_USER_RELATION_NOT_EXISTS = new ErrorCode(1_010_003_001
            , "消息实例 和 接收人 关联不存在");

    ErrorCode INSTANCE_USER_RELATION_NOT_SAME_USER = new ErrorCode(1_010_003_002
            , "消息已读人 和 接收人 对应不上");

    ErrorCode INSTANCE_NOT_EXISTS = new ErrorCode(1_010_004_001, "消息实例不存在");

    ErrorCode CHANNEL_NOT_EXISTS = new ErrorCode(1_010_005_001, "消息渠道不存在");
}