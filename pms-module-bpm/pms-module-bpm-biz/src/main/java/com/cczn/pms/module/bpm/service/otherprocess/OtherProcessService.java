package com.cczn.pms.module.bpm.service.otherprocess;

import java.util.*;
import javax.validation.*;

import com.cczn.pms.module.bpm.controller.admin.otherprocess.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.otherprocess.OtherProcessDO;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;

/**
 * 其他流程 Service 接口
 *
 * @author 管理员
 */
public interface OtherProcessService {

    /**
     * 创建其他流程
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOtherProcess(Long userId,@Valid OtherProcessCreateReqVO createReqVO);

    /**
     * 更新其他流程
     *
     * @param updateReqVO 更新信息
     */
    void updateOtherProcess(@Valid OtherProcessUpdateReqVO updateReqVO);

    /**
     * 删除其他流程
     *
     * @param id 编号
     */
    void deleteOtherProcess(Long id,Boolean batchFlag);

    /**
     * 获得其他流程
     *
     * @param id 编号
     * @return 其他流程
     */
    OtherProcessDO getOtherProcess(Long id);

    /**
     * 获得其他流程列表
     *
     * @param ids 编号
     * @return 其他流程列表
     */
    List<OtherProcessDO> getOtherProcessList(Collection<Long> ids);


    /**
     * 获得其他流程列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 其他流程列表
     */
    List<OtherProcessDO> getOtherProcessList(OtherProcessExportReqVO exportReqVO);

    void updateDirectorByInstanceId(String processInstanceId);

    void updateTakeWrapResult(String id, String processInstanceId);

    void assignTakeWrapResult(TaskEntity entity);

    void backTakeWrapResult(String processInstanceId);

    void updateFinishResult(BpmProcessInstanceResultEvent event);

    void insertTaskTimeCost(String processInstanceId);

    List<OtherCountVO> getAppOtherMyCount(Long loginUserId, OtherProcessPageReqVO pageVO);

    PageResult<OtherRespVO> getOtherPage(Long userId,OtherProcessPageReqVO pageVO);

    Boolean updateDisplay(List<Long> ids, Boolean displayFlag);

    List<TaskTimeConsumeDO> getTaskTime(Long id);

    Boolean updateTime(List<TaskTimeConsumeDO> list);
}
