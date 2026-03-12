package com.cczn.pms.module.bpm.service.bpmdevicemaintanence;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo.*;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceIdReqVo;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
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
 * BPM 机器保养工作流 Service 接口
 *
 * @author 管理员
 */
public interface BpmDeviceMaintanenceService {

    /**
     * 创建BPM 机器保养工作流
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    @Transactional(rollbackFor = Exception.class)
    Long createDeviceMaintanence(Long userId, BpmDeviceMaintanenceCreateReqVO createReqVO);

    /**
     * 更新BPM 机器保养工作流
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceMaintanence(@Valid BpmDeviceMaintanenceUpdateReqVO updateReqVO);

    void updateMaintanenceResult(Long id, Integer result);

    /**
     * 删除BPM 机器保养工作流
     *
     * @param id 编号
     */
    void deleteDeviceMaintanence(Long id,Boolean batchFlag);

    /**
     * 获得BPM 机器保养工作流
     *
     * @param id 编号
     * @return BPM 机器保养工作流
     */
    BpmDeviceMaintanenceDO getDeviceMaintanence(Long id);

    /**
     * 获得BPM 机器保养工作流列表
     *
     * @param ids 编号
     * @return BPM 机器保养工作流列表
     */
    List<BpmDeviceMaintanenceDO> getDeviceMaintanenceList(Collection<Long> ids);

    /**
     * 获得BPM 机器保养工作流分页
     *
     * @param pageReqVO 分页查询
     * @return BPM 机器保养工作流分页
     */
    PageResult<BpmDeviceMaintanenceRespVO> getDeviceMaintanencePage(BpmDeviceMaintanencePageReqVO pageReqVO);

    PageResult<BpmDeviceMaintanenceRespVO> getDeviceMaintanenceLedgerPage(BpmDeviceMaintanencePageReqVO pageReqVO);

    PageResult<BpmDeviceMaintanenceRespVO> getAppDeviceMaintanenceMyPage(Long userId, BpmDeviceMaintanencePageReqVO pageReqVO);

    PageResult<BpmDeviceMaintanenceRespVO> getWebDeviceMaintanenceMyPage(Long userId, BpmDeviceMaintanencePageReqVO pageReqVO);

    /**
     * 获得BPM 机器保养工作流列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return BPM 机器保养工作流列表
     */
    List<BpmDeviceMaintanenceDO> getDeviceMaintanenceList(BpmDeviceMaintanenceExportReqVO exportReqVO);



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

    List<BpmDeviceMaintanenceCountVO> getWebDeviceMaintanenceMyListCount(Long loginUserId, Long processTreeId,Boolean displayFlag);

    void backTakeWrapResult(String processInstanceId);

    void assignTakeWrapResult(TaskEntity entity);

    void getDeviceMaintanenceListExport(HttpServletResponse response,
                                        BpmDeviceMaintanenceExportReqVO exportReqVO) throws IOException;

    List<BpmDeviceMaintanenceCountVO> getAppDeviceMaintanenceMyCount(Long userId
            , BpmDeviceIdReqVo pageVO);

    BpmDeviceMaintanenceTableRespVO getDeviceMaintanenceLedgerPageNew(BpmDeviceMaintanencePageReqVO pageVO);

    void updateDirectorByInstanceId(String processInstanceId);

    void insertTaskTimeCost(String processInstanceId);

    Boolean updateDisplay(List<Long> ids, Boolean displayFlag);

    List<TaskTimeConsumeDO> getTaskTime(Long id);

    Boolean updateTime(List<TaskTimeConsumeDO> list);

    void changeStatusByPosition(String processInstanceId,String position);

    void changeStatus(String processInstanceId,String logic);

    PageResult<BpmMaintanenceSimpleRespVO> getPageOuter(BpmDeviceMaintanencePageReqVO pageVO);
}
