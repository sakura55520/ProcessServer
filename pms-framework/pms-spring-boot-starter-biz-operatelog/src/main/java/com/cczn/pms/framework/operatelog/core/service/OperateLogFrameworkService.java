package com.cczn.pms.framework.operatelog.core.service;

/**
 * 操作日志 Framework Service 接口
 *
 * PMS
 */
public interface OperateLogFrameworkService {

    /**
     * 记录操作日志
     *
     * @param operateLog 操作日志请求
     */
    void createOperateLog(OperateLog operateLog);

}
