package com.cczn.pms.framework.quartz.core.handler;

/**
 * 任务处理器
 * <p>
 * PMS
 */
public interface JobHandler {

    /**
     * 执行任务
     *
     * @param jobId 任务id
     * @return 结果
     * @throws Exception 异常
     */
    String execute(Long jobId, String param) throws Exception;

}
