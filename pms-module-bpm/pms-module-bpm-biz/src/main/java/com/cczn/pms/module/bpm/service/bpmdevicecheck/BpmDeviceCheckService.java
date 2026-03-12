package com.cczn.pms.module.bpm.service.bpmdevicecheck;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.*;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceIdReqVo;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * BPM 机器点检工作流 Service 接口
 *
 * @author 管理员
 */
public interface BpmDeviceCheckService {

    /**
     * 创建BPM 机器点检工作流
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    @Transactional(rollbackFor = Exception.class)
    Long createDeviceCheck(Long userId, BpmDeviceCheckCreateReqVO createReqVO);

    /**
     * 更新BPM 机器点检工作流
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceCheck(@Valid BpmDeviceCheckUpdateReqVO updateReqVO);

    void updateCheckResult(Long id, Integer result);

    /**
     * 删除BPM 机器点检工作流
     *
     * @param id 编号
     */
    void deleteDeviceCheck(Long id,Boolean batchFlag);

    /**
     * 获得BPM 机器点检工作流
     *
     * @param id 编号
     * @return BPM 机器点检工作流
     */
    BpmDeviceCheckDO getDeviceCheck(Long id);

    /**
     * 获得BPM 机器点检工作流列表
     *
     * @param ids 编号
     * @return BPM 机器点检工作流列表
     */
    List<BpmDeviceCheckDO> getDeviceCheckList(Collection<Long> ids);

    /**
     * 获得BPM 机器点检工作流分页
     *
     * @param pageReqVO 分页查询
     * @return BPM 机器点检工作流分页
     */
    PageResult<BpmDeviceCheckRespVO> getDeviceCheckPage(BpmDeviceCheckPageReqVO pageReqVO);

    PageResult<BpmDeviceCheckRespVO> getDeviceCheckLedgerPage(BpmDeviceCheckPageReqVO pageReqVO);

    PageResult<BpmDeviceCheckRespVO> getAppDeviceCheckMyPage(Long userId,
                                                             BpmDeviceCheckPageReqVO pageReqVO);


    PageResult<BpmDeviceCheckRespVO> getWebDeviceCheckMyPage(Long userId, BpmDeviceCheckPageReqVO pageReqVO);

    /**
     * 获得BPM 机器点检工作流列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return BPM 机器点检工作流列表
     */
    List<BpmDeviceCheckDO> getDeviceCheckList(BpmDeviceCheckExportReqVO exportReqVO);


    void updateFormVariable(String processInstanceId, Map<String, Object> newVariables);

    /**
     * 设置工单包装层结果，设置已完成
     *
     * @param event
     */
    void updateFinishResult(BpmProcessInstanceResultEvent event);

    /**
     * 设置工单包装层状态，设置已接单
     *
     * @param taskId
     */
    void updateTakeWrapResult(String taskId,String processInstanceId);

    List<BpmDeviceCheckCountVO> getWebDeviceCheckMyListCount(Long loginUserId, Long processTreeId,Boolean displayFlag);

    void backTakeWrapResult(String processInstanceId);

    void assignTakeWrapResult(TaskEntity entity);

    void getDeviceCheckListExport(HttpServletResponse response,
                                  BpmDeviceCheckExportReqVO exportReqVO) throws IOException;

    List<BpmDeviceCheckCountVO> getAppDeviceCheckMyCount(Long userId
            , BpmDeviceIdReqVo pageVO);

    BpmDeviceCheckTableRespVO getDeviceCheckLedgerPageNew(BpmDeviceCheckPageReqVO pageVO);

    void updateDirectorByInstanceId(String processInstanceId);

    void insertTaskTimeCost(String processInstanceId);

    Boolean updateDisplay(List<Long> ids, Boolean displayFlag);

    Boolean updateTime(List<TaskTimeConsumeDO> list);

    List<TaskTimeConsumeDO> getTaskTime(Long id);

    /**
     * 更改状态
     * @param processInstanceId
     */
    void changeStatusByPosition(String processInstanceId,String position);

    /**
     * 更改状态
     * @param processInstanceId
     * @param logic 状态定义逻辑名
     */
    void changeStatus(String processInstanceId,String logic);

    PageResult<BpmCheckSimpleRespVO> getPageOuter(BpmDeviceCheckPageReqVO pageVO);
}
